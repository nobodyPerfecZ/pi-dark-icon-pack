# Copyright (c) 2026 nobodyPerfecZ
# Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
# SPDX-License-Identifier: CC-BY-NC-SA-4.0

.DEFAULT_GOAL := help

ADB ?= $(shell command -v adb 2>/dev/null || echo $(HOME)/Android/Sdk/platform-tools/adb)
TEST_PKG := com.nobodyperfecz.pidarkiconpack.test
RUNNER := androidx.test.runner.AndroidJUnitRunner
ICONS ?=

.PHONY: help install hooks lint format android-lint build release run icons xmls \
	unit contract integration test device check clean

help: ## Show the available targets
	@grep -E '^[a-zA-Z0-9_-]+:.*?## ' $(MAKEFILE_LIST) | awk 'BEGIN {FS = ":.*?## "}; {printf "  %-18s %s\n", $$1, $$2}'

install: ## Install the Python dependencies
	uv sync

hooks: ## Install the prek git hooks
	uv run prek install

lint: ## Run the prek hooks on all files
	uv run prek run --all-files

format: ## Format the Kotlin, Gradle and Python sources
	./gradlew spotlessApply
	uv run ruff format scripts

android-lint: ## Run Android lint
	./gradlew lint

build: ## Build the debug APK
	./gradlew assembleDebug

release: ## Build the release APK and bundle
	./gradlew :app:assembleRelease :app:bundleRelease

run: ## Install the debug APK on the connected device
	./gradlew :app:installDebug

icons: ## Regenerate the SVGs and PNGs of the given icons, e.g. make icons ICONS="ic_foo ic_bar"
	@test -n "$(ICONS)" || { echo 'Pass the changed icons, e.g. make icons ICONS="ic_foo ic_bar"'; exit 1; }
	uv run python scripts/generate_svgs.py $(ICONS)
	uv run python scripts/convert_icons.py $(ICONS)

xmls: ## Regenerate the appfilter, drawable and theme_resources XMLs
	uv run python scripts/generate_xmls.py

unit: ## Run the unit tests
	./gradlew :app:testDebugUnitTest --tests '*.pidarkiconpack.unit.*'

contract: ## Run the contract tests
	./gradlew :app:testDebugUnitTest --tests '*.pidarkiconpack.contract.*'

integration: ## Run the JVM integration tests
	./gradlew :app:testDebugUnitTest --tests '*.pidarkiconpack.integration.*'

test: ## Run all JVM test tiers
	./gradlew :app:testDebugUnitTest

device: ## Run the device tests on the connected phone, keeping the app installed
	./gradlew :app:installDebug :app:installDebugAndroidTest
	$(ADB) shell am instrument -w $(TEST_PKG)/$(RUNNER); status=$$?; $(ADB) uninstall $(TEST_PKG); exit $$status

check: lint android-lint test ## Run all checks of the CI pipeline (prek hooks, Android lint and JVM tests)

clean: ## Remove build, test and cache artifacts
	./gradlew clean
	rm -rf .ruff_cache .rumdl_cache

# Copyright (c) 2026 nobodyPerfecZ
# Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
# SPDX-License-Identifier: CC-BY-NC-SA-4.0

import re
import sys
import tomllib
from collections.abc import Iterator
from pathlib import Path
from typing import Any

# Picker order. A new category is the one icon change that touches a shared file.
CATEGORIES = (
    "Google",
    "Lifestyle",
    "Education",
    "AI",
    "Social",
    "Messaging",
    "Media",
    "News",
    "Browsers",
    "System",
    "Productivity",
    "Finance",
    "Shopping",
    "Tools",
    "Launchers",
    "Ordner",
)

KNOWN_KEYS = {"category", "components", "glyph"}

SRC_DIR = Path(__file__).resolve().parent.parent / "icons" / "src"


def _problems(name: str, icon: dict[str, Any]) -> Iterator[str]:
    """Yield what is wrong with one icon source.

    Args:
        name: The drawable name, taken from the file name.
        icon: The parsed TOML.

    Yields:
        One message per problem.
    """
    if not re.fullmatch(r"ic_[a-z0-9_]+", name):
        yield "file name is not a valid drawable name"
    for key in icon.keys() - KNOWN_KEYS:
        yield f"unknown key '{key}'"
    if "category" in icon and icon["category"] not in CATEGORIES:
        yield f"unknown category '{icon['category']}'"
    if icon.get("components") and "category" not in icon:
        yield "components need a category"
    for component in icon.get("components", []):
        if component.count("/") != 1:
            yield f"'{component}' is not package/activity"


def load_icons() -> dict[str, dict[str, Any]]:
    """Load and validate every icons/src/<drawable>.toml, exiting on invalid sources.

    Each file may hold `category` (one of CATEGORIES, absent: in no XML), `components`
    ("package/activity" strings, absent: picker-only) and `glyph` (SVG markup for
    make_svg(), absent: the PNG has no SVG source).

    Returns:
        {drawable: icon}, sorted by drawable.
    """
    icons: dict[str, dict[str, Any]] = {}
    for path in sorted(SRC_DIR.glob("*.toml")):
        with path.open("rb") as f:
            icons[path.stem] = tomllib.load(f)

    problems = [f"{n}: {p}" for n, icon in icons.items() for p in _problems(n, icon)]
    owners: dict[str, str] = {}
    for name, icon in icons.items():
        for component in icon.get("components", []):
            if component in owners:
                problems.append(f"{name}: '{component}' is in {owners[component]}")
            owners[component] = name
    if problems:
        sys.exit("Invalid icon sources:\n  " + "\n  ".join(problems))
    return icons

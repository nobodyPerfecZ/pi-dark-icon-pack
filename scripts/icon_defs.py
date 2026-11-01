"""Loads the per-icon source files in icons/src/, shared by both generators.

One file, icons/src/<drawable>.toml, describes one icon:

    category    picker heading, one of CATEGORIES. Absent: the icon is in no XML.
    components  list of "package/activity" strings. Absent: the icon is picker-only.
    glyph       SVG markup for make_svg(). Absent: the PNG has no SVG source.
"""

import os
import re
import sys
import tomllib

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

script_dir = os.path.dirname(os.path.abspath(__file__))
src_dir = os.path.abspath(os.path.join(script_dir, "..", "icons", "src"))


def _problems(name, icon):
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


def load_icons():
    """Returns {drawable: icon}, sorted by drawable, so output order is deterministic."""
    icons = {}
    for filename in sorted(os.listdir(src_dir)):
        name, extension = os.path.splitext(filename)
        if extension == ".toml":
            with open(os.path.join(src_dir, filename), "rb") as f:
                icons[name] = tomllib.load(f)

    problems = [f"{n}: {p}" for n, icon in icons.items() for p in _problems(n, icon)]
    owners = {}
    for name, icon in icons.items():
        for component in icon.get("components", []):
            if component in owners:
                problems.append(f"{name}: '{component}' is in {owners[component]}")
            owners[component] = name
    if problems:
        sys.exit("Invalid icon sources:\n  " + "\n  ".join(problems))
    return icons

#!/usr/bin/env python3
from pathlib import Path

from loguru import logger

from banner import print_banner
from icon_defs import CATEGORIES, load_icons

MAIN_DIR = Path(__file__).resolve().parent.parent / "app" / "src" / "main"
XML_DIR = MAIN_DIR / "res" / "xml"
ASSETS_DIR = MAIN_DIR / "assets"


LICENSE_COMMENT = """<!--
    Copyright (c) 2026 nobodyPerfecZ
    Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
    SPDX-License-Identifier: CC-BY-NC-SA-4.0
-->
"""


def write_both(filename: str, content: str) -> None:
    content = content.replace("?>\n", f"?>\n{LICENSE_COMMENT}", 1)
    for directory in (XML_DIR, ASSETS_DIR):
        (directory / filename).write_text(content)


def main() -> None:
    print_banner(
        "~ PI DARK",
        subtitle="generate_xmls.py - appfilter, drawable, theme_resources",
    )
    XML_DIR.mkdir(parents=True, exist_ok=True)
    ASSETS_DIR.mkdir(parents=True, exist_ok=True)

    # Every row is sorted, not appended: two PRs that each add an icon then touch
    # different lines of these files instead of both growing the end of a category.
    drawables = {category: [] for category in CATEGORIES}
    components = {category: [] for category in CATEGORIES}
    for drawable, icon in load_icons().items():
        if "category" in icon:
            drawables[icon["category"]].append(drawable)
            for component in sorted(icon.get("components", [])):
                components[icon["category"]].append((drawable, component))
    # Picker-only categories have no mapping to write.
    mapped = [category for category in CATEGORIES if components[category]]

    # 1. Generate appfilter.xml
    appfilter_content = """<?xml version="1.0" encoding="UTF-8"?>
<resources>

    <iconback img1="iconback" />
    <iconmask img1="iconmask" />
    <scale factor="0.64" />

"""
    for category in mapped:
        appfilter_content += f"    <!-- {category} -->\n"
        for drawable, component in components[category]:
            appfilter_content += (
                f'    <item component="ComponentInfo{{{component}}}" '
                f'drawable="{drawable}" />\n'
            )
        appfilter_content += "\n"
    appfilter_content += "</resources>\n"
    write_both("appfilter.xml", appfilter_content)

    # 2. Generate drawable.xml
    drawable_content = """<?xml version="1.0" encoding="utf-8"?>
<resources>
    <version>1</version>

"""
    for category in CATEGORIES:
        drawable_content += f'    <category title="{category}" />\n'
        for drawable in drawables[category]:
            drawable_content += f'    <item drawable="{drawable}" />\n'
        drawable_content += "\n"
    drawable_content += "</resources>\n"
    write_both("drawable.xml", drawable_content)

    # 3. Generate theme_resources.xml
    theme_resources_content = """<?xml version="1.0" encoding="utf-8"?>
<Theme version="1">
    <Label value="Pi Dark - Icon Pack" />

"""
    for category in mapped:
        theme_resources_content += f"    <!-- {category} -->\n"
        for drawable, component in components[category]:
            theme_resources_content += (
                f'    <AppIcon name="{component}" image="{drawable}" />\n'
            )
        theme_resources_content += "\n"
    theme_resources_content += "</Theme>\n"
    write_both("theme_resources.xml", theme_resources_content)

    logger.success(
        "Successfully generated appfilter.xml, drawable.xml, and theme_resources.xml!"
    )


if __name__ == "__main__":
    main()

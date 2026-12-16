#!/usr/bin/env python3
# Copyright (c) 2026 nobodyPerfecZ
# Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
# SPDX-License-Identifier: CC-BY-NC-SA-4.0

import argparse
import sys
from pathlib import Path

from loguru import logger

from banner import print_banner
from icon_defs import load_icons

SVG_DIR = Path(__file__).resolve().parent.parent / "icons" / "svg"

LICENSE_COMMENT = """<!--
    Copyright (c) 2026 nobodyPerfecZ
    Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
    SPDX-License-Identifier: CC-BY-NC-SA-4.0
    App names and logos depicted belong to their respective owners.
-->"""

SVG_TAG = (
    '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 192 192" '
    'width="192" height="192">'
)


def make_svg(glyph_content: str) -> str:
    """Wrap a glyph in the full SVG, with the dark circle behind it."""
    return f"""{LICENSE_COMMENT}
{SVG_TAG}
    <circle cx="96" cy="96" r="84" fill="#313133"/>
    {glyph_content}
</svg>"""


def parse_args() -> argparse.Namespace:
    """Parse the icon names from the command line."""
    parser = argparse.ArgumentParser(description="Generate icons/svg/ from icons/src/.")
    parser.add_argument(
        "icons",
        nargs="*",
        metavar="ICON",
        help="drawable names to generate, e.g. ic_aqua (default: every icon)",
    )
    return parser.parse_args()


def load_glyphs() -> dict[str, str]:
    """Return {drawable: glyph} for every icon that has a glyph."""
    return {
        name: icon["glyph"] for name, icon in load_icons().items() if "glyph" in icon
    }


def select_names(requested: list[str], glyphs: dict[str, str]) -> list[str]:
    """Return the icons to generate: the requested ones, or all when none are."""
    names = requested or list(glyphs)
    unknown = [n for n in names if n not in glyphs]
    if unknown:
        sys.exit(f"Unknown icon names: {', '.join(unknown)}")
    return names


def write_svgs(names: list[str], glyphs: dict[str, str]) -> None:
    """Write one SVG per named icon into icons/svg/."""
    SVG_DIR.mkdir(parents=True, exist_ok=True)
    for name in names:
        (SVG_DIR / f"{name}.svg").write_text(make_svg(glyphs[name]))
        logger.info(f"Created {name}.svg")


def main(requested: list[str]) -> None:
    """Generate the requested icons, or every icon when none are requested."""
    print_banner("~ PI DARK", subtitle="generate_svgs.py - icons/src/ -> icons/svg/")
    glyphs = load_glyphs()
    names = select_names(requested, glyphs)
    write_svgs(names, glyphs)
    logger.success(f"Generated {len(names)} SVG icons")


if __name__ == "__main__":
    args = parse_args()
    main(args.icons)

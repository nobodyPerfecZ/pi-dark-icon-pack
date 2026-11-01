#!/usr/bin/env python3
import argparse
import sys
from pathlib import Path

from loguru import logger

from banner import print_banner
from icon_defs import load_icons

SVG_DIR = Path(__file__).resolve().parent.parent / "icons" / "svg"

SVG_TAG = (
    '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 192 192" '
    'width="192" height="192">'
)


# Helper to generate full SVG with the dark circle background and the glyph
def make_svg(glyph_content: str) -> str:
    return f"""{SVG_TAG}
    <circle cx="96" cy="96" r="84" fill="#313133"/>
    {glyph_content}
</svg>"""


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(description="Generate icons/svg/ from icons/src/.")
    parser.add_argument(
        "icons",
        nargs="*",
        metavar="ICON",
        help="drawable names to generate, e.g. ic_aqua (default: every icon)",
    )
    return parser.parse_args()


def main(requested: list[str]) -> None:
    print_banner(
        "~ DARK ICON PACK", subtitle="generate_svgs.py - icons/src/ -> icons/svg/"
    )
    SVG_DIR.mkdir(parents=True, exist_ok=True)

    icons = {
        name: icon["glyph"] for name, icon in load_icons().items() if "glyph" in icon
    }

    # Write SVGs out to directory: every icon, or only the ones named as arguments.
    names = requested or list(icons)
    unknown = [n for n in names if n not in icons]
    if unknown:
        sys.exit(f"Unknown icon names: {', '.join(unknown)}")
    for name in names:
        (SVG_DIR / f"{name}.svg").write_text(make_svg(icons[name]))
        logger.info(f"Created {name}.svg")

    logger.success(f"{len(names)} SVG icons successfully generated!")


if __name__ == "__main__":
    main(parse_args().icons)

#!/usr/bin/env python3
import os
import sys

from banner import print_banner
from icon_defs import load_icons

script_dir = os.path.dirname(os.path.abspath(__file__))
svg_dir = os.path.abspath(os.path.join(script_dir, "..", "icons", "svg"))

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


def main(requested: list[str]) -> None:
    print_banner(
        "~ DARK ICON PACK", subtitle="generate_svgs.py - icons/src/ -> icons/svg/"
    )
    os.makedirs(svg_dir, exist_ok=True)

    icons = {
        name: icon["glyph"] for name, icon in load_icons().items() if "glyph" in icon
    }

    # Write SVGs out to directory: every icon, or only the ones named as arguments.
    names = requested or list(icons)
    unknown = [n for n in names if n not in icons]
    if unknown:
        sys.exit(f"Unknown icon names: {', '.join(unknown)}")
    for name in names:
        filepath = os.path.join(svg_dir, f"{name}.svg")
        with open(filepath, "w") as f:
            f.write(make_svg(icons[name]))
        print(f"Created {name}.svg")

    print(f"{len(names)} SVG icons successfully generated!")


if __name__ == "__main__":
    main(sys.argv[1:])

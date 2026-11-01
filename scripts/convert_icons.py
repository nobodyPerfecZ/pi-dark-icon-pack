#!/usr/bin/env python3
import sys
from pathlib import Path

from loguru import logger

from banner import print_banner

PROJECT_DIR = Path(__file__).resolve().parent.parent
SVG_DIR = PROJECT_DIR / "icons" / "svg"
OUT_DIR = PROJECT_DIR / "app" / "src" / "main" / "res" / "drawable-nodpi"
ICON_SIZE = 192


def main() -> None:
    print_banner(
        "~ DARK ICON PACK", subtitle="convert_icons.py - icons/svg/ -> drawable-nodpi/"
    )

    try:
        import cairosvg
    except ImportError:
        logger.error("cairosvg not found. Please run within the virtual environment.")
        sys.exit(1)

    OUT_DIR.mkdir(parents=True, exist_ok=True)

    svg_files = sorted(SVG_DIR.glob("*.svg"))
    if not svg_files:
        logger.warning(f"No SVG files found in {SVG_DIR}")
        sys.exit(0)

    logger.info(
        f"Converting {len(svg_files)} SVG icons to {ICON_SIZE}x{ICON_SIZE} PNG "
        "using cairosvg..."
    )
    converted = 0
    failed = 0

    for svg_file in svg_files:
        name_without_ext = svg_file.stem
        png_file = OUT_DIR / f"{name_without_ext}.png"

        try:
            cairosvg.svg2png(
                url=str(svg_file),
                write_to=str(png_file),
                output_width=ICON_SIZE,
                output_height=ICON_SIZE,
            )
            logger.info(f"Converted {name_without_ext}")
            converted += 1
        except Exception as e:  # noqa: BLE001 - keep converting remaining icons on any failure
            logger.error(f"Conversion of {name_without_ext} failed: {e}")
            failed += 1

    logger.info(f"Done: {converted} converted, {failed} failed.")
    logger.info(f"Output: {OUT_DIR}")


if __name__ == "__main__":
    main()

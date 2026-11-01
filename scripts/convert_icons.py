#!/usr/bin/env python3
import sys
from pathlib import Path
from types import ModuleType

from loguru import logger

from banner import print_banner

PROJECT_DIR = Path(__file__).resolve().parent.parent
SVG_DIR = PROJECT_DIR / "icons" / "svg"
OUT_DIR = PROJECT_DIR / "app" / "src" / "main" / "res" / "drawable-nodpi"
ICON_SIZE = 192


def load_cairosvg() -> ModuleType:
    """Import cairosvg, exiting with a hint when it is not installed."""
    try:
        import cairosvg
    except ImportError:
        logger.error("cairosvg not found. Please run within the virtual environment.")
        sys.exit(1)
    return cairosvg


def find_svgs() -> list[Path]:
    """Return every SVG in icons/svg/, exiting when there are none."""
    svg_files = sorted(SVG_DIR.glob("*.svg"))
    if not svg_files:
        logger.warning(f"No SVG files found in {SVG_DIR}")
        sys.exit(0)
    return svg_files


def convert_svg(cairosvg: ModuleType, svg_file: Path) -> bool:
    """Render one SVG to its PNG and return whether that worked."""
    try:
        cairosvg.svg2png(
            url=str(svg_file),
            write_to=str(OUT_DIR / f"{svg_file.stem}.png"),
            output_width=ICON_SIZE,
            output_height=ICON_SIZE,
        )
    except Exception as e:  # noqa: BLE001 - keep converting remaining icons on any failure
        logger.error(f"Conversion of {svg_file.stem} failed: {e}")
        return False
    logger.info(f"Converted {svg_file.stem}")
    return True


def convert_svgs(cairosvg: ModuleType, svg_files: list[Path]) -> int:
    """Render every SVG into drawable-nodpi/ and return how many worked."""
    OUT_DIR.mkdir(parents=True, exist_ok=True)
    logger.info(
        f"Converting {len(svg_files)} SVG icons to {ICON_SIZE}x{ICON_SIZE} PNG "
        "using cairosvg..."
    )
    return sum(convert_svg(cairosvg, svg_file) for svg_file in svg_files)


def main() -> None:
    """Render every SVG in icons/svg/ to a PNG drawable."""
    print_banner(
        "~ DARK ICON PACK", subtitle="convert_icons.py - icons/svg/ -> drawable-nodpi/"
    )
    cairosvg = load_cairosvg()
    svg_files = find_svgs()
    converted = convert_svgs(cairosvg, svg_files)
    logger.info(f"Done: {converted} converted, {len(svg_files) - converted} failed.")
    logger.info(f"Output: {OUT_DIR}")


if __name__ == "__main__":
    main()

#!/usr/bin/env python3
# Copyright (c) 2026 nobodyPerfecZ
# Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
# SPDX-License-Identifier: CC-BY-NC-SA-4.0

import argparse
import sys
from pathlib import Path
from types import ModuleType

from loguru import logger

from banner import print_banner

PROJECT_DIR = Path(__file__).resolve().parent.parent
SVG_DIR = PROJECT_DIR / "icons" / "svg"
OUT_DIR = PROJECT_DIR / "app" / "src" / "main" / "res" / "drawable-nodpi"
ICON_SIZE = 192


def parse_args() -> argparse.Namespace:
    """Parse the icon names from the command line."""
    parser = argparse.ArgumentParser(description="Render icons/svg/ to PNG drawables.")
    parser.add_argument(
        "icons",
        nargs="*",
        metavar="ICON",
        help="drawable names to render, e.g. ic_aqua (default: every icon)",
    )
    return parser.parse_args()


def load_cairosvg() -> ModuleType:
    """Import cairosvg, exiting with a hint when it is not installed."""
    try:
        import cairosvg
    except ImportError:
        logger.error("cairosvg not found. Please run within the virtual environment.")
        sys.exit(1)
    return cairosvg


def find_svgs(requested: list[str]) -> list[Path]:
    """Return the requested SVGs, or all of them, exiting when there are none."""
    if requested:
        svg_files = [SVG_DIR / f"{name}.svg" for name in requested]
        unknown = [svg.stem for svg in svg_files if not svg.is_file()]
        if unknown:
            sys.exit(f"Unknown icon names: {', '.join(unknown)}")
        return svg_files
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


def main(requested: list[str]) -> None:
    """Render the requested SVGs, or every SVG when none are requested."""
    print_banner(
        "~ PI DARK", subtitle="convert_icons.py - icons/svg/ -> drawable-nodpi/"
    )
    cairosvg = load_cairosvg()
    svg_files = find_svgs(requested)
    converted = convert_svgs(cairosvg, svg_files)
    logger.info(f"Done: {converted} converted, {len(svg_files) - converted} failed.")
    logger.info(f"Output: {OUT_DIR}")


if __name__ == "__main__":
    args = parse_args()
    main(args.icons)

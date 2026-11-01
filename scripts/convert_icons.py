#!/usr/bin/env python3
import sys
from pathlib import Path

from banner import print_banner

project_dir = Path(__file__).resolve().parent.parent
svg_dir = project_dir / "icons" / "svg"
out_dir = project_dir / "app" / "src" / "main" / "res" / "drawable-nodpi"


def main() -> None:
    print_banner(
        "~ DARK ICON PACK", subtitle="convert_icons.py - icons/svg/ -> drawable-nodpi/"
    )

    try:
        import cairosvg
    except ImportError:
        print("Error: cairosvg not found. Please run within the virtual environment.")
        sys.exit(1)

    out_dir.mkdir(parents=True, exist_ok=True)

    svg_files = sorted(svg_dir.glob("*.svg"))
    if not svg_files:
        print(f"No SVG files found in {svg_dir}")
        sys.exit(0)

    print(f"Converting {len(svg_files)} SVG icons to 192x192 PNG using cairosvg...")
    converted = 0
    failed = 0

    for svg_file in svg_files:
        name_without_ext = svg_file.stem
        png_file = out_dir / f"{name_without_ext}.png"

        try:
            cairosvg.svg2png(
                url=str(svg_file),
                write_to=str(png_file),
                output_width=192,
                output_height=192,
            )
            print(f"  ✓ {name_without_ext}")
            converted += 1
        except Exception as e:  # noqa: BLE001 - keep converting remaining icons on any failure
            print(f"  ✗ {name_without_ext} (conversion failed: {e})")
            failed += 1

    print(f"\nDone: {converted} converted, {failed} failed.")
    print(f"Output: {out_dir}")


if __name__ == "__main__":
    main()

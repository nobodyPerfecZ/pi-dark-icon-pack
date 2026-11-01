#!/usr/bin/env python3
import glob
import os
import sys

from banner import print_banner

script_dir = os.path.dirname(os.path.abspath(__file__))
svg_dir = os.path.abspath(os.path.join(script_dir, "..", "icons", "svg"))
out_dir = os.path.abspath(
    os.path.join(script_dir, "..", "app", "src", "main", "res", "drawable-nodpi")
)


def main() -> None:
    print_banner(
        "~ DARK ICON PACK", subtitle="convert_icons.py - icons/svg/ -> drawable-nodpi/"
    )

    try:
        import cairosvg
    except ImportError:
        print("Error: cairosvg not found. Please run within the virtual environment.")
        sys.exit(1)

    os.makedirs(out_dir, exist_ok=True)

    svg_files = sorted(glob.glob(os.path.join(svg_dir, "*.svg")))
    if not svg_files:
        print(f"No SVG files found in {svg_dir}")
        sys.exit(0)

    print(f"Converting {len(svg_files)} SVG icons to 192x192 PNG using cairosvg...")
    converted = 0
    failed = 0

    for svg_file in svg_files:
        filename = os.path.basename(svg_file)
        name_without_ext = os.path.splitext(filename)[0]
        png_file = os.path.join(out_dir, f"{name_without_ext}.png")

        try:
            cairosvg.svg2png(
                url=svg_file, write_to=png_file, output_width=192, output_height=192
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

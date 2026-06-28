#!/usr/bin/env bash
#
# Convert all SVG icons in icons/svg/ to 192x192 PNG files
# in app/src/main/res/drawable-nodpi/
#
# Requires: Inkscape (already installed at /usr/bin/inkscape)
#
# Usage: ./scripts/convert-icons.sh

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"
SVG_DIR="$PROJECT_DIR/icons/svg"
OUT_DIR="$PROJECT_DIR/app/src/main/res/drawable-nodpi"

# Check for inkscape
if ! command -v inkscape &>/dev/null; then
    echo "Error: inkscape not found."
    exit 1
fi

# Ensure output directory exists
mkdir -p "$OUT_DIR"

# Count files
svg_count=$(find "$SVG_DIR" -name '*.svg' 2>/dev/null | wc -l)
if [ "$svg_count" -eq 0 ]; then
    echo "No SVG files found in $SVG_DIR"
    exit 0
fi

echo "Converting $svg_count SVG icons to 192x192 PNG using Inkscape..."
echo ""

converted=0
failed=0

for svg_file in "$SVG_DIR"/*.svg; do
    filename=$(basename "$svg_file" .svg)
    png_file="$OUT_DIR/${filename}.png"

    if inkscape -w 192 -h 192 "$svg_file" -o "$png_file" &>/dev/null; then
        echo "  ✓ $filename"
        converted=$((converted + 1))
    else
        echo "  ✗ $filename (conversion failed)"
        failed=$((failed + 1))
    fi
done

echo ""
echo "Done: $converted converted, $failed failed."
echo "Output: $OUT_DIR"

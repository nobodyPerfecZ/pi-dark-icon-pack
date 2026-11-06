# Copyright (c) 2026 nobodyPerfecZ
# Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
# SPDX-License-Identifier: CC-BY-NC-SA-4.0

"""Startup banner for the scripts in this directory.

Block letters under a horizontal gradient in the app's two accent colours, with a
pi mark in front. Standard library only. The scripts import it as a sibling module
(`python3 scripts/<name>.py` puts this directory on sys.path). Run this file
directly to preview the banner.
"""

import os
import shutil
import sys
from typing import Literal, TextIO

RGB = tuple[int, int, int]
Align = Literal["top", "center", "bottom"]  # where shorter glyphs sit

# Rows of "0" and "1", one entry per row. Height 5; widths vary.
GLYPHS: dict[str, list[str]] = {
    " ": ["000"] * 5,
    "A": ["01110", "10001", "11111", "10001", "10001"],
    "B": ["11110", "10001", "11110", "10001", "11110"],
    "C": ["01111", "10000", "10000", "10000", "01111"],
    "D": ["11110", "10001", "10001", "10001", "11110"],
    "E": ["11111", "10000", "11110", "10000", "11111"],
    "F": ["11111", "10000", "11110", "10000", "10000"],
    "G": ["01111", "10000", "10011", "10001", "01111"],
    "H": ["10001", "10001", "11111", "10001", "10001"],
    "I": ["111", "010", "010", "010", "111"],
    "J": ["00111", "00010", "00010", "10010", "01100"],
    "K": ["10001", "10010", "11100", "10010", "10001"],
    "L": ["10000", "10000", "10000", "10000", "11111"],
    "M": ["10001", "11011", "10101", "10001", "10001"],
    "N": ["10001", "11001", "10101", "10011", "10001"],
    "O": ["01110", "10001", "10001", "10001", "01110"],
    "P": ["11110", "10001", "11110", "10000", "10000"],
    "Q": ["01110", "10001", "10101", "10010", "01101"],
    "R": ["11110", "10001", "11110", "10010", "10001"],
    "S": ["01111", "10000", "01110", "00001", "11110"],
    "T": ["11111", "00100", "00100", "00100", "00100"],
    "U": ["10001", "10001", "10001", "10001", "01110"],
    "V": ["10001", "10001", "10001", "01010", "00100"],
    "W": ["10001", "10001", "10101", "11011", "01010"],
    "X": ["10001", "01010", "00100", "01010", "10001"],
    "Y": ["10001", "01010", "00100", "00100", "00100"],
    "Z": ["11111", "00010", "00100", "01000", "11111"],
    "0": ["01110", "10011", "10101", "11001", "01110"],
    "1": ["010", "110", "010", "010", "111"],
    "2": ["11110", "00001", "01110", "10000", "11111"],
    "3": ["11110", "00001", "01110", "00001", "11110"],
    "4": ["10010", "10010", "11111", "00010", "00010"],
    "5": ["11111", "10000", "11110", "00001", "11110"],
    "6": ["01110", "10000", "11110", "10001", "01110"],
    "7": ["11111", "00001", "00010", "00100", "01000"],
    "8": ["01110", "10001", "01110", "10001", "01110"],
    "9": ["01110", "10001", "01111", "00001", "01110"],
    "-": ["00000", "00000", "11111", "00000", "00000"],
    ".": ["00", "00", "00", "00", "11"],
    # The mark: a pi, keyed on "~" since no banner text will contain it. Seven rows
    # against the letters' five: a doubled top bar over two legs, the left one kicking
    # out to the left at its foot and the right one to the right, as a set pi does.
    "~": [
        "111111111",
        "111111111",
        "001100110",
        "001100110",
        "001100110",
        "011000110",
        "110000011",
    ],
}

BLOCK, SHADE, EMPTY = "██", "░░", "  "  # two cells wide, so letters stay square
SHADE_RGB: RGB = (49, 49, 51)  # the icon tile's charcoal, #313133
START: RGB = (88, 103, 181)  # the app's light-theme accent, #5867B5
END: RGB = (214, 221, 247)  # the glyph colour and dark-theme accent, #D6DDF7


def _offset(height: int, glyph: list[str], align: Align) -> int:
    """The row a shorter glyph starts on inside a grid this tall."""
    if align == "top":
        return 0
    if align == "center":
        return (height - len(glyph)) // 2
    return height - len(glyph)


def _mask(text: str, align: Align) -> list[list[bool]]:
    """Text -> rows of booleans, one blank column between glyphs."""
    glyphs = [GLYPHS[c] for c in text.upper() if c in GLYPHS]
    height = max(len(g) for g in glyphs)
    rows: list[list[bool]] = []
    for y in range(height):
        row: list[bool] = []
        for g in glyphs:
            top = _offset(height, g, align)
            inside = top <= y < top + len(g)
            line = g[y - top] if inside else "0" * len(g[0])
            row.extend(ch == "1" for ch in line)
            row.append(False)
        rows.append(row[:-1])
    return rows


def _paint(cell: str, rgb: RGB, color: bool) -> str:
    """One cell, wrapped in a 24-bit colour escape unless colour is off."""
    if not color:
        return cell
    return f"\033[38;2;{rgb[0]};{rgb[1]};{rgb[2]}m{cell}"


def _render(text: str, start: RGB, end: RGB, color: bool, align: Align) -> list[str]:
    """Draw the letters, their shadow and the gradient into text rows."""
    mask = _mask(text, align)
    h, w = len(mask), len(mask[0])
    lines = []
    for y in range(h + 1):  # one extra row and column carry the shadow
        cells = []
        for x in range(w + 1):
            lit = y < h and x < w and mask[y][x]
            shade = y > 0 and x > 0 and mask[y - 1][x - 1]
            if lit:  # gradient across the full width, letters only
                t = x / max(w - 1, 1)
                rgb: RGB = (
                    round(start[0] + (end[0] - start[0]) * t),
                    round(start[1] + (end[1] - start[1]) * t),
                    round(start[2] + (end[2] - start[2]) * t),
                )
                cells.append(_paint(BLOCK, rgb, color))
            elif shade:
                cells.append(_paint(SHADE, SHADE_RGB, color))
            else:
                cells.append(EMPTY)
        line = "".join(cells).rstrip()
        lines.append(line + "\033[0m" if color and line else line)
    return lines


def _use_color(stream: TextIO) -> bool:
    """Whether this stream should be given ANSI colour at all."""
    if os.environ.get("NO_COLOR"):
        return False
    if os.environ.get("FORCE_COLOR"):
        return True
    ipython = sys.modules.get("IPython")
    if ipython is not None and ipython.get_ipython() is not None:
        return True  # a notebook renders ANSI without a TTY
    return hasattr(stream, "isatty") and stream.isatty()


def _lines(
    text: str, subtitle: str | None, start: RGB, end: RGB, color: bool, align: Align
) -> list[str]:
    """The rendered banner, with the subtitle appended when there is one."""
    lines = _render(text, start, end, color, align)
    if subtitle:
        lines.append(subtitle)
    return lines


def print_banner(
    text: str,
    subtitle: str | None = None,
    start: RGB = START,
    end: RGB = END,
    stream: TextIO | None = None,
    align: Align = "center",
) -> None:
    """Write the banner to a stream, stdout by default."""
    stream = stream or sys.stdout
    color = _use_color(stream)
    lines = _lines(text, subtitle, start, end, color, align)
    # The block letters run ~190 columns wide. On a narrower terminal they would wrap
    # into noise, so fall back to one plain line there.
    width = max(len(line) for line in _lines(text, None, start, end, False, align))
    on_terminal = color or (hasattr(stream, "isatty") and stream.isatty())
    if on_terminal and width > shutil.get_terminal_size().columns:
        lines = [
            f"\u03c0 {text.strip('~ ').lower()}"
            + (f" - {subtitle}" if subtitle else "")
        ]
    print("\n".join(lines), file=stream)


if __name__ == "__main__":
    print_banner("~ PI DARK", subtitle="banner preview")

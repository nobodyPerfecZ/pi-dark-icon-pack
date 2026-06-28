import re

# 1. Update generate_svgs.py
with open("scripts/generate_svgs.py", "r") as f:
    content = f.read()

new_svgs = """
    # 80. Claude
    "ic_claude": \"\"\"
    <g stroke="#D6DDF7" stroke-linecap="round">
        <path d="M 96 32 L 96 160 M 32 96 L 160 96" stroke-width="14"/>
        <path d="M 50 50 L 142 142 M 142 50 L 50 142" stroke-width="14"/>
        <path d="M 64 36 L 128 156 M 128 36 L 64 156 M 36 64 L 156 128 M 36 128 L 156 64" stroke-width="10"/>
    </g>
    \"\"\",
    
    # 81. Gemini
    "ic_gemini": \"\"\"<path d="M 96 32 C 96 72 72 96 32 96 C 72 96 96 120 96 160 C 96 120 120 96 160 96 C 120 96 96 72 96 32 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round"/>\"\"\",
    
    # 82. OpenAI
    "ic_openai": \"\"\"
    <g fill="none" stroke="#D6DDF7" stroke-width="10" stroke-linecap="round" stroke-linejoin="round">
        <polygon points="96,68 120,82 120,110 96,124 72,110 72,82"/>
        <path d="M 120 82 L 140 70 A 28 28 0 0 0 96 40 L 96 68"/>
        <path d="M 120 82 L 140 70 A 28 28 0 0 0 96 40 L 96 68" transform="rotate(60 96 96)"/>
        <path d="M 120 82 L 140 70 A 28 28 0 0 0 96 40 L 96 68" transform="rotate(120 96 96)"/>
        <path d="M 120 82 L 140 70 A 28 28 0 0 0 96 40 L 96 68" transform="rotate(180 96 96)"/>
        <path d="M 120 82 L 140 70 A 28 28 0 0 0 96 40 L 96 68" transform="rotate(240 96 96)"/>
        <path d="M 120 82 L 140 70 A 28 28 0 0 0 96 40 L 96 68" transform="rotate(300 96 96)"/>
    </g>
    \"\"\"
"""

content = content.replace('stroke-linecap="round"/>"""\n}', 'stroke-linecap="round"/>""",\n' + new_svgs + '\n}')
content = re.sub(r'print\("All \d+ SVG icons successfully generated!"\)', 'print("All 82 SVG icons successfully generated!")', content)

with open("scripts/generate_svgs.py", "w") as f:
    f.write(content)

# 2. Update generate_xmls.py
with open("scripts/generate_xmls.py", "r") as f:
    xml_content = f.read()

# I will add them to a new category "AI"
ai_category = """    "AI": [
        ("ic_claude", "com.anthropic.claude/com.anthropic.claude.MainActivity"),
        ("ic_gemini", "com.google.android.apps.bard/com.google.android.apps.bard.MainActivity"),
        ("ic_openai", "com.openai.chatgpt/com.openai.chatgpt.MainActivity")
    ],"""

if '"AI": [' not in xml_content:
    xml_content = xml_content.replace('    "Social": [', ai_category + '\n    "Social": [')

with open("scripts/generate_xmls.py", "w") as f:
    f.write(xml_content)

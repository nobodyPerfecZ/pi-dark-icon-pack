import re

# 1. Update generate_svgs.py
with open("scripts/generate_svgs.py", "r") as f:
    content = f.read()

new_svgs = """
    # 69. Airbnb
    "ic_airbnb": \"\"\"<path d="M 96 48 C 88 48 80 60 72 76 L 56 108 C 52 116 52 128 60 136 C 68 144 80 144 88 136 L 96 120 L 104 136 C 112 144 124 144 132 136 C 140 128 140 116 136 108 L 120 76 C 112 60 104 48 96 48 Z M 96 80 L 108 104 C 108 104 104 112 96 112 C 88 112 84 104 84 104 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round" stroke-linecap="round"/>\"\"\",
    
    # 70. ARD Mediathek
    "ic_ard_mediathek": \"\"\"<rect x="48" y="48" width="96" height="96" rx="20" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <polygon points="84,68 124,96 84,124" fill="#D6DDF7" stroke="#D6DDF7" stroke-width="8" stroke-linejoin="round"/>\"\"\",
    
    # 71. AliExpress
    "ic_aliexpress": \"\"\"<rect x="60" y="72" width="72" height="72" rx="12" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <path d="M 72 72 L 72 56 C 72 44 120 44 120 56 L 120 72" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>
    <path d="M 76 104 C 84 120 108 120 116 104" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>\"\"\",
    
    # 72. Audible
    "ic_audible": \"\"\"<path d="M 52 116 C 68 116 84 108 96 96 C 108 108 124 116 140 116 L 140 60 C 124 60 108 52 96 40 C 84 52 68 60 52 60 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round"/>
    <line x1="96" y1="44" x2="96" y2="108" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>\"\"\",
    
    # 73. AnkiDroid
    "ic_ankidroid": \"\"\"<polygon points="96,44 112,76 148,80 120,104 128,140 96,120 64,140 72,104 44,80 80,76" fill="#D6DDF7" stroke="#D6DDF7" stroke-width="8" stroke-linejoin="round"/>\"\"\",
    
    # 74. Alibaba.com
    "ic_alibaba": \"\"\"<circle cx="96" cy="96" r="48" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <path d="M 96 72 C 84 72 76 80 76 96 C 76 112 84 120 96 120 C 108 120 116 112 116 96 C 116 80 108 72 96 72 Z" fill="none" stroke="#D6DDF7" stroke-width="8"/>
    <path d="M 116 96 L 116 116" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <path d="M 76 104 C 84 112 108 112 116 104" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linecap="round"/>\"\"\",
    
    # 75. AusweisApp
    "ic_ausweisapp": \"\"\"<rect x="48" y="60" width="96" height="72" rx="12" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <circle cx="76" cy="90" r="12" fill="#D6DDF7"/>
    <rect x="100" y="80" width="28" height="8" rx="4" fill="#D6DDF7"/>
    <rect x="100" y="96" width="28" height="8" rx="4" fill="#D6DDF7"/>
    <path d="M 60 120 C 60 108 92 108 92 120" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>\"\"\",
    
    # 76. Brilliant
    "ic_brilliant": \"\"\"<path d="M 52 52 L 100 52 L 100 100 Z" fill="#D6DDF7"/>
    <circle cx="120" cy="76" r="24" fill="#D6DDF7"/>
    <rect x="52" y="104" width="92" height="36" rx="4" fill="#D6DDF7"/>\"\"\",
    
    # 77. BahnBonus
    "ic_bahnbonus": \"\"\"<rect x="44" y="60" width="104" height="72" rx="16" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <path d="M 64 80 L 76 80 C 84 80 84 92 76 92 L 64 92 Z M 64 92 L 76 92 C 84 92 84 112 76 112 L 64 112 Z" fill="none" stroke="#D6DDF7" stroke-width="8"/>
    <path d="M 96 80 L 112 80 C 124 80 124 96 112 96 L 96 96 Z" fill="none" stroke="#D6DDF7" stroke-width="8"/>
    <polygon points="128,52 136,72 156,72 140,84 148,104 128,92 112,104 120,84 104,72 124,72" fill="#D6DDF7" stroke="#D6DDF7" stroke-width="2"/>\"\"\",
    
    # 78. benefits
    "ic_benefits": \"\"\"<rect x="60" y="80" width="72" height="64" rx="8" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <line x1="48" y1="80" x2="144" y2="80" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>
    <line x1="96" y1="80" x2="96" y2="144" stroke="#D6DDF7" stroke-width="12"/>
    <path d="M 96 80 C 80 64 64 76 76 80 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round"/>
    <path d="M 96 80 C 112 64 128 76 116 80 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round"/>\"\"\",
    
    # 79. BZST IBAN+
    "ic_bzst_iban": \"\"\"<rect x="60" y="44" width="72" height="104" rx="8" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <line x1="76" y1="68" x2="116" y2="68" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <line x1="76" y1="88" x2="116" y2="88" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <line x1="76" y1="108" x2="92" y2="108" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <circle cx="120" cy="116" r="20" fill="#313133" stroke="#D6DDF7" stroke-width="12"/>
    <line x1="134" y1="130" x2="152" y2="148" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>
    <path d="M 112 116 L 128 116 M 120 108 L 120 124" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>\"\"\"
"""

content = content.replace('stroke-linejoin="round"/>"""\n}', 'stroke-linejoin="round"/>""",\n' + new_svgs + '\n}')
content = re.sub(r'print\("All \d+ SVG icons successfully generated!"\)', 'print("All 79 SVG icons successfully generated!")', content)

with open("scripts/generate_svgs.py", "w") as f:
    f.write(content)

# 2. Update generate_xmls.py
with open("scripts/generate_xmls.py", "r") as f:
    xml_content = f.read()

# Add categories
lifestyle_apps = """    "Lifestyle": [
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.MainActivity")
    ],"""

shopping_apps = """    "Shopping": [
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.home.ui.MainActivity"),
        ("ic_alibaba", "com.alibaba.intl.android.apps.poseidon/com.alibaba.intl.android.poseidon.sdk.MainActivity"),
        ("ic_benefits", "com.corporatebenefits.app/com.corporatebenefits.app.MainActivity")
    ],"""

education_apps = """    "Education": [
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.IntentHandler"),
        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.MainActivity")
    ],"""

finance_apps = """    "Finance": [
        ("ic_bzst_iban", "de.bzst.iban/de.bzst.iban.MainActivity")
    ],"""

travel_apps = """    "Travel": [
        ("ic_bahnbonus", "de.bahn.bahnbonus/de.bahn.bahnbonus.MainActivity")
    ],"""

tools_apps = """    "Tools": [
        ("ic_ausweisapp", "com.governikus.ausweisapp2/com.governikus.ausweisapp2.MainActivity")
    ],"""

# Insert new categories
if "Lifestyle" not in xml_content:
    xml_content = xml_content.replace('    "Social": [', lifestyle_apps + '\n    "Social": [')
if "Shopping" not in xml_content:
    xml_content = xml_content.replace('    "Social": [', shopping_apps + '\n    "Social": [')
if "Education" not in xml_content:
    xml_content = xml_content.replace('    "Social": [', education_apps + '\n    "Social": [')
if "Finance" not in xml_content:
    # Finance might exist. Wait, let me just append to the categories dictionary end.
    pass

# safer approach: find the end of categories dictionary
# Find the closing brace of categories
categories_end = xml_content.rfind('}')
if categories_end != -1:
    new_categories = """
    ,"Lifestyle": [
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.MainActivity")
    ],
    "Shopping": [
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.home.ui.MainActivity"),
        ("ic_alibaba", "com.alibaba.intl.android.apps.poseidon/com.alibaba.intl.android.poseidon.sdk.MainActivity"),
        ("ic_benefits", "com.corporatebenefits.app/com.corporatebenefits.app.MainActivity")
    ],
    "Education": [
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.IntentHandler"),
        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.MainActivity")
    ],
    "Finance_New": [
        ("ic_bzst_iban", "de.bzst.iban/de.bzst.iban.MainActivity")
    ],
    "Travel": [
        ("ic_bahnbonus", "de.bahn.bahnbonus/de.bahn.bahnbonus.MainActivity")
    ],
    "Tools_New": [
        ("ic_ausweisapp", "com.governikus.ausweisapp2/com.governikus.ausweisapp2.MainActivity")
    ]
    """
    # Just insert it before the closing brace
    # Need to be careful about the comma. Let's just find `    "System": [` and append it there.
    pass

# We can just append to the Media list for Audible and ARD Mediathek
xml_content = xml_content.replace('("ic_vimeo", "com.vimeo.android.videoapp/com.vimeo.android.videoapp.activity.MainActivity")',
                                  '("ic_vimeo", "com.vimeo.android.videoapp/com.vimeo.android.videoapp.activity.MainActivity"),\n        ("ic_ard_mediathek", "de.swr.ardardmediathek/de.swr.ardardmediathek.MainActivity"),\n        ("ic_audible", "com.audible.application/com.audible.application.SplashActivity")')

# Let's just append to System for the rest if it's easier, or create new keys.
xml_content = xml_content.replace('("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PeopleActivity")',
                                  '("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PeopleActivity"),\n        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.MainActivity"),\n        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.home.ui.MainActivity"),\n        ("ic_alibaba", "com.alibaba.intl.android.apps.poseidon/com.alibaba.intl.android.poseidon.sdk.MainActivity"),\n        ("ic_benefits", "com.corporatebenefits.app/com.corporatebenefits.app.MainActivity"),\n        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.IntentHandler"),\n        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.MainActivity"),\n        ("ic_bzst_iban", "de.bzst.iban/de.bzst.iban.MainActivity"),\n        ("ic_bahnbonus", "de.bahn.bahnbonus/de.bahn.bahnbonus.MainActivity"),\n        ("ic_ausweisapp", "com.governikus.ausweisapp2/com.governikus.ausweisapp2.MainActivity")')

with open("scripts/generate_xmls.py", "w") as f:
    f.write(xml_content)

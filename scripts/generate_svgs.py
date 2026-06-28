#!/usr/bin/env python3
import os

svg_dir = "/home/dennis/Projekte/android/nobody-dark/icons/svg"
os.makedirs(svg_dir, exist_ok=True)

# Helper to generate full SVG with the dark circle background and the glyph
def make_svg(glyph_content):
    return f"""<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 192 192" width="192" height="192">
    <circle cx="96" cy="96" r="84" fill="#313133"/>
    {glyph_content}
</svg>"""

icons = {
    # 1. Chrome
    "ic_chrome": """<circle cx="96" cy="96" r="34" fill="none" stroke="#D6DDF7" stroke-width="8"/>
    <circle cx="96" cy="96" r="14" fill="#D6DDF7"/>
    <path d="M 96 62 L 130 62 M 113 111 L 96 82 M 79 111 L 96 128" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>""",

    # 2. Gmail
    "ic_gmail": """<rect x="52" y="60" width="88" height="72" rx="16" fill="#D6DDF7"/>
    <path d="M 52 70 L 96 102 L 140 70" fill="none" stroke="#313133" stroke-width="8" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M 52 124 L 96 92 L 140 124" fill="none" stroke="#313133" stroke-width="8" stroke-linecap="round" stroke-linejoin="round"/>""",

    # 3. Google Maps
    "ic_google_maps": """<path d="M 96 44 C 72 44 52 64 52 88 C 52 116 96 156 96 156 C 96 156 140 116 140 88 C 140 64 120 44 96 44 Z" fill="#D6DDF7"/>
    <circle cx="96" cy="84" r="16" fill="#313133"/>""",

    # 4. YouTube
    "ic_youtube": """<rect x="46" y="56" width="100" height="80" rx="24" fill="#D6DDF7"/>
    <path d="M 86 78 L 86 114 L 116 96 Z" fill="#313133"/>""",

    # 5. Play Store
    "ic_play_store": """<path d="M 64 48 C 64 42 71 39 76 42 L 140 84 Q 146 88 140 92 L 76 134 C 71 137 64 134 64 128 Z" fill="#D6DDF7"/>""",

    # 6. Google Photos
    "ic_google_photos": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M12.678 16.672c0 2.175.002 4.565-.001 6.494-.001.576-.244.814-.817.833-7.045.078-8.927-7.871-4.468-11.334-1.95.016-4.019.007-5.986.007-1.351 0-1.414-.01-1.405-1.351.258-6.583 7.946-8.275 11.323-3.936L11.308.928c-.001-.695.212-.906.906-.925 6.409-.187 9.16 7.308 4.426 11.326l6.131.002c1.097 0 1.241.105 1.228 1.217-.223 6.723-7.802 8.376-11.321 4.124zm.002-15.284l-.003 9.972c6.56-.465 6.598-9.532.003-9.972zm-1.36 21.224l-.001-9.97c-6.927.598-6.29 9.726.002 9.97zM1.4 11.315l9.95.008c-.527-6.829-9.762-6.367-9.95-.008zm11.238 1.365c.682 6.875 9.67 6.284 9.977.01z"/>
    </g>""",

    # 7. Google Drive
    "ic_google_drive": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M12.01 1.485c-2.082 0-3.754.02-3.743.047.01.02 1.708 3.001 3.774 6.62l3.76 6.574h3.76c2.081 0 3.753-.02 3.742-.047-.005-.02-1.708-3.001-3.775-6.62l-3.76-6.574zm-4.76 1.73a789.828 789.861 0 0 0-3.63 6.319L0 15.868l1.89 3.298 1.885 3.297 3.62-6.335 3.618-6.33-1.88-3.287C8.1 4.704 7.255 3.22 7.25 3.214zm2.259 12.653-.203.348c-.114.198-.96 1.672-1.88 3.287a423.93 423.948 0 0 1-1.698 2.97c-.01.026 3.24.042 7.222.042h7.244l1.796-3.157c.992-1.734 1.85-3.23 1.906-3.323l.104-.167h-7.249z"/>
    </g>""",

    # 8. Google Calendar
    "ic_google_calendar": """<rect x="52" y="52" width="88" height="88" rx="20" fill="#D6DDF7"/>
    <rect x="64" y="44" width="12" height="16" rx="6" fill="#313133"/>
    <rect x="116" y="44" width="12" height="16" rx="6" fill="#313133"/>
    <circle cx="78" cy="80" r="8" fill="#313133"/>
    <circle cx="114" cy="80" r="8" fill="#313133"/>
    <circle cx="78" cy="112" r="8" fill="#313133"/>
    <circle cx="114" cy="112" r="8" fill="#313133"/>""",

    # 9. Google Keep
    "ic_google_keep": """<rect x="56" y="52" width="80" height="88" rx="16" fill="#D6DDF7"/>
    <circle cx="96" cy="86" r="22" fill="#313133"/>
    <rect x="88" y="102" width="16" height="8" rx="4" fill="#313133"/>
    <rect x="91" y="112" width="10" height="4" rx="2" fill="#313133"/>""",

    # 10. Google Messages
    "ic_google_messages": """<path d="M 96 48 C 68 48 46 68 46 92 C 46 104 52 115 62 122 L 54 144 Q 53 146 56 145 L 80 134 C 85 135 91 136 96 136 C 124 136 146 116 146 92 C 146 68 124 48 96 48 Z" fill="#D6DDF7"/>
    <circle cx="78" cy="92" r="8" fill="#313133"/>
    <circle cx="114" cy="92" r="8" fill="#313133"/>""",

    # 11. Phone
    "ic_phone": """<path d="M 64 52 C 58 52 52 58 52 64 C 52 108 84 140 128 140 C 134 140 140 134 140 128 L 126 104 C 124 100 118 100 114 104 L 106 112 C 92 104 84 96 76 82 L 84 74 C 88 70 88 64 84 60 Z" fill="#D6DDF7"/>""",

    # 12. Contacts
    "ic_contacts": """<circle cx="96" cy="74" r="22" fill="#D6DDF7"/>
    <path d="M 52 136 C 52 110 72 98 96 98 C 120 98 140 110 140 136 Z" fill="#D6DDF7"/>""",

    # 13. Files
    "ic_files": """<path d="M 52 56 C 52 50 58 48 64 48 L 88 48 L 100 60 L 132 60 C 138 60 140 64 140 70 L 140 128 C 140 134 138 136 132 136 L 52 136 C 46 136 44 134 44 128 Z" fill="#D6DDF7"/>""",

    # 14. Clock
    "ic_clock": """<circle cx="96" cy="96" r="44" stroke="#D6DDF7" stroke-width="10" fill="none"/>
    <path d="M 96 96 L 96 68 M 96 96 L 118 96" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>""",

    # 15. Calculator
    "ic_calculator": """<rect x="52" y="52" width="88" height="88" rx="20" fill="#D6DDF7"/>
    <line x1="72" y1="78" x2="88" y2="78" stroke="#313133" stroke-width="8" stroke-linecap="round"/>
    <line x1="80" y1="70" x2="80" y2="86" stroke="#313133" stroke-width="8" stroke-linecap="round"/>
    <line x1="108" y1="78" x2="124" y2="78" stroke="#313133" stroke-width="8" stroke-linecap="round"/>
    <line x1="72" y1="110" x2="88" y2="110" stroke="#313133" stroke-width="8" stroke-linecap="round"/>
    <line x1="72" y1="118" x2="88" y2="118" stroke="#313133" stroke-width="8" stroke-linecap="round"/>
    <circle cx="116" cy="114" r="8" fill="#313133"/>""",

    # 16. Instagram
    "ic_instagram": """<rect x="52" y="52" width="88" height="88" rx="24" stroke="#D6DDF7" stroke-width="10" fill="none"/>
    <circle cx="96" cy="96" r="22" stroke="#D6DDF7" stroke-width="8" fill="none"/>
    <circle cx="118" cy="74" r="6" fill="#D6DDF7"/>""",

    # 17. Facebook
    "ic_facebook": """<path d="M 112 144 L 112 104 L 124 104 L 128 88 L 112 88 L 112 76 C 112 70 114 66 122 66 L 130 66 L 130 50 C 126 50 118 48 110 48 C 94 48 84 58 84 76 L 84 88 L 68 88 L 68 104 L 84 104 L 84 144 Z" fill="#D6DDF7"/>""",

    # 18. Twitter
    "ic_twitter": """<path d="M144 68 C140 70 136 71 131 72 C136 69 139 65 141 60 C136 63 131 65 125 66 C120 61 114 58 107 58 C93 58 82 69 82 83 C82 85 82 87 83 89 C62 88 44 78 32 63 C30 67 29 71 29 76 C29 85 33 93 40 97 C36 97 33 96 30 94 C30 106 38 116 50 119 C48 119 46 120 43 120 C42 120 40 120 38 119 C41 129 50 136 61 136 C52 143 41 147 29 147 C27 147 25 147 23 147 C35 154 48 158 63 158 C111 158 137 118 137 84 C137 83 137 81 137 80 C142 76 146 72 149 68 Z" fill="#D6DDF7"/>""",

    # 19. Tiktok
    "ic_tiktok": """<path d="M 124 52 C 114 52 106 60 106 70 L 106 112 C 106 122 98 130 88 130 C 78 130 70 122 70 112 C 70 102 78 94 88 94 L 88 78 C 69 78 54 93 54 112 C 54 131 69 146 88 146 C 107 146 122 131 122 112 L 122 76 C 130 82 138 86 146 86 L 146 70 C 136 70 128 62 124 52 Z" fill="#D6DDF7"/>""",

    # 20. Snapchat
    "ic_snapchat": """<path d="M 96 48 C 76 48 60 62 60 84 C 60 92 64 99 70 104 C 68 106 64 108 58 108 C 54 108 52 112 54 115 C 58 122 68 124 74 122 C 78 128 86 132 96 132 C 106 132 114 128 118 122 C 124 124 134 122 138 115 C 140 112 138 108 134 108 C 128 108 124 106 122 104 C 128 99 132 92 132 84 C 132 62 116 48 96 48 Z" fill="#D6DDF7"/>""",

    # 21. Reddit
    "ic_reddit": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M16.388 3.199c1.104 0 1.999.895 1.999 1.999 0 1.105-.895 2-1.999 2-.946 0-1.739-.657-1.947-1.539v.002c-1.147.162-2.032 1.15-2.032 2.341v.007c1.776.067 3.4.567 4.686 1.363.473-.363 1.064-.58 1.707-.58 1.547 0 2.802 1.254 2.802 2.802 0 1.117-.655 2.081-1.601 2.531-.088 3.256-3.637 5.876-7.997 5.876-4.361 0-7.905-2.617-7.998-5.87-.954-.447-1.614-1.415-1.614-2.538 0-1.548 1.255-2.802 2.803-2.802.645 0 1.239.218 1.712.585 1.275-.79 2.881-1.291 4.64-1.365v-.01c0-1.663 1.263-3.034 2.88-3.207.188-.911.993-1.595 1.959-1.595Zm-8.085 8.376c-.784 0-1.459.78-1.506 1.797-.047 1.016.64 1.429 1.426 1.429.786 0 1.371-.369 1.418-1.385.047-1.017-.553-1.841-1.338-1.841Zm7.406 0c-.786 0-1.385.824-1.338 1.841.047 1.017.634 1.385 1.418 1.385.785 0 1.473-.413 1.426-1.429-.046-1.017-.721-1.797-1.506-1.797Zm-3.703 4.013c-.974 0-1.907.048-2.77.135-.147.015-.241.168-.183.305.483 1.154 1.622 1.964 2.953 1.964 1.33 0 2.47-.81 2.953-1.964.057-.137-.037-.29-.184-.305-.863-.087-1.795-.135-2.769-.135Z"/>
    </g>""",

    # 22. Linkedin
    "ic_linkedin": """<rect x="52" y="52" width="88" height="88" rx="20" fill="#D6DDF7"/>
    <rect x="66" y="80" width="12" height="42" fill="#313133"/>
    <circle cx="72" cy="68" r="7" fill="#313133"/>
    <path d="M 92 122 L 92 98 C 92 90 98 84 106 84 C 114 84 118 90 118 98 L 118 122" stroke="#313133" stroke-width="12" stroke-linecap="round" fill="none"/>
    <rect x="92" y="80" width="12" height="42" fill="#313133"/>""",

    # 23. Discord
    "ic_discord": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M20.317 4.3698a19.7913 19.7913 0 00-4.8851-1.5152.0741.0741 0 00-.0785.0371c-.211.3753-.4447.8648-.6083 1.2495-1.8447-.2762-3.68-.2762-5.4868 0-.1636-.3933-.4058-.8742-.6177-1.2495a.077.077 0 00-.0785-.037 19.7363 19.7363 0 00-4.8852 1.515.0699.0699 0 00-.0321.0277C.5334 9.0458-.319 13.5799.0992 18.0578a.0824.0824 0 00.0312.0561c2.0528 1.5076 4.0413 2.4228 5.9929 3.0294a.0777.0777 0 00.0842-.0276c.4616-.6304.8731-1.2952 1.226-1.9942a.076.076 0 00-.0416-.1057c-.6528-.2476-1.2743-.5495-1.8722-.8923a.077.077 0 01-.0076-.1277c.1258-.0943.2517-.1923.3718-.2914a.0743.0743 0 01.0776-.0105c3.9278 1.7933 8.18 1.7933 12.0614 0a.0739.0739 0 01.0785.0095c.1202.099.246.1981.3728.2924a.077.077 0 01-.0066.1276 12.2986 12.2986 0 01-1.873.8914.0766.0766 0 00-.0407.1067c.3604.698.7719 1.3628 1.225 1.9932a.076.076 0 00.0842.0286c1.961-.6067 3.9495-1.5219 6.0023-3.0294a.077.077 0 00.0313-.0552c.5004-5.177-.8382-9.6739-3.5485-13.6604a.061.061 0 00-.0312-.0286zM8.02 15.3312c-1.1825 0-2.1569-1.0857-2.1569-2.419 0-1.3332.9555-2.4189 2.157-2.4189 1.2108 0 2.1757 1.0952 2.1568 2.419 0 1.3332-.9555 2.4189-2.1569 2.4189zm7.9748 0c-1.1825 0-2.1569-1.0857-2.1569-2.419 0-1.3332.9554-2.4189 2.1569-2.4189 1.2108 0 2.1757 1.0952 2.1568 2.419 0 1.3332-.946 2.4189-2.1568 2.4189Z"/>
    </g>""",

    # 24. Whatsapp
    "ic_whatsapp": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347m-5.421 7.403h-.004a9.87 9.87 0 01-5.031-1.378l-.361-.214-3.741.982.998-3.648-.235-.374a9.86 9.86 0 01-1.51-5.26c.001-5.45 4.436-9.884 9.888-9.884 2.64 0 5.122 1.03 6.988 2.898a9.825 9.825 0 012.893 6.994c-.003 5.45-4.437 9.884-9.885 9.884"/>
    </g>""",

    # 25. Telegram
    "ic_telegram": """<path d="M 44 92 L 142 44 L 122 144 L 94 116 L 82 132 L 80 110 L 122 68 L 70 100 Z" fill="#D6DDF7"/>""",

    # 26. Signal
    "ic_signal": """<path d="M 96 44 C 68 44 46 66 46 94 C 46 110 54 124 66 132 L 60 148 L 78 142 Q 87 144 96 144 C 124 144 146 122 146 94 C 146 66 124 44 96 44 Z" fill="#D6DDF7"/>
    <path d="M 76 96 A 14 14 0 0 1 106 86" fill="none" stroke="#313133" stroke-width="6" stroke-linecap="round"/>
    <path d="M 68 96 A 24 24 0 0 1 116 76" fill="none" stroke="#313133" stroke-width="6" stroke-linecap="round"/>""",

    # 27. Messenger
    "ic_messenger": """<path d="M 96 44 C 68 44 46 66 46 94 C 46 108 52 120 62 128 L 56 148 L 78 140 C 84 142 90 144 96 144 C 124 144 146 122 146 94 C 146 66 124 44 96 44 Z" fill="#D6DDF7"/>
    <path d="M 76 110 L 102 86 L 118 104 L 116 78 L 90 102 L 74 84 Z" fill="#313133"/>""",

    # 28. Slack
    "ic_slack": """<path d="M 74 52 C 74 46 80 40 86 40 C 92 40 98 46 98 52 L 98 98 L 74 98 Z" fill="#D6DDF7"/>
    <path d="M 118 74 C 124 74 130 80 130 86 C 130 92 124 98 118 98 L 72 98 L 72 74 Z" fill="#D6DDF7" opacity="0.9"/>
    <path d="M 118 118 C 118 124 112 130 106 130 C 100 130 94 124 94 118 L 94 72 L 118 72 Z" fill="#D6DDF7" opacity="0.8"/>
    <path d="M 74 118 C 68 118 62 112 62 106 C 62 100 68 94 74 94 L 120 94 L 120 118 Z" fill="#D6DDF7" opacity="0.7"/>""",

    # 29. Spotify
    "ic_spotify": """<circle cx="96" cy="96" r="50" fill="#D6DDF7"/>
    <path d="M 68 84 Q 96 70 124 84" fill="none" stroke="#313133" stroke-width="8" stroke-linecap="round"/>
    <path d="M 72 98 Q 96 86 120 98" fill="none" stroke="#313133" stroke-width="6" stroke-linecap="round"/>
    <path d="M 78 112 Q 96 102 114 112" fill="none" stroke="#313133" stroke-width="5" stroke-linecap="round"/>""",

    # 30. Youtube Music
    "ic_youtube_music": """<circle cx="96" cy="96" r="48" stroke="#D6DDF7" stroke-width="8" fill="none"/>
    <circle cx="96" cy="96" r="32" stroke="#D6DDF7" stroke-width="6" fill="none"/>
    <path d="M 88 84 L 88 108 L 108 96 Z" fill="#D6DDF7"/>""",

    # 31. Netflix
    "ic_netflix": """<path d="M 64 50 L 80 50 L 80 142 L 64 142 Z" fill="#D6DDF7"/>
    <path d="M 112 50 L 128 50 L 128 142 L 112 142 Z" fill="#D6DDF7"/>
    <path d="M 64 50 L 128 142 L 112 142 L 64 50 Z" fill="#D6DDF7" opacity="0.8"/>""",

    # 32. Twitch
    "ic_twitch": """<path d="M 52 48 L 132 48 L 144 60 L 144 116 L 116 116 L 104 128 L 92 128 L 92 116 L 52 116 Z" fill="#D6DDF7"/>
    <rect x="76" y="68" width="10" height="24" rx="2" fill="#313133"/>
    <rect x="104" y="68" width="10" height="24" rx="2" fill="#313133"/>""",

    # 33. Podcasts
    "ic_podcasts": """<circle cx="96" cy="96" r="14" fill="#D6DDF7"/>
    <path d="M 96 116 L 96 142" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <path d="M 76 110 A 28 28 0 0 1 76 82" fill="none" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <path d="M 116 110 A 28 28 0 0 0 116 82" fill="none" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <path d="M 60 120 A 48 48 0 0 1 60 72" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linecap="round"/>
    <path d="M 132 120 A 48 48 0 0 0 132 72" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linecap="round"/>""",

    # 34. Firefox
    "ic_firefox": """<circle cx="96" cy="96" r="48" fill="#D6DDF7"/>
    <path d="M 96 48 C 69 48 48 69 48 96 C 48 123 69 144 96 144 C 112 144 126 136 134 124 C 122 126 110 120 102 112 C 94 104 96 92 102 84 C 108 76 118 78 122 70 C 124 66 122 60 116 56 C 110 52 104 48 96 48 Z" fill="#313133"/>
    <path d="M 122 70 Q 138 90 126 112" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linecap="round"/>""",

    # 35. Brave
    "ic_brave": """<path d="M 96 46 L 118 64 L 132 60 L 126 84 L 134 106 L 118 102 L 96 146 L 74 102 L 58 106 L 66 84 L 60 60 L 74 64 Z" fill="#D6DDF7"/>
    <circle cx="82" cy="80" r="6" fill="#313133"/>
    <circle cx="110" cy="80" r="6" fill="#313133"/>
    <path d="M 80 100 Q 96 112 112 100" stroke="#313133" stroke-width="5" stroke-linecap="round" fill="none"/>""",

    # 36. Samsung Internet
    "ic_samsung_internet": """<circle cx="96" cy="96" r="32" fill="#D6DDF7"/>
    <ellipse cx="96" cy="96" rx="52" ry="12" fill="none" stroke="#D6DDF7" stroke-width="8" transform="rotate(-30, 96, 96)"/>""",

    # 37. Settings
    "ic_settings": """<circle cx="96" cy="96" r="30" fill="#D6DDF7"/>
    <circle cx="96" cy="96" r="14" fill="#313133"/>
    <!-- Gear teeth circles -->
    <circle cx="96" cy="54" r="10" fill="#D6DDF7"/>
    <circle cx="96" cy="138" r="10" fill="#D6DDF7"/>
    <circle cx="54" cy="96" r="10" fill="#D6DDF7"/>
    <circle cx="138" cy="96" r="10" fill="#D6DDF7"/>
    <circle cx="66" cy="66" r="10" fill="#D6DDF7"/>
    <circle cx="126" cy="126" r="10" fill="#D6DDF7"/>
    <circle cx="66" cy="126" r="10" fill="#D6DDF7"/>
    <circle cx="126" cy="66" r="10" fill="#D6DDF7"/>""",

    # 38. Camera
    "ic_camera": """<rect x="52" y="66" width="88" height="60" rx="16" fill="#D6DDF7"/>
    <rect x="80" y="58" width="32" height="12" rx="6" fill="#D6DDF7"/>
    <circle cx="96" cy="96" r="20" fill="#313133"/>
    <circle cx="96" cy="96" r="8" fill="#D6DDF7"/>
    <circle cx="124" cy="78" r="4" fill="#313133"/>""",

    # 39. Gallery
    "ic_gallery": """<rect x="52" y="56" width="88" height="80" rx="16" fill="#D6DDF7"/>
    <path d="M 52 110 L 76 90 L 106 120 L 122 106 L 140 124 L 140 136 L 52 136 Z" fill="#313133"/>
    <circle cx="76" cy="80" r="8" fill="#313133"/>""",

    # 40. Contacts System
    "ic_contacts_system": """<circle cx="82" cy="74" r="16" fill="#D6DDF7"/>
    <path d="M 48 126 C 48 106 64 96 82 96 C 100 96 116 106 116 126 Z" fill="#D6DDF7"/>
    <circle cx="114" cy="80" r="12" fill="#D6DDF7" opacity="0.7"/>
    <path d="M 96 126 C 96 112 108 106 120 106 C 132 106 144 112 144 126 Z" fill="#D6DDF7" opacity="0.7"/>""",

    # 41. Calendar System
    "ic_calendar_system": """<rect x="52" y="52" width="88" height="88" rx="20" fill="#D6DDF7"/>
    <rect x="52" y="52" width="88" height="24" rx="20" fill="#4A7BD4"/>
    <rect x="70" y="44" width="8" height="18" rx="4" fill="#D6DDF7"/>
    <rect x="114" y="44" width="8" height="18" rx="4" fill="#D6DDF7"/>
    <circle cx="72" cy="94" r="6" fill="#313133"/>
    <circle cx="96" cy="94" r="6" fill="#313133"/>
    <circle cx="120" cy="94" r="6" fill="#313133"/>
    <circle cx="72" cy="116" r="6" fill="#313133"/>
    <circle cx="96" cy="116" r="6" fill="#313133"/>
    <circle cx="120" cy="116" r="6" fill="#313133"/>""",

    # 42. Weather
    "ic_weather": """<circle cx="110" cy="80" r="24" fill="#D6DDF7"/>
    <path d="M 72 120 C 62 120 54 112 54 102 C 54 94 60 86 68 84 C 72 70 84 62 98 62 C 112 62 122 72 126 84 C 134 86 138 94 138 102 C 138 112 130 120 120 120 Z" fill="#D6DDF7"/>
    <path d="M 72 120 C 62 120 54 112 54 102 C 54 94 60 86 68 84 C 72 70 84 62 98 62 L 98 84 L 126 84 C 134 86 138 94 138 102 C 138 112 130 120 120 120 Z" fill="#313133" opacity="0.3"/>""",

    # 43. Flashlight
    "ic_flashlight": """<path d="M 80 50 L 112 50 L 112 74 L 102 94 L 102 136 C 102 140 90 140 90 136 L 90 94 L 80 74 Z" fill="#D6DDF7"/>
    <rect x="91" y="98" width="10" height="16" rx="4" fill="#313133"/>
    <circle cx="96" cy="104" r="3" fill="#D6DDF7"/>""",

    # 44. Recorder
    "ic_recorder": """<rect x="80" y="52" width="32" height="64" rx="16" stroke="#D6DDF7" stroke-width="8" fill="none"/>
    <path d="M 64 80 L 64 96 C 64 114 78 124 96 124 C 114 124 128 114 128 96 L 128 80" fill="none" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <line x1="96" y1="124" x2="96" y2="142" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <line x1="76" y1="142" x2="116" y2="142" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>""",

    # 45. Outlook
    "ic_outlook": """<rect x="52" y="52" width="88" height="88" rx="20" fill="#D6DDF7"/>
    <circle cx="96" cy="96" r="24" fill="#313133"/>
    <path d="M 86 84 L 106 84 L 106 108 L 86 108 Z" fill="#D6DDF7"/>
    <path d="M 80 96 L 96 82 L 112 96" fill="none" stroke="#313133" stroke-width="6" stroke-linecap="round"/>""",

    # 46. Teams
    "ic_teams": """<circle cx="80" cy="70" r="16" fill="#D6DDF7"/>
    <path d="M 52 126 C 52 108 64 98 80 98 C 96 98 108 108 108 126 Z" fill="#D6DDF7"/>
    <circle cx="112" cy="76" r="12" fill="#D6DDF7" opacity="0.8"/>
    <path d="M 96 126 C 96 114 104 108 112 108 C 120 108 128 114 128 126 Z" fill="#D6DDF7" opacity="0.8"/>""",

    # 47. Notion
    "ic_notion": """<rect x="52" y="52" width="88" height="88" rx="20" fill="#D6DDF7"/>
    <path d="M 68 70 L 68 122 L 78 122 L 78 90 L 106 122 L 116 122 L 116 70 L 106 70 L 106 102 L 78 70 Z" fill="#313133"/>""",

    # 48. Todoist
    "ic_todoist": """<path d="M 52 64 L 64 52 L 96 84 L 128 52 L 140 64 L 96 108 Z" fill="#D6DDF7"/>
    <path d="M 52 96 L 64 84 L 96 116 L 128 84 L 140 96 L 96 140 Z" fill="#D6DDF7" opacity="0.8"/>""",

    # 49. Onenote
    "ic_onenote": """<rect x="52" y="52" width="88" height="88" rx="20" fill="#D6DDF7"/>
    <path d="M 52 52 L 96 52 L 96 140 L 52 140 Z" fill="#313133" opacity="0.3"/>
    <path d="M 76 76 L 76 116 L 86 116 L 86 96 L 106 116 L 116 116 L 116 76 L 106 76 L 106 96 L 86 76 Z" fill="#313133"/>""",

    # 50. Amazon
    "ic_amazon": """<path d="M 96 56 C 82 56 72 64 72 76 C 72 88 82 92 96 92 L 116 92 L 116 76 C 116 64 108 56 96 56 Z M 96 70 C 100 70 104 74 104 78 L 104 84 L 96 84 C 92 84 88 80 88 76 C 88 72 92 70 96 70 Z" fill="#D6DDF7"/>
    <path d="M 64 116 Q 96 136 128 116" fill="none" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <path d="M 120 110 L 128 116 L 122 124" fill="none" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round" stroke-linejoin="round"/>""",

    # 51. Paypal
    "ic_paypal": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M15.607 4.653H8.941L6.645 19.251H1.82L4.862 0h7.995c3.754 0 6.375 2.294 6.473 5.513-.648-.478-2.105-.86-3.722-.86m6.57 5.546c0 3.41-3.01 6.853-6.958 6.853h-2.493L11.595 24H6.74l1.845-11.538h3.592c4.208 0 7.346-3.634 7.153-6.949a5.24 5.24 0 0 1 2.848 4.686M9.653 5.546h6.408c.907 0 1.942.222 2.363.541-.195 2.741-2.655 5.483-6.441 5.483H8.714Z"/>
    </g>""",

    # 52. Ebay
    "ic_ebay": """<rect x="52" y="60" width="88" height="72" rx="16" fill="#D6DDF7"/>
    <text x="96" y="106" font-family="sans-serif" font-weight="bold" font-size="36" fill="#313133" text-anchor="middle">ebay</text>""",

    # 53. Banking
    "ic_banking": """<polygon points="96,44 48,72 144,72" fill="#D6DDF7"/>
    <rect x="56" y="80" width="12" height="40" rx="4" fill="#D6DDF7"/>
    <rect x="80" y="80" width="12" height="40" rx="4" fill="#D6DDF7"/>
    <rect x="104" y="80" width="12" height="40" rx="4" fill="#D6DDF7"/>
    <rect x="128" y="80" width="12" height="40" rx="4" fill="#D6DDF7"/>
    <rect x="44" y="124" width="104" height="12" rx="4" fill="#D6DDF7"/>""",

    # 54. Authenticator
    "ic_authenticator": """<circle cx="96" cy="96" r="48" stroke="#D6DDF7" stroke-width="10" fill="none"/>
    <path d="M 96 48 L 96 64 M 96 128 L 96 144 M 48 96 L 64 96 M 128 96 L 144 96" stroke="#D6DDF7" stroke-width="10" stroke-linecap="round"/>
    <path d="M 96 96 L 96 68 L 120 96 Z" fill="#D6DDF7"/>""",

    # 55. Bitwarden
    "ic_bitwarden": """<path d="M 96 44 C 96 44 136 50 136 84 C 136 118 96 148 96 148 C 96 148 56 118 56 84 C 56 50 96 44 96 44 Z" fill="#D6DDF7"/>
    <rect x="88" y="74" width="16" height="24" rx="8" fill="#313133"/>
    <circle cx="96" cy="80" r="4" fill="#D6DDF7"/>
    <path d="M 96 84 L 96 92" stroke="#313133" stroke-width="6" stroke-linecap="round"/>""",

    # 56. Uber
    "ic_uber": """<circle cx="96" cy="96" r="48" stroke="#D6DDF7" stroke-width="12" fill="none"/>
    <rect x="90" y="64" width="12" height="64" rx="6" fill="#D6DDF7"/>""",

    # 57. Shazam
    "ic_shazam": """<circle cx="96" cy="96" r="48" fill="#D6DDF7"/>
    <circle cx="86" cy="96" r="18" fill="#313133"/>
    <circle cx="106" cy="96" r="18" fill="#313133"/>
    <circle cx="86" cy="96" r="10" fill="#D6DDF7"/>
    <circle cx="106" cy="96" r="10" fill="#D6DDF7"/>
    <line x1="86" y1="96" x2="106" y2="96" stroke="#313133" stroke-width="16"/>""",

    # 58. Nova Launcher
    "ic_nova_launcher": """<rect x="52" y="52" width="88" height="88" rx="20" fill="#D6DDF7"/>
    <path d="M 96 64 L 68 88 L 68 124 L 124 124 L 124 88 Z" fill="#313133"/>
    <circle cx="96" cy="96" r="12" fill="#D6DDF7"/>""",

    # 59. Lawnchair
    "ic_lawnchair": """<path d="M 52 136 L 140 136 L 120 72 L 72 72 Z" fill="#D6DDF7"/>
    <line x1="60" y1="136" x2="68" y2="52" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <line x1="132" y1="136" x2="124" y2="52" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>""",

    # 60. Niagara
    "ic_niagara": """<path d="M 52 52 Q 96 112 140 52 L 140 76 Q 96 136 52 76 Z" fill="#D6DDF7"/>
    <path d="M 52 92 Q 96 152 140 92 L 140 104 Q 96 164 52 104 Z" fill="#D6DDF7" opacity="0.7"/>""",

    # 61. Bison
    "ic_bison": """
    <!-- Left Horn -->
    <path d="M 68 76 C 50 76 40 66 40 52 C 40 44 48 38 56 38 C 56 46 54 54 68 64 Z" fill="#D6DDF7"/>
    <!-- Right Horn -->
    <path d="M 124 76 C 142 76 152 66 152 52 C 152 44 144 38 136 38 C 136 46 138 54 124 64 Z" fill="#D6DDF7"/>
    <!-- Top Hair (Mane) -->
    <path d="M 68 76 C 68 66 72 58 76 52 C 80 46 86 48 90 52 C 94 44 100 44 104 52 C 108 48 114 46 118 52 C 122 58 124 66 124 76" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linecap="round" stroke-linejoin="round"/>
    <!-- Ears -->
    <path d="M 68 78 C 54 80 46 92 52 96 C 58 100 68 92 74 84" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M 124 78 C 138 80 146 92 140 96 C 134 100 124 92 118 84" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linecap="round" stroke-linejoin="round"/>
    <!-- Outer Face (Cheeks / Beard) -->
    <path d="M 70 84 C 64 100 60 114 66 124 L 60 130 L 72 142 L 76 152 L 86 144 L 96 160 L 106 144 L 116 152 L 120 142 L 132 130 L 126 124 C 132 114 128 100 122 84" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linejoin="round"/>
    <!-- Face Inner Lines -->
    <path d="M 76 86 C 84 90 88 102 88 120 M 116 86 C 108 90 104 102 104 120" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linecap="round"/>
    <!-- Snout -->
    <path d="M 80 120 L 112 120 C 118 120 118 132 110 132 C 104 132 102 126 96 126 C 90 126 88 132 82 132 C 74 132 74 120 80 120 Z" fill="none" stroke="#D6DDF7" stroke-width="6" stroke-linejoin="round"/>
    <!-- Eyes -->
    <circle cx="78" cy="112" r="5" fill="#D6DDF7"/>
    <circle cx="114" cy="112" r="5" fill="#D6DDF7"/>
    <!-- Eyebrows -->
    <path d="M 72 104 C 76 100 82 102 84 106 M 120 104 C 116 100 110 102 108 106" fill="none" stroke="#D6DDF7" stroke-width="5" stroke-linecap="round"/>
    <!-- Smile -->
    <path d="M 82 142 C 86 148 106 148 110 142" fill="none" stroke="#D6DDF7" stroke-width="5" stroke-linecap="round"/>""",

    # 62. Trade Republic
    "ic_trade_republic": """<path d="M 52 84 L 84 76 L 112 88 L 140 80" fill="none" stroke="#D6DDF7" stroke-width="20" stroke-linejoin="miter"/>
    <path d="M 52 116 L 84 108 L 112 120 L 140 112" fill="none" stroke="#D6DDF7" stroke-width="20" stroke-linejoin="miter"/>""",

    # 63. Blitzer.de PRO
    "ic_blitzer_de_pro": """<path d="M 64 72 L 96 44 L 128 72" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M 64 100 L 96 72 L 128 100" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M 64 128 L 96 100 L 128 128" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round" stroke-linejoin="round"/>""",

    # 64. Dott
    "ic_dott": """<circle cx="80" cy="108" r="28" fill="#D6DDF7"/>
    <circle cx="80" cy="108" r="14" fill="#313133"/>
    <rect x="94" y="52" width="14" height="60" rx="7" fill="#D6DDF7"/>
    <rect x="80" y="52" width="28" height="12" rx="6" fill="#D6DDF7"/>""",

    # 65. Behance
    "ic_behance": """<path d="M 50 60 L 50 132" fill="none" stroke="#D6DDF7" stroke-width="14" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M 50 60 L 76 60 C 90 60 90 96 76 96 L 50 96" fill="none" stroke="#D6DDF7" stroke-width="14" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M 50 96 L 80 96 C 96 96 96 132 80 132 L 50 132" fill="none" stroke="#D6DDF7" stroke-width="14" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M 104 116 C 104 140 144 140 144 116 C 144 92 104 92 104 116" fill="none" stroke="#D6DDF7" stroke-width="14" stroke-linecap="round" stroke-linejoin="round"/>
    <line x1="104" y1="116" x2="144" y2="116" stroke="#D6DDF7" stroke-width="14" stroke-linecap="round"/>
    <line x1="112" y1="72" x2="136" y2="72" stroke="#D6DDF7" stroke-width="14" stroke-linecap="round"/>""",

    # 66. VK
    "ic_vk": """<path d="M 48 72 L 72 128 L 88 128 L 104 96 C 104 96 112 116 120 124 C 128 132 140 132 140 132 L 144 132 L 124 108 L 144 72 L 128 72 L 112 100 L 104 72 Z" fill="#D6DDF7" stroke="#D6DDF7" stroke-width="8" stroke-linejoin="round"/>""",

    # 67. SoundCloud
    "ic_soundcloud": """<rect x="44" y="96" width="6" height="24" rx="3" fill="#D6DDF7"/>
    <rect x="54" y="88" width="6" height="32" rx="3" fill="#D6DDF7"/>
    <rect x="64" y="76" width="6" height="44" rx="3" fill="#D6DDF7"/>
    <rect x="74" y="84" width="6" height="36" rx="3" fill="#D6DDF7"/>
    <rect x="84" y="72" width="6" height="48" rx="3" fill="#D6DDF7"/>
    <path d="M 94 120 L 94 84 C 94 68 116 64 124 76 C 132 68 152 76 148 96 C 156 100 156 120 144 120 Z" fill="#D6DDF7"/>""",

    # 68. Vimeo
    "ic_vimeo": """<path d="M 48 84 Q 60 76 68 88 Q 80 120 84 120 Q 92 120 120 64 Q 140 56 144 76 Q 136 104 124 120 Q 104 144 84 144 Q 64 144 56 108 Q 52 108 44 116 Z" fill="#D6DDF7" stroke="#D6DDF7" stroke-width="8" stroke-linejoin="round"/>""",

    # 69. Airbnb
    "ic_airbnb": """<path d="M 96 48 C 88 48 80 60 72 76 L 56 108 C 52 116 52 128 60 136 C 68 144 80 144 88 136 L 96 120 L 104 136 C 112 144 124 144 132 136 C 140 128 140 116 136 108 L 120 76 C 112 60 104 48 96 48 Z M 96 80 L 108 104 C 108 104 104 112 96 112 C 88 112 84 104 84 104 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round" stroke-linecap="round"/>""",
    
    # 70. ARD Mediathek
    "ic_ard_mediathek": """<g transform="translate(26, 76) scale(0.01455)" fill="#D6DDF7">
        <path d="M8694.6,0c511.4,0,926.2,414.7,926.2,926.3c0,511.4-414.8,926.2-926.2,926.2s-926.2-414.8-926.2-926.2C7768.4,414.7,8183.2,0,8694.6,0 M9066.4,1301.2V374.1l-932.2,334.7v230.4l308.8-111.6v696.9L9066.4,1301.2z M8694.6,135.9c-436.4,0-790.3,353.8-790.3,790.4c0,436.4,353.9,790.3,790.3,790.3s790.2-353.9,790.2-790.3C9484.8,489.7,9131,135.9,8694.6,135.9 M1323.1,1811.2H814.5l244.1-835.1L1323.1,1811.2z M4697.1,2684.1l-27.5-257.8c-319.6,61.9-223.4-787-594.5-831.6c267.9-85.9,460.5-288.7,460.5-598c0-426.2-319.7-622-855.8-622c-329.9,0-756,17.1-841.9,17.1h-261.2v216.5c85.9,51.6,188.9,120.3,285.2,147.8v1591c-106.5,27.7-199.3,89.4-285.2,144.5v219.9h1061.8v-219.9c-58.4-51.6-120.3-106.6-199.3-144.5v-573.8h103.1c357.4,0,233.7,976.1,759.5,976.1C4429,2749.4,4580.2,2732.1,4697.1,2684.1 M3937.6,1075.7c0,226.8-113.4,367.7-343.7,367.7h-154.6V721.8c30.8-6.9,85.9-13.8,137.5-13.8C3837.9,708,3937.6,879.8,3937.6,1075.7 M7376.6,1502c0-811.1-412.3-1123.9-1158.1-1123.9c-312.8,0-701,13.8-886.7,13.8h-278.3v216.5c85.9,51.6,189,120.3,285.3,151.2v1584.2c-106.5,27.5-199.4,92.8-285.3,147.8v219.9h288.7c103.1,0,467.3,13.8,718.4,13.8C6809.5,2725.3,7376.6,2295.7,7376.6,1502 M6768.3,1553.4c0,560.2-244,807.7-556.7,807.7c-137.4,0-223.4-10.4-295.6-34.4V718.3c61.9-6.9,130.5-10.3,206.2-10.3C6637.7,708,6768.3,1099.8,6768.3,1553.4 M2285.4,2711.5v-219.9c-41.3-51.6-99.7-99.6-165-140.9l-677-1965.8h-567l-677,1965.8C123.8,2385,55,2436.6,0,2491.6v219.9h855.8v-219.9c-58.4-55-123.7-103-199.3-140.9l65.3-216.5h697.6l72.2,216.5c-75.7,34.3-147.8,85.8-209.7,140.9v219.9L2285.4,2711.5L2285.4,2711.5z"/>
    </g>""",
    
    # 70b. Post & DHL
    "ic_post_dhl": """<!-- Posthorn -->
    <g transform="translate(46, 30) scale(0.56) translate(-749.2, -20)" fill="#D6DDF7">
        <path d="M808.3036,155.5909h24.0484l-24.2852,24.5768h-24.0484L808.3036,155.5909z M775.8652,155.5909l-24.2836,24.5768H775.63l24.285-24.5768H775.8652z M837.931,155.5909l24.2853,24.5768h24.0497l-24.2852-24.5768H837.931z M870.3695,155.5909l24.2851,24.5768h24.0482l-24.2851-24.5768H870.3695z M833.3171,151.1679c-63.0339-0.0221-87.4006-54.823-84.1217-96.3531l18.5136-5.8886c-3.0123,23.6295,4.3076,40.6769,9.3507,48.4875c-6.0053-33.4303,19.2272-60.4939,50.8159-60.516c28.4107-0.0192,51.9113,20.7296,51.8003,50.4977c4.1654-11.3619,7.0667-28.6594,7.6677-40.7672l42.6596,10.6179C926.5927,107.3241,889.0341,151.1856,833.3171,151.1679z M862.1066,88.4463c0-18.857-15.285-34.1437-34.1434-34.1437c-18.8572,0-34.1437,15.2866-34.1437,34.1437c0,18.8592,15.2864,34.1451,34.1437,34.1451C846.8215,122.5915,862.1066,107.3056,862.1066,88.4463z"/>
    </g>
    <!-- DHL -->
    <g transform="translate(46, 91.7) scale(4.2)" fill="#D6DDF7">
        <path d="M4.22 10.303l-.767 1.043h4.18c.21 0 .208.078.105.218-.105.142-.28.39-.386.534-.054.073-.154.207.171.207h1.71l.505-.69c.314-.426.028-1.312-1.095-1.312H4.22zm7.204 0l-1.475 2.002h5.39l1.473-2.002H14.61l-.843 1.146h-.985l.846-1.146h-2.203zm6.105 0l-1.474 2.002h2.334l1.472-2.002H17.53zm-12.845 1.3l-1.54 2.094h3.754c1.24 0 1.932-.844 2.145-1.136h-2.56c-.326 0-.226-.133-.172-.207.107-.143.283-.388.388-.53.104-.14.107-.22-.105-.22h-1.91zM0 12.562v.242h3.398l.176-.242H0zm9.762 0l-.836 1.136h2.203l.836-1.136H9.762zm3.185 0l-.836 1.136h2.203l.836-1.136h-2.203zm2.918 0s-.159.22-.238.326c-.276.374-.033.81.87.81h3.538l.834-1.136h-5.004zm5.408 0l-.177.242H24v-.242h-2.727zM0 13.01v.24h3.068l.178-.24H0zm20.943 0l-.175.24H24v-.24h-3.057zM0 13.457v.24h2.74l.176-.24H0zm20.615 0l-.177.24H24v-.24h-3.385z"/>
    </g>""",
    
    # 71. AliExpress
    "ic_aliexpress": """<g fill="#D6DDF7">
        <path d="M58,52h76c5.5,0,10,4.5,10,10v60c0,11-9,20-20,20H68c-11,0-20-9-20-20V62C48,56.5,52.5,52,58,52z" fill="none" stroke="#D6DDF7" stroke-width="8" stroke-linejoin="round"/>
        <path d="M72,68c0,16.6,10.7,30,24,30s24-13.4,24-30" fill="none" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
        <circle cx="72" cy="68" r="6"/>
        <circle cx="120" cy="68" r="6"/>
    </g>""",
    
    # 72. Audible
    "ic_audible": """<path d="M 52 116 C 68 116 84 108 96 96 C 108 108 124 116 140 116 L 140 60 C 124 60 108 52 96 40 C 84 52 68 60 52 60 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round"/>
    <line x1="96" y1="44" x2="96" y2="108" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>""",
    
    # 73. AnkiDroid
    "ic_ankidroid": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="m15.845 22.627-.169.131-.182.091c-.109.042-.23.069-.362.079-.27.021-.611-.036-.989-.16-.686-.223-1.537-.67-2.256-.973-.343-.145-.633-.281-.829-.254-.197.027-.44.236-.73.467-.611.486-1.311 1.145-1.91 1.546-.331.22-.644.368-.91.42-.13.026-.255.032-.37.021l-.201-.038-.196-.082-.177-.119-.143-.145a1.3 1.3 0 0 1-.187-.32c-.104-.25-.154-.593-.154-.99.001-.721.164-1.669.23-2.447.031-.37.07-.687-.016-.866-.087-.178-.359-.345-.67-.55-.65-.431-1.494-.893-2.06-1.34-.312-.246-.548-.498-.681-.735a1.3 1.3 0 0 1-.134-.345l-.025-.202.016-.213.059-.205.094-.18c.064-.097.145-.191.246-.277.207-.175.517-.33.895-.452.685-.222 1.637-.361 2.397-.539.362-.084.676-.145.819-.281.144-.138.217-.45.316-.808.209-.752.387-1.696.638-2.373.138-.373.305-.676.489-.874.091-.098.187-.176.286-.235l.185-.086.207-.051.214-.006.2.033c.113.03.226.079.339.148.231.143.473.389.706.711.424.584.85 1.446 1.253 2.114.192.318.347.598.522.692.174.094.494.068.865.052.78-.034 1.734-.157 2.455-.128.397.017.736.081.983.195.12.055.223.123.31.201l.14.148.112.181.072.201.03.202c.007.115-.005.238-.036.368-.063.263-.223.57-.457.891-.425.583-1.113 1.254-1.623 1.845-.244.281-.463.514-.498.71-.035.194.089.49.219.838.273.731.684 1.601.879 2.295.108.382.151.725.119.995-.015.131-.049.252-.095.358l-.098.179zm-1.54-18.929c-.018-.057-.07-.226-.122-.346-.17-.387-.418-.846-.544-1.216-.166-.483-.099-.88.102-1.096.201-.214.592-.308 1.086-.177.377.1.851.316 1.249.458.125.044.297.084.354.096.047-.032.193-.134.291-.221.316-.282.675-.659.988-.894.408-.305.807-.366 1.074-.241.266.124.476.468.504.977.021.391-.037.909-.049 1.331-.004.132.011.309.017.366.046.035.187.142.301.209.365.213.835.438 1.155.662.417.294.597.655.56.947-.035.293-.296.599-.773.782-.365.141-.875.246-1.28.364-.126.037-.29.106-.343.129-.019.056-.077.223-.105.351-.091.413-.159.93-.274 1.304-.151.487-.438.77-.727.826s-.661-.098-.983-.494c-.246-.303-.504-.756-.742-1.105-.074-.11-.19-.243-.229-.287-.058-.001-.235-.004-.366.009-.421.042-.933.135-1.324.141-.51.008-.867-.177-1.011-.435-.142-.257-.11-.659.167-1.088.212-.328.563-.713.822-1.047.08-.104.171-.256.202-.305"/>
    </g>""",
    
    # 74. Alibaba.com
    "ic_alibaba": """<g transform="translate(38, 38) scale(0.11)" fill="#D6DDF7">
        <path d="M602.9 669.8c-37.2 2.6-33.6-17.3-11.5-46.2 50.4-67.2 143.7-158.5 147.9-225.2 5.8-86.6-81.3-113.4-171-113.4-62.4 1.6-127 18.9-171 34.6-151.6 53.5-246.6 137.5-306.9 232-62.4 93.4-43 183.2 91.8 185.8 101.8-4.2 170.5-32.5 239.7-68.2.5 0-192.5 55.1-263.9 14.7-7.9-4.2-15.7-10-17.8-26.2 0-33.1 54.6-67.7 86.6-78.7v-56.7c64.5 22.6 140.6 16.3 205.7-32 2.1 5.8 4.2 13.1 3.7 21h11c2.6-22.6-12.6-44.6-37.8-46.2 7.3 5.8 12.6 10.5 15.2 14.7l-1 1-.5.5c-83.9 58.8-165.3 31.5-173.1 29.9l46.7-45.7-13.1-33.1c92.9-32.5 169.5-56.2 296.9-78.7l-28.5-23 14.7-8.9c75.5 21 126.4 36.7 123.8 76.6-1 6.8-3.7 14.7-7.9 23.1C660.1 466.1 594 538 567.2 569c-17.3 20.5-34.6 39.4-46.7 58.3-13.6 19.4-20.5 37.3-21 53.5 2.6 131.8 391.4-61.9 468-112.9-111.7 47.8-232.9 93.5-364.6 101.9zm85-302.9c2.8 5.2 4.1 11.6 4.1 19.1-.1-6.8-1.4-13.3-4.1-19.1z"/>
    </g>""",
    
    # 75. AusweisApp
    "ic_ausweisapp": """<rect x="48" y="60" width="96" height="72" rx="12" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <circle cx="76" cy="90" r="12" fill="#D6DDF7"/>
    <rect x="100" y="80" width="28" height="8" rx="4" fill="#D6DDF7"/>
    <rect x="100" y="96" width="28" height="8" rx="4" fill="#D6DDF7"/>
    <path d="M 60 120 C 60 108 92 108 92 120" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>""",
    
    # 76. Brilliant
    "ic_brilliant": """<path d="M 52 52 L 100 52 L 100 100 Z" fill="#D6DDF7"/>
    <circle cx="120" cy="76" r="24" fill="#D6DDF7"/>
    <rect x="52" y="104" width="92" height="36" rx="4" fill="#D6DDF7"/>""",
    
    # 77. BahnBonus
    "ic_bahnbonus": """<rect x="44" y="60" width="104" height="72" rx="16" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <path d="M 64 80 L 76 80 C 84 80 84 92 76 92 L 64 92 Z M 64 92 L 76 92 C 84 92 84 112 76 112 L 64 112 Z" fill="none" stroke="#D6DDF7" stroke-width="8"/>
    <path d="M 96 80 L 112 80 C 124 80 124 96 112 96 L 96 96 Z" fill="none" stroke="#D6DDF7" stroke-width="8"/>
    <polygon points="128,52 136,72 156,72 140,84 148,104 128,92 112,104 120,84 104,72 124,72" fill="#D6DDF7" stroke="#D6DDF7" stroke-width="2"/>""",
    
    # 78. benefits
    "ic_benefits": """<rect x="60" y="80" width="72" height="64" rx="8" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <line x1="48" y1="80" x2="144" y2="80" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>
    <line x1="96" y1="80" x2="96" y2="144" stroke="#D6DDF7" stroke-width="12"/>
    <path d="M 96 80 C 80 64 64 76 76 80 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round"/>
    <path d="M 96 80 C 112 64 128 76 116 80 Z" fill="none" stroke="#D6DDF7" stroke-width="12" stroke-linejoin="round"/>""",
    
    # 79. BZST IBAN+
    "ic_bzst_iban": """<rect x="60" y="44" width="72" height="104" rx="8" fill="none" stroke="#D6DDF7" stroke-width="12"/>
    <line x1="76" y1="68" x2="116" y2="68" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <line x1="76" y1="88" x2="116" y2="88" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <line x1="76" y1="108" x2="92" y2="108" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>
    <circle cx="120" cy="116" r="20" fill="#313133" stroke="#D6DDF7" stroke-width="12"/>
    <line x1="134" y1="130" x2="152" y2="148" stroke="#D6DDF7" stroke-width="12" stroke-linecap="round"/>
    <path d="M 112 116 L 128 116 M 120 108 L 120 124" stroke="#D6DDF7" stroke-width="8" stroke-linecap="round"/>""",

    # 80. Claude
    "ic_claude": """<g transform="translate(36, 36) scale(1.2)" fill="#D6DDF7">
        <path d="m19.6 66.5 19.7-11 .3-1-.3-.5h-1l-3.3-.2-11.2-.3L14 53l-9.5-.5-2.4-.5L0 49l.2-1.5 2-1.3 2.9.2 6.3.5 9.5.6 6.9.4L38 49.1h1.6l.2-.7-.5-.4-.4-.4L29 41l-10.6-7-5.6-4.1-3-2-1.5-2-.6-4.2 2.7-3 3.7.3.9.2 3.7 2.9 8 6.1L37 36l1.5 1.2.6-.4.1-.3-.7-1.1L33 25l-6-10.4-2.7-4.3-.7-2.6c-.3-1-.4-2-.4-3l3-4.2L28 0l4.2.6L33.8 2l2.6 6 4.1 9.3L47 29.9l2 3.8 1 3.4.3 1h.7v-.5l.5-7.2 1-8.7 1-11.2.3-3.2 1.6-3.8 3-2L61 2.6l2 2.9-.3 1.8-1.1 7.7L59 27.1l-1.5 8.2h.9l1-1.1 4.1-5.4 6.9-8.6 3-3.5L77 13l2.3-1.8h4.3l3.1 4.7-1.4 4.9-4.4 5.6-3.7 4.7-5.3 7.1-3.2 5.7.3.4h.7l12-2.6 6.4-1.1 7.6-1.3 3.5 1.6.4 1.6-1.4 3.4-8.2 2-9.6 2-14.3 3.3-.2.1.2.3 6.4.6 2.8.2h6.8l12.6 1 3.3 2 1.9 2.7-.3 2-5.1 2.6-6.8-1.6-16-3.8-5.4-1.3h-.8v.4l4.6 4.5 8.3 7.5L89 80.1l.5 2.4-1.3 2-1.4-.2-9.2-7-3.6-3-8-6.8h-.5v.7l1.8 2.7 9.8 14.7.5 4.5-.7 1.4-2.6 1-2.7-.6-5.8-8-6-9-4.7-8.2-.5.4-2.9 30.2-1.3 1.5-3 1.2-2.5-2-1.4-3 1.4-6.2 1.6-8 1.3-6.4 1.2-7.9.7-2.6v-.2H49L43 72l-9 12.3-7.2 7.6-1.7.7-3-1.5.3-2.8L24 86l10-12.8 6-7.9 4-4.6-.1-.5h-.3L17.2 77.4l-4.7.6-2-2 .2-3 1-1 8-5.5Z"/>
    </g>""",
    
    # 81. Gemini
    "ic_gemini": """<path d="M 96 32 C 96 72 72 96 32 96 C 72 96 96 120 96 160 C 96 120 120 96 160 96 C 120 96 96 72 96 32 Z" fill="#D6DDF7"/>""",
    
    # 82. OpenAI
    "ic_openai": """<g transform="translate(32, 32) scale(0.4)" fill="#D6DDF7">
        <path d="m297.06 130.97c7.26-21.79 4.76-45.66-6.85-65.48-17.46-30.4-52.56-46.04-86.84-38.68-15.25-17.18-37.16-26.95-60.13-26.81-35.04-.08-66.13 22.48-76.91 55.82-22.51 4.61-41.94 18.7-53.31 38.67-17.59 30.32-13.58 68.54 9.92 94.54-7.26 21.79-4.76 45.66 6.85 65.48 17.46 30.4 52.56 46.04 86.84 38.68 15.24 17.18 37.16 26.95 60.13 26.8 35.06.09 66.16-22.49 76.94-55.86 22.51-4.61 41.94-18.7 53.31-38.67 17.57-30.32 13.55-68.51-9.94-94.51zm-120.28 168.11c-14.03.02-27.62-4.89-38.39-13.88.49-.26 1.34-.73 1.89-1.07l63.72-36.8c3.26-1.85 5.26-5.32 5.24-9.07v-89.83l26.93 15.55c.29.14.48.42.52.74v74.39c-.04 33.08-26.83 59.9-59.91 59.97zm-128.84-55.03c-7.03-12.14-9.56-26.37-7.15-40.18.47.28 1.3.79 1.89 1.13l63.72 36.8c3.23 1.89 7.23 1.89 10.47 0l77.79-44.92v31.1c.02.32-.13.63-.38.83l-64.41 37.19c-28.69 16.52-65.33 6.7-81.92-21.95zm-16.77-139.09c7-12.16 18.05-21.46 31.21-26.29 0 .55-.03 1.52-.03 2.2v73.61c-.02 3.74 1.98 7.21 5.23 9.06l77.79 44.91-26.93 15.55c-.27.18-.61.21-.91.08l-64.42-37.22c-28.63-16.58-38.45-53.21-21.95-81.89zm221.26 51.49-77.79-44.92 26.93-15.54c.27-.18.61-.21.91-.08l64.42 37.19c28.68 16.57 38.51 53.26 21.94 81.94-7.01 12.14-18.05 21.44-31.2 26.28v-75.81c.03-3.74-1.96-7.2-5.2-9.06zm26.8-40.34c-.47-.29-1.3-.79-1.89-1.13l-63.72-36.8c-3.23-1.89-7.23-1.89-10.47 0l-77.79 44.92v-31.1c-.02-.32.13-.63.38-.83l64.41-37.16c28.69-16.55 65.37-6.7 81.91 22 6.99 12.12 9.52 26.31 7.15 40.1zm-168.51 55.43-26.94-15.55c-.29-.14-.48-.42-.52-.74v-74.39c.02-33.12 26.89-59.96 60.01-59.94 14.01 0 27.57 4.92 38.34 13.88-.49.26-1.33.73-1.89 1.07l-63.72 36.8c-3.26 1.85-5.26 5.31-5.24 9.06l-.04 89.79zm14.63-31.54 34.65-20.01 34.65 20v40.01l-34.65 20-34.65-20z"/>
    </g>""",

    # 83. Mistral
    "ic_mistral": """<g transform="translate(38, 55) scale(0.9)" fill="#D6DDF7">
        <rect x="18.292" y="0" width="18.293" height="18.123"/>
        <rect x="91.473" y="0" width="18.293" height="18.123"/>
        <rect x="18.292" y="18.121" width="36.586" height="18.123"/>
        <rect x="73.181" y="18.121" width="36.586" height="18.123"/>
        <rect x="18.292" y="36.243" width="91.476" height="18.122"/>
        <rect x="18.292" y="54.37" width="18.293" height="18.123"/>
        <rect x="54.883" y="54.37" width="18.293" height="18.123"/>
        <rect x="91.473" y="54.37" width="18.293" height="18.123"/>
        <rect x="0" y="72.504" width="54.89" height="18.123"/>
        <rect x="73.181" y="72.504" width="54.89" height="18.123"/>
    </g>""",

    # 84. NotebookLM
    "ic_notebooklm": """<g transform="translate(38, 53) scale(1.1)" fill="#D6DDF7">
        <path d="M52.96.1C23.71.1,0,23.61,0,52.62v25.15h9.76v-2.51c0-11.77,9.61-21.31,21.48-21.31s21.48,9.54,21.48,21.31v2.51h9.76v-2.51c0-17.11-13.99-30.98-31.24-30.98-6.72,0-12.94,2.1-18.03,5.69,5.33-10.51,16.31-17.73,28.99-17.73,17.91,0,32.43,14.41,32.43,32.16v13.36h9.76v-13.36c0-23.11-18.89-41.85-42.19-41.85-10.48,0-20.06,3.79-27.44,10.06,7.25-13.59,21.63-22.84,38.21-22.84,23.86,0,43.2,19.18,43.2,42.84v25.15h9.76v-2.51C105.92,23.61,82.21.1,52.96.1Z"/>
    </g>""",

    # 85. Grok
    "ic_grok": """<g transform="translate(38, 42) scale(3.4)" fill="#D6DDF7">
        <path d="M13.2371 21.0407L24.3186 12.8506C24.8619 12.4491 25.6384 12.6057 25.8973 13.2294C27.2597 16.5185 26.651 20.4712 23.9403 23.1851C21.2297 25.8989 17.4581 26.4941 14.0108 25.1386L10.2449 26.8843C15.6463 30.5806 22.2053 29.6665 26.304 25.5601C29.5551 22.3051 30.562 17.8683 29.6205 13.8673L29.629 13.8758C28.2637 7.99809 29.9647 5.64871 33.449 0.844576C33.5314 0.730667 33.6139 0.616757 33.6964 0.5L29.1113 5.09055V5.07631L13.2343 21.0436"/>
        <path d="M10.9503 23.0313C7.07343 19.3235 7.74185 13.5853 11.0498 10.2763C13.4959 7.82722 17.5036 6.82767 21.0021 8.2971L24.7595 6.55998C24.0826 6.07017 23.215 5.54334 22.2195 5.17313C17.7198 3.31926 12.3326 4.24192 8.67479 7.90126C5.15635 11.4239 4.0499 16.8403 5.94992 21.4622C7.36924 24.9165 5.04257 27.3598 2.69884 29.826C1.86829 30.7002 1.0349 31.5745 0.36364 32.5L10.9474 23.0341"/>
    </g>""",

    # 86. Google Translate
    "ic_google_translate": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M22.401 4.818h-9.927L10.927 0H1.599C.72 0 .002.719.002 1.599v16.275c0 .878.72 1.597 1.597 1.597h10L13.072 24H22.4c.878 0 1.597-.707 1.597-1.572V6.39c0-.865-.72-1.572-1.597-1.572zm-15.66 8.68c-2.07 0-3.75-1.68-3.75-3.75 0-2.07 1.68-3.75 3.75-3.75 1.012 0 1.86.375 2.512.976l-.99.952a2.194 2.194 0 0 0-1.522-.584c-1.305 0-2.363 1.08-2.363 2.409S5.436 12.16 6.74 12.16c1.507 0 2.13-1.08 2.19-1.808l-2.188-.002V9.066h3.51c.05.23.09.457.09.764 0 2.147-1.434 3.669-3.602 3.669zm16.757 8.93c0 .59-.492 1.072-1.097 1.072h-8.875l3.649-4.03h.005l-.74-2.302.006-.005s.568-.488 1.277-1.24c.712.771 1.63 1.699 2.818 2.805l.771-.772c-1.272-1.154-2.204-2.07-2.89-2.805.919-1.087 1.852-2.455 2.049-3.707h2.034v.002h.002v-.94h-4.532v-1.52h-1.471v1.52H14.3l-1.672-5.21.006.022h9.767c.605 0 1.097.48 1.097 1.072v16.038zm-6.484-7.311c-.536.548-.943.873-.943.873l-.008.004-1.46-4.548h4.764c-.307 1.084-.988 2.108-1.651 2.904-1.176-1.392-1.18-1.844-1.18-1.844h-1.222s.05.678 1.7 2.61z"/>
    </g>""",

    # 87. ÜSTRA
    "ic_uestra": """<text x="96" y="108" font-family="Arial,Helvetica,sans-serif" font-weight="bold" font-size="36" fill="#D6DDF7" text-anchor="middle">ÜSTRA</text>""",

    # 88. Google Wallet
    "ic_google_wallet": """<g fill="#D6DDF7">
        <rect x="52" y="58" width="88" height="56" rx="8" fill="none" stroke="#D6DDF7" stroke-width="5"/>
        <rect x="56" y="52" width="80" height="8" rx="4"/>
        <rect x="62" y="46" width="68" height="6" rx="3"/>
        <circle cx="120" cy="86" r="8"/>
    </g>""",

    # 89. Wikipedia
    "ic_wikipedia": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M12.09 13.119c-.936 1.932-2.217 4.548-2.853 5.728-.616 1.074-1.127.931-1.532.029-1.406-3.321-4.293-9.144-5.651-12.409-.251-.601-.441-.987-.619-1.139-.181-.15-.554-.24-1.122-.271C.103 5.033 0 4.982 0 4.898v-.455l.052-.045c.924-.005 5.401 0 5.401 0l.051.045v.434c0 .119-.075.176-.225.176l-.564.031c-.485.029-.727.164-.727.436 0 .135.053.33.166.601 1.082 2.646 4.818 10.521 4.818 10.521l.136.046 2.411-4.81-.482-1.067-1.658-3.264s-.318-.654-.428-.872c-.728-1.443-.712-1.518-1.447-1.617-.207-.023-.313-.05-.313-.149v-.468l.06-.045h4.292l.113.037v.451c0 .105-.076.15-.227.15l-.308.047c-.792.061-.661.381-.136 1.422l1.582 3.252 1.758-3.504c.293-.64.233-.801.111-.947-.07-.084-.305-.22-.812-.24l-.201-.021c-.052 0-.098-.015-.145-.051-.045-.031-.067-.076-.067-.129v-.427l.061-.045c1.247-.008 4.043 0 4.043 0l.059.045v.436c0 .121-.059.178-.193.178-.646.03-.782.095-1.023.439-.12.186-.375.589-.646 1.039l-2.301 4.273-.065.135 2.792 5.712.17.048 4.396-10.438c.154-.422.129-.722-.064-.895-.197-.172-.346-.273-.857-.295l-.42-.016c-.061 0-.105-.014-.152-.045-.043-.029-.072-.075-.072-.119v-.436l.059-.045h4.961l.041.045v.437c0 .119-.074.18-.209.18-.648.03-1.127.18-1.443.421-.314.255-.557.616-.736 1.067 0 0-4.043 9.258-5.426 12.339-.525 1.007-1.053.917-1.503-.031-.571-1.171-1.773-3.786-2.646-5.71l.053-.036z"/>
    </g>""",

    # 90. ZDF
    "ic_zdf": """<text x="96" y="112" font-family="Arial,Helvetica,sans-serif" font-weight="bold" font-size="52" fill="#D6DDF7" text-anchor="middle">ZDF</text>""",

    # 91. Zotero
    "ic_zotero": """<g transform="translate(30, 30) scale(5.5)" fill="#D6DDF7">
        <path d="M21.231 2.462 7.18 20.923h14.564V24H2.256v-2.462L16.308 3.076H2.975V0h18.256v2.462z"/>
    </g>"""

}

# Write each SVG out to directory
for name, content in icons.items():
    filepath = os.path.join(svg_dir, f"{name}.svg")
    with open(filepath, "w") as f:
        f.write(make_svg(content))
    print(f"Created {name}.svg")

print("All 91 SVG icons successfully generated!")


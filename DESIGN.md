# Design

The approved design of the Pi Dark app. The clickable references are local and ignored by git: Home in
`.design-me/2026-12-26/home-stats/round-2/sketch-1.html`, Request in
`.design-me/2026-12-26/home-without-numbers/round-2/sketch-1.html`, everything else in
`.design-me/round-10/sketch-1.html`. This file holds enough to build the app without them.

## Page

Pi Dark is the companion app of the icon pack. Its readers are Android users who customise their home screen with a
third-party launcher. They open it to see how much of their phone is covered, browse the icons, apply the pack and
request missing icons.

The memorable thing is that **the app is made of the pack**. It uses only the two colours of the icons, Home
opens with one flat circle like theirs, and in dark mode the icon circles merge with the page so the glyphs float.

The app follows Material 3: its components, roles and type scale, touch targets of at least 48 dp, ripples, system
bars and predictive back.

## Layout

Content is left aligned with 16 dp side margins. Only the ring on Home, the icon grid and the details popup are
centred. The reference
width is 412 dp, checked down to 360 dp.

### Frame

- **Top app bar:** 64 dp, page title on the left, settings button on the right. Settings and its sub-pages show a back
  arrow instead and no navigation bar.
- **Navigation bar:** Home, Icons, Apply, Request, each with icon and label. A filled pill marks the current page.

### Home

The stats page. It shows how much is covered and never lists icons, that is what Icons is for.

1. **Ring:** centred, 340 dp, less on narrow or short screens, 11% thick. The covered share is a solid arc from the
   top, the rest a dashed outline. In the middle the percentage and "of your apps are covered". Tapping a part shows
   its number of apps there and mutes the other part. Tapping it again or the middle brings the percentage back.
   Small parts have a larger touch area than they look.
2. **Counts:** two rows, Covered with a solid dot, Not covered with a dashed ring. Covered opens Icons, Not covered
   opens Request. The Not covered row and the dashed arc disappear when nothing is missing.

Ring and counts share the height evenly and scroll together on short screens. The percentage only says 100% when
nothing is missing. An app is missing if any of its launcher activities has no icon, on Home and on Request.

### Icons

1. **Search:** stays at the top while the grid scrolls.
2. **Grid:** three columns, icon with its name below. Tapping one opens the details popup.

### Apply

1. **Installed launcher:** icon at 112 dp beside its name in the large condensed type.
2. **Button:** full width, "Apply to Nova Launcher".
3. **Other launchers:** list rows with icon, name and Installed or Not installed. Those not installed are dimmed.

### Request

1. **Search:** built like Icons. Search finds app names and package names.
2. **Grid:** the same as on Icons, three columns with the app's own icon and its name below. Tapping one opens the
   details popup, which shows the package name. A request that was opened shows "Opened" with a check below the name
   and can be opened again.
3. **Nothing missing:** the covered apps in the same grid, without any text above the search. Tapping one opens the
   details popup with Request change.

Remembering opened requests is new, the app does not store them yet. "Opened" means that GitHub or the
email app was opened, not that the request was submitted.

### Details popup

Icons and Request share one bottom sheet. Only the status line and the button differ. A covered app on
Request looks like the Icons column, with the app's name and the category as the status.

| Part    | Icons                                                                  | Request                                                                |
|---------|------------------------------------------------------------------------|------------------------------------------------------------------------|
| Head    | Pack icon and name                                                     | The app's own icon and name                                            |
| Status  | Category                                                               | Not covered yet, or that it was opened                                 |
| Details | Package, launcher activity, device, Android version, icon pack version | Package, launcher activity, device, Android version, icon pack version |
| Button  | Request change                                                         | Request icon, or Open request again                                    |

- With several packages or activities the first one shows, "Show 7 more" reveals the rest.
- The details scroll when they are long, the buttons always stay visible.
- A text button "Send by email instead" sits below the button, for users without a GitHub account.
- Icons without an app, mostly folders, say "None. Pick this icon by hand in your launcher."

### Settings

A plain list under the headings Appearance, Help & info, Project, Legal and App. Every entry has a leading icon, a title
and a line with its current value or purpose. FAQs and Licenses use the same list style.
There is no About page: the app version is the last entry, under App. Tapping it opens the changelog.

Theme, Icon shape and Language open a dialog with radio buttons and a 40 dp preview at the end of each row:

- **Theme:** a miniature card in that theme. Follow system is split, light on the left, dark on the right.
- **Icon shape:** the pack's settings icon in that shape, below the existing explanation.
- **Language:** the flag. Follow system is split, British on the left, German on the right.

The icon shape applies to the pack icons on Icons and Request and to the details popup. In dark mode the grid tiles have the colour of
the page, so there the shape only shows in the popup.

### Narrow and wide screens

- **Below 385 dp:** launcher names shrink from 57 to 48 sp.
- **Above 600 dp:** not sketched. Use a navigation rail instead of the bar and let the grids add columns.

## Typography

Two families, both under the SIL Open Font License. They replace Space Grotesk.

- **Sofia Sans Extra Condensed, 800:** the percentage on Home and the launcher name on Apply.
  Nothing else.
- **M PLUS Rounded 1c, 500, 700, 900:** everything else.

| Use                         | Family       | Size / line height | Weight |
|-----------------------------|--------------|--------------------|--------|
| Percentage on Home          | Sofia Sans   | up to 127 / 99     | 800    |
| Launcher name               | Sofia Sans   | 57 / 52            | 800    |
| Page, popup, dialog title   | M PLUS       | 28 / 36            | 900    |
| List title                  | M PLUS       | 16 / 24            | 700    |
| Body                        | M PLUS       | 16 / 24            | 500    |
| Supporting text, icon names | M PLUS       | 14 / 20            | 500    |
| Navigation and detail labels | M PLUS      | 12 / 16            | 700 / 500 |

Size and weight carry the emphasis, never colour. Both need a fixed size or a limit on font scaling, otherwise
large system fonts push them off the screen.

## Colour

There is no accent colour. Dark and light swap the pack's two colours.

| Token             | Dark      | Light     | Use                                               |
|-------------------|-----------|-----------|---------------------------------------------------|
| surface           | `#313133` | `#E4E9FB` | Page                                              |
| onSurface         | `#D6DDF7` | `#313133` | Text                       |
| onSurfaceVariant  | `#C3C9DE` | `#4C5063` | Supporting text, icons                            |
| primary           | `#D6DDF7` | `#313133` | Buttons, current page, radio buttons               |
| onPrimary         | `#313133` | `#FFFFFF` | Content on primary                                |
| surfaceLow        | `#3D3D40` | `#F1F3FD` | Bottom sheet                                      |
| surfaceHigh       | `#47474B` | `#F8F9FF` | Search field, dialog                              |
| navigation        | `#3D3D40` | `#D6DDF7` | Navigation bar                                    |
| tonal button      | `#47474B` | `#CDD6F5` | Secondary button                                  |
| outline           | `#8F94A6` | `#767A8C` | Preview borders                                   |

- **Carries meaning:** primary marks what is selected or can be pressed. On Home solid means
  covered and dashed means not covered.
- **Fixed in both themes:** the icons themselves, `#D6DDF7` on `#313133`, and the flags.
- **Other colours:** only the original icons of apps that are not covered yet.

## Voice and Motion

Calm, plain and short. Sentences say what a tap does, in sentence case and without exclamation marks. A button keeps
its name through the whole flow. All text exists in English and German.

- **Home:** the ring fills in once.
- **Popups:** the sheet slides up, and closing it returns to the icon it came from.
- **Everything else:** standard Material ripples and transitions.
- **Reduced motion:** no ring animation and no slide.

## Rejected Directions

- **The previous app:** near-black, stacked rounded cards, Space Grotesk. Not unique enough.
- **Home as circles or as a home screen:** showing all apps was preferred.
- **Counters above the grids and a 100% page on Request:** built and removed. Numbers belong on Home only.
- **Home as a wall of all apps:** built and removed, it did the same as Icons.
- **Home as one large sentence or as rows of icons:** a stats page was preferred.
- **Home as a ring of categories, as three pies or with bars per category:** the plain ring was preferred.
- **Red and coral accents:** disliked for selections.
- **Cobalt, Sky, Mint, Pistachio, Butter and Lilac accents:** compared side by side, no accent was preferred.
- **Icons as a dense grid with tabs or an A to Z list:** the large floating glyphs were preferred.
- **A heading on Request when nothing is missing:** built and removed, the grid is enough.
- **Category chips on Icons:** built and removed, the search is enough.
- **Apply as a large circle with a grid of launchers:** the launcher name with a list was preferred.
- **Request with radio lists, rings to fill, a carousel, one large app or unfolding drafts:** none felt right.
- **Request as a list, with buttons, groups, large names or plain rows:** the grid of Icons was preferred, together
  with the search and the shared popup.
- **Opening GitHub directly from the page:** replaced by the details popup.

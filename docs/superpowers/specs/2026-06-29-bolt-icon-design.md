# Design Specification: Bolt App Icon Integration

This specification details the integration of the "Bolt: Fahrten anfordern" (ee.mtakso.client) app icon into the Nobody Dark icon pack.

## 1. Icon Design
The icon will match the established design system of the icon pack:
* **Background**: A dark circular canvas with color `#313133`, radius `84` at center `(96, 96)`.
* **Glyph**: A monochrome filled lightning bolt representing the Bolt app icon, using color `#D6DDF7`.
* **Path Data (centered on 192x192 viewport)**:
  `M 76 35 L 80 32 L 112 32 L 116 37 L 102 80 L 132 80 L 135 86 L 79 158 L 72 155 L 87 108 L 60 108 L 56 103 Z`

## 2. Component Mapping
The icon `ic_bolt` will be mapped to the following launcher components for package `ee.mtakso.client`:
* `ee.mtakso.client/ee.mtakso.client.activity.SplashHomeActivity`
* `ee.mtakso.client/ee.mtakso.client.activity.SplashActivity`
* `ee.mtakso.client/ee.mtakso.client.activity.MainActivity`

It will be categorized under the **Tools** section, alongside similar ride-hailing services like Uber and Dott.

## 3. Automation and Code Changes
The implementation will perform the following steps:
1. **SVG Generation**: Add the `ic_bolt` glyph coordinates to the `icons` dictionary in [generate_svgs.py](file:///home/dennis/Projekte/android/nobody-dark/scripts/generate_svgs.py).
2. **XML Generation**: Add the `ic_bolt` mappings under the `Tools` category in [generate_xmls.py](file:///home/dennis/Projekte/android/nobody-dark/scripts/generate_xmls.py).
3. **Execution**:
   * Run `scripts/generate_svgs.py` to create `icons/svg/ic_bolt.svg`.
   * Run `scripts/convert_icons.py` to generate the 192x192 PNG drawable `app/src/main/res/drawable-nodpi/ic_bolt.png`.
   * Run `scripts/generate_xmls.py` to build the app resources (`appfilter.xml`, `drawable.xml`, `theme_resources.xml`).

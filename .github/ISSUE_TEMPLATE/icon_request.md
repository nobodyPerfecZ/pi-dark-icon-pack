---
name: Icon request
about: 🎨 Request an icon for one app — one issue per app.
title: "[ICON] Add app icon '<App name>'"
labels: enhancement
assignees: ""
---

<!--
  One app per issue. For a second app, file a second issue.

  The pack's Request screen fills this in for you: open the icon pack, go to Request,
  pick the app and tap "Request icon". Filing by hand? Replace every <placeholder> below.
-->

## App

| | |
| --- | --- |
| **Name** | <App name, as shown on the home screen> |
| **Package** | `<com.example.app>` |
| **Play Store** | https://play.google.com/store/apps/details?id=<com.example.app> |

> Icons are traced from the 512 tile on the Play Store listing. Not on Play? Link wherever
> the app comes from (F-Droid, GitHub releases, the vendor's site).

## Launcher activities

> One `<item>` line per launcher activity of the app, in the form the generator's
> `categories` table expects. Get them with
> `adb shell cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER`.
> List every one: an app often exposes several, and a missing one means the icon silently does
> not apply there.

```xml
<!-- Signal -->
<item component="ComponentInfo{org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivity}" drawable="ic_signal" />
```

## Device and pack version

> Filled in automatically by the app. Leave blank if you are filing by hand.

## Notes

> Anything else, e.g. the app recently changed its icon, or it has a separate dark variant.

## Checklist

- [ ] I have searched the existing issues and this app has not been requested yet.
- [ ] I am using the latest version of the icon pack.
- [ ] I have listed every launcher activity, not just the package name.

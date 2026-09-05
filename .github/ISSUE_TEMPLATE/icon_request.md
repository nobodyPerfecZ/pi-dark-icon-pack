---
name: Icon request
about: 🎨 Request one or more app icons to be added to the pack.
title: "[ICON] <Brief summary of the request>"
labels: enhancement
assignees: ""
---

## Description

> Which app(s) are missing an icon? One or two sentences.

## Apps

> One `<item>` line per app, in the form the generator's `categories` table expects.
> The pack's **Request** screen writes these for you: open the app, pick the unthemed apps
> and tap *Request icons* — it opens this issue prefilled.
>
> By hand, get the component from
> `adb shell cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER`.
> The component is the part that matters: one app usually exposes several launcher activities,
> and a missing one means the icon silently does not apply.

```xml
<!-- Signal -->
<item component="ComponentInfo{org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivity}" drawable="ic_signal" />
```

## Device and pack version

> Filled in automatically by the app. Leave blank if you are filing by hand.

## Notes

> Any additional context, e.g. a link to the app's Play Store listing — icons are traced from
> the 512 tile there.

## Checklist

> Please ensure the following before submitting your icon request:

- [ ] I have searched the existing issues to make sure these icons haven't already been requested.
- [ ] I am using the latest version of the icon pack.
- [ ] I have given a component name per app, not just a package name.

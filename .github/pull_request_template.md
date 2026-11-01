## Description

> Briefly describe what this pull request changes in one or two sentences.

## Related Issues

> Link any related issues here, e.g. `Closes #123`.

## Changes

> What was changed? List the notable changes, e.g. added icons, changed screens or updated dependencies.

## Verification

> How did you verify these changes? Mention added or updated tests, manual checks on a device and relevant commands.

## Notes

> Any additional context, e.g. screenshots, breaking changes, release notes or follow-up work.

## Checklist

> Please ensure the following before requesting a review:

- [ ] The title follows the convention `<type>: <summary>` in the past tense, e.g. `feat: added the Foo icon`.
- [ ] I have linked every issue this pull request resolves.
- [ ] `./gradlew spotlessCheck lint :app:testDebugUnitTest` passes locally.
- [ ] `uv run tox` passes locally, if `scripts/` changed.
- [ ] I have added or updated tests covering these changes.
- [ ] I have added every new user-facing string to `values/` and `values-de/`.
- [ ] I have updated the documentation where needed, e.g. `README.md`, `AGENTS.md`.
- [ ] I have provided enough context for the team to review this pull request.

### Icons

> Only for pull requests that add or change icons. Delete this section otherwise.

- [ ] I have edited `icons/src/` and re-run the generators, only for the changed icons.
- [ ] I have traced the glyph from the app's current Play Store artwork.
- [ ] I have verified the component on a device or looked it up, not guessed it.
- [ ] The icon still reads at 48 px.

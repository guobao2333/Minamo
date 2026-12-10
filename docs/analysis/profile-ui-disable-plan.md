[English](profile-ui-disable-plan.md) | [简体中文](profile-ui-disable-plan_ZH.md)

# Plan: disable profile-management UI (2026-12-10)

## Scope

Minamo is a downstream fork of LSPrivilege. This branch currently targets Linux 4.14 only. The profile editor/import UI is disabled until a validated 4.14 profile workflow exists. Upstream 5.x/6.x assets are retained unchanged, but they must not be represented as supported in this fork.

The UI change is intentionally reversible: profile screens, repositories, ViewModel actions, adapters and profile assets remain in the source tree. The app continues to load and validate the execution profile independently of navigation.

## Entry points and invariants

The two live entry points into profile management were:
- the Parameters row on Advanced;
- the main activation/status card.

The Parameters row is disabled and shows an explanation. Tapping the non-Shizuku status-card path shows a toast instead of navigating. The original Shizuku authorization branch is preserved. Navigation-path construction exits before adding any profile screen, even if stale visibility flags are true. About remains navigable.

The run button reports the actual blocker:
- kernel outside the supported 4.14 range: unsupported-kernel message;
- missing or invalid profile while editing is disabled: profile-management-unavailable message;
- Shizuku not ready: existing Shizuku message.

`kernelSupported`, `executionHasProfile`, and profile validation errors retain distinct meanings.

## Kernel policy

`KernelSupportPolicy` accepts only release strings in the 4.14 series and only when an exact matching profile exists. A matching 5.x or 6.x profile is still unsupported. This is an app-side fork policy; it does not modify upstream profile definitions or claim that those profiles are invalid upstream.

The 4.14 kernel verification implementation and the attack path are outside this change.

## Change set

- One shared `ProfileEditingSupported = false` switch gates profile navigation and entry points.
- Advanced Parameters is disabled and displays a localized explanation.
- The status card uses the existing toast effect; its Shizuku branch is unchanged.
- Blocked-run feedback distinguishes unsupported kernels from missing/invalid profiles.
- Navigation and kernel-policy unit tests cover the disabled profile subtree, About route, 4.14 acceptance and 5.x/6.x rejection.
- The app package, namespace, application ID, generated BuildInfo package, AIDL packages, R8 keep rules, tests, profile-core exporter and CI test names move to `io.github.guobao2333.minamo`.
- App display name, Gradle root name, release artifact names and repository-facing links are rebranded to Minamo.

## Preserved

- `app/src/main/assets/kernel_profiles/` is not changed; 5.x/6.x profiles remain packaged.
- Profile screens, ViewModel handlers, adapters and export/import implementation remain in the codebase.
- Native exploit sources, PRIV1 encoding, kernel verification routines and native executable names are unchanged.
- The old upstream profile documentation URLs inside the disabled/profile-related UI are intentionally left as upstream references; this batch does not redesign those cards.

## Verification

- Five Android locale resource files parse and have the same 264-key set.
- Scoped whitespace checks and the standalone Kotlin kernel-policy harness pass.
- The UI changes were manually tested by the user on a device before the package-rename batch.
- Full Gradle tests/build could not be repeated in this environment: the wrapper could not resolve `services.gradle.org` to download Gradle 9.7.1, and no Android SDK was configured.
- Native host tests are unrelated and stop at the existing ARM `yield` instruction when compiled on x86_64.

The package rename creates a new Android application ID. Existing LSPrivilege installations/data are not automatically migrated; Minamo installs as a separate package unless a deliberate migration strategy is added later.

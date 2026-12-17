# Groww v18.29.0 (versionCode 126001359) Root/Integrity Bypass Mapping

Reverse-engineered from the user-supplied `com.nextbillion.groww.apk` using `apktool` (resources/smali)
and `jadx` (readable Java). Obfuscated (R8 `defpackage`) class/method names are re-shuffled on every
release build, so this mapping must be redone whenever the target APK is updated — see the "Methodology"
section below.

## Old (18.6.1) -> New (18.29.0) mapping

| Purpose | Old obfuscated | New obfuscated | Notes |
|---|---|---|---|
| RootBeer (master `isRooted()`) | `ol2.b` method `q()` | `rz30` method `g()` | ORs together all checks below |
| checkForBinary(String) | `ol2.b` method `b(String)` | `rz30` method `a(String)` | "su" / "magisk" binaries |
| checkForDangerousProps | `ol2.b` method `c()` | `rz30` method `b()` | ro.debuggable / ro.secure |
| checkForRWPaths | `ol2.b` method `f()` | `rz30` method `c()` | rw-mounted /system etc. |
| checkForRootNative | `ol2.b` method `g()` | `rz30` method `d()` | native libToolChecker.so |
| checkSuExists | `ol2.b` method `h()` | `rz30` method `e()` | `which su` |
| checkForRootManagementApps(list) | `ol2.b` method `n(String[])` | `rz30` method `f(ArrayList)` | reused directly for the root-cloaking app list (Xposed Installer, etc.) inside the UPI integrity flow - see `PlayIntegrityWrapperUseCase` below |
| detectTestKeys / checkForRootCloakingApps | separate methods | inlined directly into `rz30.g()` (test-keys) and into `PlayIntegrityWrapperUseCase.b()` (cloaking, via `rz30.f()` + `Const.c` list) | no longer standalone methods |
| RootedDeviceUtil: detect + persist flag | `lb1.o` method `b()` (`m158884b`) | `f040` method `a()` | runs RootBeer, writes `ROOTED_DEVICE_ENABLED` |
| RootedDeviceUtil: final block gate | `lb1.o` methods `a()`+`c()` (`m158883a`/`m158885c`) | `f040` method `b()` | now a single method: stored flag && remote `BlockRootedDevice` config |
| CoreEncryptedPrefs: get persisted flag | `hw.e` method `m()` (`m135740m`) | `oh8` method `g()` | setter is now inlined directly in `f040.a()` instead of a dedicated setter method |
| Const (root app / cloaking package lists) | n/a (inline arrays) | `zke0` fields `a`,`b`,`c` | `c` = root-cloaking apps incl. `de.robv.android.xposed.installer` |
| HyperSnap RootChecker | `co.hyperverge.hypersnapsdk.utils.RootChecker` | **unchanged** | same class/method names across versions |
| DeviceIntegrityConfig (remote config data) | `com.nextbillion.groww.upi.autopay.model.DeviceIntegrityConfig` | `uva` (plain data class, no logic to hook) | fields: integrityEnabled, isRootEnabled, isUsbDebuggingEnabled, isRootCloakingEnabled, isDeviceValid |
| DeviceIntegrityUtils (ad2.c) / PlayIntegrityWrapperUseCase (yc2.f) | `ad2.c` + `yc2.f` | merged into `l400` (+ `wva` holding lazy `rz30`/`uva`) | `l400.a()` interprets `PlayIntegrityResponse`; `l400.b()` is the combined UPI gate (root/cloaking/usb-debugging) |
| **NEW** Play Integrity verdict interpretation | n/a | `com.nextbillion.groww.core.security.integrity.models.PlayIntegrityResponse` method `isUserTrusted()` | **Not obfuscated** (`@Keep` model). Forcing `true` short-circuits all of `l400.a()`'s "untrusted" handling (app recognition / licensing / Play Protect / device recognition verdicts - which themselves fold in Google's bootloader-lock, verified-boot, and security-patch-level attestation signals). This is the cleanest, most future-proof hook added in this update. |

## Why "bootloader / security patch / OS update date" don't need separate hooks

Searched the whole decompiled app for local gates on `Build.VERSION.SECURITY_PATCH`, `Build.BOOTLOADER`,
`ro.boot.verifiedbootstate`, etc. The only usages found are:
- `co.hyperverge.hypersnapsdk...DeviceExtensionsKt` and NPCI's UPI PIN library: just collect these as
  telemetry fields sent to their own backends, not local pass/fail gates in Groww's own code.
- Google's reCAPTCHA SDK: same, device-fingerprint telemetry only.

Groww itself never locally re-checks bootloader-unlock state or patch/OS dates - those signals are
folded into Google's server-computed Play Integrity verdict (`DeviceRecognitionVerdict`:
`MEETS_BASIC_INTEGRITY` / `MEETS_DEVICE_INTEGRITY` / `MEETS_STRONG_INTEGRITY`), which the app reads
via `PlayIntegrityResponse`. Hooking `isUserTrusted()` therefore also covers those signals.

## Methodology (for re-doing this on a future update)

1. `apktool d <apk> -o apktool_out` - resources + smali, quick `grep` for known string literals
   (`ROOTED_DEVICE_ENABLED`, `libToolChecker`, `adb_enabled`, root cloaking package names, etc.)
   to find candidate obfuscated classes fast.
2. `jadx -d jadx_out --no-res <apk>` - readable Java for the candidate classes found above.
3. Cross-reference `RootBeerNative`/`HyperSnap RootChecker` usages (these keep stable, non-obfuscated
   names release to release) to find the current obfuscated RootBeer wrapper class.
4. Follow constructor/field references (`new rz30(...)`, `new f040(...)`, etc.) to find the
   RootedDeviceUtil/CoreEncryptedPrefs/DeviceIntegrityUtils equivalents.
5. Update `app/src/main/java/.../Hooks.kt`'s `hooksMapFalse`/`hooksMapTrue` with the new obfuscated
   names. `RootBypass.kt` uses `XposedBridge.hookAllMethods` (matches every overload of a method name),
   so exact parameter types don't need to be tracked.

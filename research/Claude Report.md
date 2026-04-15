Let me explore the codebase thoroughly to find root detection libraries and methods.

Good start. Let me dive deeper into root detection specific code.

Excellent! Found the key files. Let me read them all.

Now let me read the `DeviceIntegrityUtils.java` and the `Const` class in the `ol2` package:

Now let me look at the Play Integrity provider and the `InvalidDeviceState` enum:

Let me now look for the Play Integrity implementation and also check if there's a `PlayIntegrityProvider` implementation:

Now let me check for the AppIntegrity module and any other root-related detection methods:

Now let me check for the Xposed detection within the RootBeer Const class and also the `GobblerRootedDeviceDetected` event:

Now I have a full picture. Let me check one more detail — the AppsFlyer Xposed detection:

I now have all the information needed. Here is the complete breakdown:

---

## Root Detection Libraries Used

### 1. 🍺 RootBeer (`com.scottyab:rootbeer`)
- **Obfuscated package/class:** `ol2.RootBeer` (decompiler notes: *renamed from `ol2.b`*, source file `RootBeer.java`)
- **Native component:** `com.scottyab.rootbeer.RootBeerNative` *(kept original package, not obfuscated)*
- **Native library loaded:** `libToolChecker.so` via `System.loadLibrary("toolChecker")`
- **Wrapper/utility class:** `lb1.RootedDeviceUtil` (*renamed from `lb1.o`*, source file `RootedDeviceUtil.kt`)

### 2. 🔒 Google Play Integrity API
- **Wrapper use-case class:** `yc2.PlayIntegrityWrapperUseCase` (*renamed from `yc2.f`*)
- **Provider interface:** `p453jw.PlayIntegrityProvider` (*renamed from `jw.a`*)
- **Repository:** `mw.PlayIntegrityRepository2`
- **Config key:** `"play_integrity_config"` (via Hoist remote config)

### 3. 📊 AppsFlyer SDK (built-in Xposed + Frida detection)
- **Class:** `com.appsflyer.internal.AFf1kSDK` *(not obfuscated)*
- Scans all thread stack traces for `de.robv.android.xposed` strings and checks `/proc/<pid>/maps` for Frida

---

## All Root-Check Methods (hookable via Xposed)

### `ol2.RootBeer` (obfuscated RootBeer class)

| Obfuscated Method | Original Meaning | What it does |
|---|---|---|
| `m176135q()` | **`isRooted()`** — master check | Calls **all** checks below (OR chain) |
| `m176132m()` | `checkForRootManagementApps()` | Checks for known root apps (SuperSU, Magisk, KingRoot, etc.) |
| `m176128i()` | `checkForDangerousApps()` | Checks for hacking tools (LuckyPatcher, etc.) |
| `m176121b(String)` | `checkForBinary(String)` | Checks if a binary (e.g. `"su"`, `"magisk"`) exists in PATH locations |
| `m176122c()` | `checkForDangerousProps()` | Checks `ro.debuggable=1` and `ro.secure=0` via `getprop` |
| `m176125f()` | `checkForRWPaths()` | Checks if `/system`, `/sbin`, etc. are mounted `rw` |
| `m176134o()` | `detectTestKeys()` | Checks `Build.TAGS` contains `"test-keys"` |
| `m176127h()` | `checkSuExists()` | Runs `which su` and checks for output |
| `m176126g()` | `checkForRootNative()` | Uses native `RootBeerNative.checkForRoot(paths)` to find `su` binary |
| `m176123d()` | `checkForMagisk()` | Calls `m176121b("magisk")` |
| `m176130k()` | `isRooted_withCloaking()` | Checks root cloaking apps OR native lib loaded but non-callable |
| `m176131l(String[])` | `checkForRootCloakingApps()` | Checks for RootCloak, **Xposed Installer**, Substrate, HideMyRoot, etc. |
| `m176133n(String[])` | `checkForRootManagementApps(extra)` | Parameterized version of root app check |
| `m176124e()` | `checkForNativeBridge()` | Checks if `RootBeerNative.setLogDebugMessages()` is callable |
| `m176120a()` | `checkForNativeLibraryLoaded()` | Returns whether `libToolChecker.so` loaded successfully |

### `ad2.DeviceIntegrityUtils` (UPI/Payment integrity, obfuscated from `ad2.c`)

| Obfuscated Method | What it does |
|---|---|
| `m1714i()` | Root check — calls `RootBeer.m176135q()`; gated by `isRootEnabled` remote config |
| `m1713h()` | Root cloaking check — calls `RootBeer.m176130k()`; gated by `isRootCloakingEnabled` config |
| `m1715j()` | Checks `Settings.Secure` for `adb_enabled == 1` (USB debugging) |
| `m1717c()` | Returns `InvalidDeviceState` (None / **RootState** / **RootCloakingState** / UsbDebuggingState) |
| `m1719f()` | Returns full `DefaultDeviceIntegrityArgs7` — blocks UPI transactions for rooted devices |

### `lb1.RootedDeviceUtil` (Login/onboarding check, obfuscated from `lb1.o`)

| Obfuscated Method | What it does |
|---|---|
| `m158884b()` | Calls `RootBeer.m176135q()`; if true → writes `ROOTED_DEVICE_ENABLED=true` to encrypted prefs + fires analytics |
| `m158883a()` | Checks `BlockRootedDevice` remote feature flag — returns false if blocking is disabled |
| `m158885c()` | `return storedRootedFlag && blockFeatureEnabled` — the final gate used to block UI |

### `p392hw.CoreEncryptedPrefs` (Persisted state)

| Obfuscated Method | What it does |
|---|---|
| `m135740m()` | Returns stored `ROOTED_DEVICE_ENABLED` boolean (persisted root flag) |
| `m135744r(boolean isRooted)` | Writes the root flag to encrypted shared preferences |

### `com.appsflyer.internal.AFf1kSDK` (Xposed + Frida)

| Method | What it does |
|---|---|
| `AFAdRevenueData()` (private, obfuscated name) | Walks **all thread stack traces** looking for `de.robv.android.xposed`; also checks `/proc/<pid>/maps` for **Frida** shared library mappings |

---

## Key Xposed Hooking Targets to Bypass Root Detection

To bypass detection, an attacker would prioritize hooking:

1. **`ol2.RootBeer#m176135q()`** — make it return `false` to defeat all RootBeer checks at once.
2. **`lb1.RootedDeviceUtil#m158884b()`** — prevent root flag from being stored.
3. **`lb1.RootedDeviceUtil#m158885c()`** — make it return `false` to unblock UI.
4. **`p392hw.CoreEncryptedPrefs#m135740m()`** — make it always return `false` to clear the persisted flag.
5. **`ad2.DeviceIntegrityUtils#m1714i()` and `m1713h()`** — return `false` to pass UPI/payment integrity checks.
6. **`yc2.PlayIntegrityWrapperUseCase#m241930h()`** — return a passing `DefaultDeviceIntegrityArgs7` to bypass Play Integrity.

> ⚠️ Note: The Xposed Installer package (`de.robv.android.xposed.installer`) is itself in the **root cloaking apps list** checked by `m176131l()` / `Const.f167466c`. This means simply having Xposed installed will trigger `m176130k()` (root cloaking detection), which flags the device even if root itself is hidden. The AppsFlyer SDK independently walks stack traces for `de.robv.android.xposed` frames at runtime.
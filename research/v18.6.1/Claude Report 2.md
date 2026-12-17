Let me trace the full flow from root detection to the blocked screen.

Now let me find the `RootedDeviceOCConfigData` and the `OrdersWhyFramework` fragment, and where the ViewModel creates `StocksOrderWhyFrameWorkType.RootedDevice`:

Now let me look at `RootedDeviceOCConfigData` to complete the picture:

Now I have the complete picture. Here is the full breakdown:

---

## What is `StocksOrderWhyFrameWorkType`?

`StocksOrderWhyFrameWorkType` (`a71.StocksOrderWhyFrameWorkType`, obfuscated from `a71.e0`) is a **sealed class** that acts as a typed reason container for **why a stock order is blocked**. It carries the data for the "Why?" explainer bottom sheet. It has exactly two subtypes:

| Inner Class | Obfuscated | Purpose |
|---|---|---|
| `NonOnBoardedUser` | `a71.e0$a` | User isn't activated yet — carries `expectedActivationTime` |
| `RootedDevice` | `a71.e0$b` | Device is rooted — carries `title`, `description`, `learnMoreUrl` |

`RootedDevice` is the data bag that feeds the "Buy/sell blocked on this device" explainer screen.

---

## Full Process Flow to "Buy/sell blocked on this device"

```
┌─────────────────────────────────────────────────────────────────────┐
│  PHASE 1: Root Detection Scan (happens at Login)                    │
│                                                                     │
│  lb1.RootedDeviceUtil.m158884b()                                    │
│    │                                                                │
│    ├── new RootBeer(context)                                        │
│    ├── RootBeer.m176135q()  ← master check (9 sub-checks OR'd)     │
│    │      ├── checkRootManagementApps()   (SuperSU, Magisk etc.)   │
│    │      ├── checkDangerousApps()        (LuckyPatcher etc.)      │
│    │      ├── checkForBinary("su")        (su binary in PATH)      │
│    │      ├── checkDangerousProps()       (ro.debuggable etc.)     │
│    │      ├── checkRWPaths()              (rw-mounted /system etc.)│
│    │      ├── detectTestKeys()            (Build.TAGS)             │
│    │      ├── checkSuExists()             (which su)               │
│    │      ├── checkForRootNative()        (libToolChecker.so)      │
│    │      └── checkForMagisk()            (magisk binary)          │
│    │                                                                │
│    └── if rooted == true:                                          │
│           CoreEncryptedPrefs.m135744r(true)                        │
│           → Stores ROOTED_DEVICE_ENABLED = true (encrypted prefs)  │
│           → Fires GobblerRootedDeviceDetected analytics event       │
└─────────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────────┐
│  PHASE 2: Remote Config (Hoist feature flag system)                 │
│                                                                     │
│  StocksHoistFeature.RootedDeviceOC  →  key: "rooted_device_oc"     │
│  Fetches RootedDeviceOCConfigData from server:                      │
│    {                                                                │
│       isEnabled:    boolean   ← master kill switch                  │
│       title:        String?   ← override title (or null)           │
│       description:  String?   ← override description (or null)     │
│       learnMoreUrl: String    ← optional deep-link URL             │
│    }                                                                │
│  (Default: isEnabled=false, all strings null)                       │
└─────────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────────┐
│  PHASE 3: Order Cart Validation                                     │
│                                                                     │
│  User opens Order Cart → StocksOrderVM5.m127225r4()                │
│                                                                     │
│  if (coreEncryptedPrefs.m135740m()    ← stored flag == true?       │
│      && rootedDeviceConfig.getIsEnabled())  ← remote toggle on?    │
│  {                                                                  │
│    title = rootedDeviceConfig.getTitle()                           │
│          ?? getString("Buy/sell blocked on this device")           │
│                                                                     │
│    return StocksOrderMessage(                                       │
│        title,                                                       │
│        type = "error",          ← triggers red error banner        │
│        isBlocking = true,       ← BLOCKS the Buy/Sell button       │
│        tag = "ROOTED_DEVICE"    ← identifies it in the UI          │
│    )                                                                │
│  }                                                                  │
└─────────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────────┐
│  PHASE 4: UI State Mapping                                          │
│                                                                     │
│  "ROOTED_DEVICE" tag → StocksOrderCartMessage4.ROOTED_DEVICE       │
│                      → StocksOrderMessageState.a.RootedDeviceConfigEnable
│                                                                     │
│  StocksOrderValidationMapper.m127755a() renders:                   │
│    ► Error banner text:  "Buy/sell blocked on this device"         │
│    ► Buy/Sell button:    DISABLED                                   │
│    ► "Why?" info icon:   SHOWN                                      │
└─────────────────────────────────────────────────────────────────────┘
                              │
                       user taps "Why?"
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────────┐
│  PHASE 5: "Why?" Explainer Bottom Sheet                             │
│                                                                     │
│  StocksOrderWhyFrameWorkArgsBuilder.m163214a()                     │
│    │                                                                │
│    ├── Creates StocksOrderWhyFrameWorkType.RootedDevice(           │
│    │       title        = config.title ?? "Buy/sell blocked..."    │
│    │       description  = config.desc  ?? "The device you are     │
│    │                       using is rooted and unsecure..."        │
│    │       learnMoreUrl = config.learnMoreUrl                      │
│    │   )                                                            │
│    │                                                                │
│    └── Builds OrdersWhyFrameworkArgs → passed to                   │
│        OrdersWhyFrameworkBottomSheet (FragmentOrdersWhyFrameworkBS) │
│        which inflates: fragment_orders_why_framework_b_s layout     │
│                                                                     │
│  Displayed text:                                                    │
│    Title:  "Buy/sell blocked on this device"                       │
│    Body:   "The device you are using is rooted and unsecure.       │
│             For your account's safety, buy/sell is blocked on      │
│             this device. To continue placing orders, use the       │
│             Groww website or switch to a non-rooted device."       │
└─────────────────────────────────────────────────────────────────────┘
```

---

## Key Notes

- **Two conditions must BOTH be true** to block orders: `ROOTED_DEVICE_ENABLED` stored flag in encrypted prefs **AND** `isEnabled=true` in the `rooted_device_oc` remote config. This means Groww can remotely turn the block on/off without an app update.
- **The flag is persistent.** It is written once when root is detected at login and stays stored. Even if the user later hides root, `CoreEncryptedPrefs.m135740m()` will still return `true`.
- **This same flow applies across all order types** — Stocks (`StocksOrderVM5`), FnO (`FnoOrderVM`, `m51`), Commodities (`FnoCommoditiesOrderCardViewModel`, `m30`), MTF, and the Option Chain screens all read from the same encrypted prefs flag and `rooted_device_oc` hoist config.
- **The `title`, `description`, and `learnMoreUrl` are all server-controllable** via the `rooted_device_oc` Hoist config — Groww can change the displayed message remotely.

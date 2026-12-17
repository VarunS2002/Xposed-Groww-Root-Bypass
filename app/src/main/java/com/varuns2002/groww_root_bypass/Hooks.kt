package com.varuns2002.groww_root_bypass

/**
 * Mappings reverse engineered for Groww versionName 18.29.0 / versionCode 126001359.
 * Obfuscated (R8/defpackage) class names change on every release build, so these need to be
 * re-identified whenever the target APK is updated. See research/Claude Report*.md for the
 * previous (18.6.1) mapping and the methodology used to find the new one.
 */
object HookConfig {
    const val DEBUG = true

    // Map of [actual classname, obfuscated classname] -> array of obfuscated methods to be hooked
    // to always return false (i.e. "not rooted" / "not cloaked" / "not detected").
    val hooksMapFalse = mapOf(
        arrayOf(
            "HyperSnap RootChecker",
            "co.hyperverge.hypersnapsdk.utils.RootChecker"
        ) to arrayOf(
            // Essential: master check
            "isDeviceRooted\$hypersnapsdk_release",
            // Extra: individual sub-checks (kept for defense in depth)
            "checkTestKeys",
            "checkRootFiles",
            "checkSUExist",
            "checkRootPackages"
        ),
        arrayOf(
            "RootBeer",
            "rz30"
        ) to arrayOf(
            // Essential: master isRooted() - ORs together every check below
            "g",
            // Extra: individual sub-checks, also reused directly by the UPI device-integrity
            // flow (l400) for the root-cloaking app list (e.g. Xposed Installer), so these
            // must be neutralised too, not just the master check.
            "a", // checkForBinary(String) - e.g. "su" / "magisk" binaries on disk
            "b", // checkForDangerousProps() - ro.debuggable=1 / ro.secure=0
            "c", // checkForRWPaths() - rw-mounted /system, /sbin, etc.
            "d", // checkForRootNative() - native libToolChecker.so / RootBeerNative
            "e", // checkSuExists() - `which su`
            "f", // checkForRootManagementApps(List) - Magisk/SuperSU/root-cloaking app lists
        ),
        arrayOf(
            "RootedDeviceUtil",
            "f040"
        ) to arrayOf(
            "a", // runs RootBeer, persists the ROOTED_DEVICE_ENABLED flag if rooted
            "b", // combined gate: stored flag && remote BlockRootedDevice config -> blocks login/orders
        ),
        arrayOf(
            "CoreEncryptedPrefs",
            "oh8",
        ) to arrayOf(
            "g", // getter for the persisted ROOTED_DEVICE_ENABLED flag
        ),
    )

    // Map of [actual classname, obfuscated classname] -> array of methods to be hooked to always
    // return true (e.g. "verdict is trusted").
    val hooksMapTrue = mapOf(
        arrayOf(
            "PlayIntegrityResponse",
            "com.nextbillion.groww.core.security.integrity.models.PlayIntegrityResponse"
        ) to arrayOf(
            // Single gate for the whole Play Integrity verdict (app recognition, licensing,
            // Play Protect, and device recognition - which itself covers bootloader lock
            // state, verified boot, and security patch level as evaluated by Google's
            // attestation). Forcing this true skips all of l400's "untrusted" handling.
            "isUserTrusted",
        ),
    )
}

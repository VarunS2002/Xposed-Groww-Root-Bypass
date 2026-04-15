package com.varuns2002.groww_root_bypass

object HookConfig {
    const val DEBUG = true

    // Map of [actual classname, obfuscated classname] -> array of obfuscated methods to be hooked to return false
    val hooksMap = mapOf(
        arrayOf(
            "HyperSnap",
            "co.hyperverge.hypersnapsdk.utils.RootChecker"
        ) to arrayOf(
            // Essential
            "isDeviceRooted\$hypersnapsdk_release",
            // Extra
            "checkTestKeys",
            "checkRootFiles",
            "checkSUExist",
            "checkRootPackages"
        ),
        arrayOf(
            "RootBeer",
            "ol2.b"
        ) to arrayOf(
            // Essential
            "q",
            "p",
            // Extra
            "m",
            "i",
            "b",
            "c",
            "f",
            "o",
            "h",
            "g",
            "d",
            "j",
            "l",
            "n",
            // Claude
            "k",
        ),
        arrayOf(
            "RootedDeviceUtil",
            "lb1.o"
        ) to arrayOf(
            // Claude
            "a",
            "b",
            "c"
        ),
        arrayOf(
            "CoreEncryptedPrefs",
            "hw.e",
        ) to arrayOf(
            // Claude
            "m",
        ),
        arrayOf(
            "DeviceIntegrityConfig",
            "com.nextbillion.groww.upi.autopay.model.DeviceIntegrityConfig"
        ) to arrayOf(
            // Gemini
            "f",
        ),
    )
}

package com.varuns2002.groww_root_bypass

import android.app.Application
import android.content.Context
import de.robv.android.xposed.*
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam

class RootBypass : IXposedHookLoadPackage {
    /**
     * This method is called when an app is loaded. It's called very early, even before
     * Application.onCreate is called.
     * Modules can set up their app-specific hooks here.
     *
     * @param loadPackageParam Information about the app.
     * @throws Throwable Everything the callback throws is caught and logged.
     */
    override fun handleLoadPackage(loadPackageParam: LoadPackageParam?) {
        // Log Package Name
        XposedBridge.log("Root Bypass: for package " + (loadPackageParam?.packageName ?: "null"))

        /*
        Hook after the app’s ClassLoader is ready
        Hook Application.attach() first, then use the real app classloader
        */
        XposedHelpers.findAndHookMethod(
            Application::class.java,
            "attach",
            Context::class.java,
            object : XC_MethodHook() {
                override fun afterHookedMethod(param: MethodHookParam) {
                    val cl = (param.args[0] as Context).classLoader
                    if (HookConfig.DEBUG) XposedBridge.log("Root Bypass: Application.attach() hooked")

                    // Find/hook classes here
                    hookAll(cl, HookConfig.hooksMapFalse, returnValue = false)
                    hookAll(cl, HookConfig.hooksMapTrue, returnValue = true)
                }
            }
        )
    }

    /**
     * Hooks every method named in [map]'s values (regardless of parameter types/overloads,
     * via [XposedBridge.hookAllMethods]) on the obfuscated class to always return [returnValue].
     */
    private fun hookAll(
        cl: ClassLoader,
        map: Map<Array<String>, Array<String>>,
        returnValue: Boolean
    ) {
        for ((key, methods) in map) {
            val classNameNormal = key[0]
            val classNameObfuscated = key[1]

            val clazz = XposedHelpers.findClassIfExists(classNameObfuscated, cl)

            if (clazz != null) {
                if (HookConfig.DEBUG) XposedBridge.log("Root Bypass: $classNameNormal found")
                for (method in methods) {
                    try {
                        // hookAllMethods matches every overload of this method name, so it
                        // works regardless of the (obfuscation-dependent) parameter types.
                        val unhooks = XposedBridge.hookAllMethods(
                            clazz,
                            method,
                            XC_MethodReplacement.returnConstant(returnValue)
                        )
                        if (unhooks.isEmpty()) {
                            if (HookConfig.DEBUG) XposedBridge.log("Root Bypass: $classNameNormal $classNameObfuscated $method not found, skipped")
                        } else if (HookConfig.DEBUG) {
                            XposedBridge.log("Root Bypass: $classNameNormal $classNameObfuscated $method hooked (${unhooks.size} overload(s)) -> $returnValue")
                        }
                    } catch (error: Throwable) {
                        if (HookConfig.DEBUG) XposedBridge.log("Root Bypass: $classNameNormal $classNameObfuscated $method hook failed: $error")
                    }
                }
            } else {
                if (HookConfig.DEBUG) XposedBridge.log("Root Bypass: $classNameNormal not found")
            }
        }
    }
}

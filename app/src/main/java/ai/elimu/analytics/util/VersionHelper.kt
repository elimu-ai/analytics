package ai.elimu.analytics.util

import android.content.Context
import android.content.pm.PackageManager
import timber.log.Timber

/**
 * Helps detect upgrades from previously installed versions of the app.
 */
object VersionHelper {
    /**
     * @return Application's version code from the `PackageManager`.
     */
    @JvmStatic
    fun getAppVersionCode(context: Context): Int {
        try {
            val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            return packageInfo.versionCode
        } catch (e: PackageManager.NameNotFoundException) {
            throw RuntimeException("Could not get package name: $e")
        }
    }

    /**
     * @param packageName The package name of another installed app, e.g. the app that reported an event.
     * @return The other app's version code, or `0` if the app is not found.
     */
    @JvmStatic
    fun getAppVersionCode(context: Context, packageName: String): Int {
        return try {
            context.packageManager.getPackageInfo(packageName, 0).longVersionCode.toInt()
        } catch (e: PackageManager.NameNotFoundException) {
            Timber.w(e, "Could not find versionCode for packageName: $packageName")
            0
        }
    }

    /**
     * Stores the version code of the application currently installed. And detects upgrades from previously installed
     * versions.
     */
    @JvmStatic
    fun updateAppVersion(context: Context) {
        Timber.i("updateAppVersion")

        // Check if the application's versionCode was upgraded
        var oldVersionCode = SharedPreferencesHelper.getAppVersionCode(context)
        val newVersionCode = getAppVersionCode(context)
        if (oldVersionCode == 0) {
            SharedPreferencesHelper.storeAppVersionCode(context, newVersionCode)
            oldVersionCode = newVersionCode
        }
        Timber.i("oldVersionCode: $oldVersionCode")
        Timber.i("newVersionCode: $newVersionCode")

        // Handle upgrade from previous version
        if (oldVersionCode < newVersionCode) {
            Timber.i("Upgrading application from version $oldVersionCode to $newVersionCode...")

//            if (oldVersionCode < ???) {
//                ...
//            }

            SharedPreferencesHelper.storeAppVersionCode(context, newVersionCode)
        }
    }
}

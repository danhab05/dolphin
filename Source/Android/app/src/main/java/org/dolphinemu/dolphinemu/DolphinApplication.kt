// SPDX-License-Identifier: GPL-2.0-or-later

package org.dolphinemu.dolphinemu

import android.app.Activity
import android.app.Application
import android.content.Context
import android.hardware.usb.UsbManager
import org.dolphinemu.dolphinemu.utils.ActivityTracker
import org.dolphinemu.dolphinemu.utils.DirectoryInitialization
import org.dolphinemu.dolphinemu.utils.GCAdapter
import org.dolphinemu.dolphinemu.utils.WiimoteAdapter

/**
 * DuoFold: Dolphin is embedded in the DuoFold app, which owns the Application class. This holder keeps Dolphin's original entry points (getAppContext,
 * getAppActivity) and is initialised by DuoFold in the Wii process.
 */
class DolphinApplication private constructor(private val application: Application) {
    private val activityTracker = ActivityTracker()

    private fun start() {
        application.registerActivityLifecycleCallbacks(activityTracker)
        System.loadLibrary("main")

        val usbManager = application.getSystemService(Context.USB_SERVICE) as UsbManager
        GCAdapter.manager = usbManager
        WiimoteAdapter.manager = usbManager

        if (DirectoryInitialization.shouldStart(application.applicationContext)) {
            DirectoryInitialization.start(application.applicationContext)
        }
    }

    companion object {
        /** Process in which every Dolphin component runs, so that the Wii emulator never shares memory or crashes with the DS one. */
        const val PROCESS_SUFFIX = ":wii"

        @JvmStatic
        lateinit var instance: DolphinApplication
            private set

        @JvmStatic
        fun initialize(application: Application) {
            if (::instance.isInitialized) {
                return
            }
            instance = DolphinApplication(application)
            instance.start()
        }

        @JvmStatic
        fun getAppContext(): Context = instance.application.applicationContext

        @JvmStatic
        fun getAppActivity(): Activity? = instance.activityTracker.currentActivity
    }
}

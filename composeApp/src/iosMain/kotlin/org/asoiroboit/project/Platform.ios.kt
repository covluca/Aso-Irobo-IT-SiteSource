package org.asoiroboit.project

import androidx.compose.runtime.Composable
import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()

actual fun getUrlHash(): String = ""

actual fun setUrlHash(hash: String) {}

@Composable
actual fun BindHashToState(onHashChange: (String) -> Unit) {}

actual fun internalSaveMemberId(id: String) {}

actual fun internalGetMemberId(): String? = null

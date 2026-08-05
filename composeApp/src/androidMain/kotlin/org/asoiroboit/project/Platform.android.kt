package org.asoiroboit.project

import android.os.Build
import androidx.compose.runtime.Composable

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()

actual fun getUrlHash(): String = ""

actual fun setUrlHash(hash: String) {}

@Composable
actual fun BindHashToState(onHashChange: (String) -> Unit) {}

actual fun internalSaveMemberId(id: String) {}

actual fun internalGetMemberId(): String? = null

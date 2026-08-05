package org.asoiroboit.project

import androidx.compose.runtime.Composable

class JVMPlatform : Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()

actual fun getUrlHash(): String = ""

actual fun setUrlHash(hash: String) {}

@Composable
actual fun BindHashToState(onHashChange: (String) -> Unit) {}

actual fun internalSaveMemberId(id: String) {}

actual fun internalGetMemberId(): String? = null

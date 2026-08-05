package org.asoiroboit.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.browser.window

class WasmPlatform: Platform {
    override val name: String = "Web with Kotlin/Wasm"
}

actual fun getPlatform(): Platform = WasmPlatform()

actual fun getUrlHash(): String = window.location.hash

actual fun setUrlHash(hash: String) {
    window.location.hash = hash
}

@Composable
actual fun BindHashToState(onHashChange: (String) -> Unit) {
    LaunchedEffect(Unit) {
        window.onhashchange = {
            onHashChange(window.location.hash)
            null
        }
    }
}

actual fun internalSaveMemberId(id: String) {
    window.localStorage.setItem("memberId", id)
}

actual fun internalGetMemberId(): String? {
    return window.localStorage.getItem("memberId")
}

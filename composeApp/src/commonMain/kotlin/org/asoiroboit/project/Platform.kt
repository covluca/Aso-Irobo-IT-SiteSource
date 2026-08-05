package org.asoiroboit.project

import androidx.compose.runtime.Composable

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect fun getUrlHash(): String

expect fun setUrlHash(hash: String)

@Composable
expect fun BindHashToState(onHashChange: (String) -> Unit)

fun saveMemberId(id: String) {
    internalSaveMemberId(id)
}

fun getMemberId(): String? {
    return internalGetMemberId()
}

expect fun internalSaveMemberId(id: String)
expect fun internalGetMemberId(): String?

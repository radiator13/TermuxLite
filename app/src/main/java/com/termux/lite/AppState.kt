package com.termux.lite

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class PendingPaste(
    val text: String,
    val lineCount: Int,
    val preview: String,
    val hasUnclosedQuote: Boolean
)

data class SessionInfo(
    val id: Int,
    val title: String,
    val label: String,
    val running: Boolean,
    val selected: Boolean,
    val canClose: Boolean
)

object AppState {
    var bootstrap: BootstrapState by mutableStateOf(BootstrapState.Starting)
    var ctrl: ModState by mutableStateOf(ModState.Off)
    var alt: ModState by mutableStateOf(ModState.Off)
    @Volatile
    var volumeCtrl: Boolean = false

    var theme: TerminalTheme by mutableStateOf(TermThemes.Paper)
    var extraKeys: Boolean by mutableStateOf(true)
    var keepScreenOn: Boolean by mutableStateOf(false)
    var volumeUpCtrlEnabled: Boolean by mutableStateOf(false)
    var confirmMultilinePaste: Boolean by mutableStateOf(true)
    var fontSize: Int by mutableIntStateOf(Prefs.DEFAULT_TEXT_SIZE)
    var fontId: String by mutableStateOf(TermFonts.DEFAULT_ID)
    var settingsOpen: Boolean by mutableStateOf(false)
    var drawerOpen: Boolean by mutableStateOf(false)
    var pendingDrawerClose: Boolean by mutableStateOf(false)
    var pendingPaste: PendingPaste? by mutableStateOf(null)
    var sessions: List<SessionInfo> by mutableStateOf(emptyList())

    fun controlDown(): Boolean = ctrl.isActive() || (volumeUpCtrlEnabled && volumeCtrl)

    fun altDown(): Boolean = alt.isActive()

    fun consumeOneShotModifiers() {
        ctrl = ctrl.consume()
        alt = alt.consume()
    }

    fun loadFromPrefs() {
        theme = TermThemes.byId(Prefs.themeId)
        extraKeys = Prefs.extraKeys
        keepScreenOn = Prefs.keepScreenOn
        volumeUpCtrlEnabled = Prefs.volumeUpCtrl
        confirmMultilinePaste = Prefs.confirmMultilinePaste
        fontSize = Prefs.textSize
        fontId = Prefs.fontId
    }
}

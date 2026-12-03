package com.termux.lite

import android.view.KeyEvent
import com.termux.terminal.KeyHandler
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExtraKeysTest {

    @Test
    fun compactKeysBarPlacesHomeBeforeEnd() {
        assertArrayEquals(
            arrayOf(
                ExtraAction.Esc,
                ExtraAction.Ctrl,
                ExtraAction.Alt,
                ExtraAction.Tab,
                ExtraAction.Left,
                ExtraAction.Up,
                ExtraAction.Down,
                ExtraAction.Right,
                ExtraAction.Home,
                ExtraAction.End
            ),
            COMPACT_KEYS
        )
    }

    @Test
    fun homeAndEndLabelsKeyCodesAndLongPressMatchTermux() {
        assertEquals("HOME", ExtraAction.Home.label())
        assertEquals("END", ExtraAction.End.label())
        assertEquals(KeyEvent.KEYCODE_MOVE_HOME, ExtraAction.Home.toKeyCode())
        assertEquals(KeyEvent.KEYCODE_MOVE_END, ExtraAction.End.toKeyCode())
        assertFalse(ExtraAction.Home.hasLongPress())
        assertFalse(ExtraAction.End.hasLongPress())
        assertTrue(ExtraAction.Ctrl.hasLongPress())
        assertTrue(ExtraAction.Alt.hasLongPress())
    }

    @Test
    fun homeAndEndSequencesHandleNormalAppModeAndModifiers() {
        assertEquals("\u001b[H", KeyHandler.getCode(KeyEvent.KEYCODE_MOVE_HOME, 0, false, false))
        assertEquals("\u001bOH", KeyHandler.getCode(KeyEvent.KEYCODE_MOVE_HOME, 0, true, false))
        assertEquals("\u001b[1;5H", KeyHandler.getCode(KeyEvent.KEYCODE_MOVE_HOME, KeyHandler.KEYMOD_CTRL, false, false))
        assertEquals("\u001b[1;3H", KeyHandler.getCode(KeyEvent.KEYCODE_MOVE_HOME, KeyHandler.KEYMOD_ALT, false, false))

        assertEquals("\u001b[F", KeyHandler.getCode(KeyEvent.KEYCODE_MOVE_END, 0, false, false))
        assertEquals("\u001bOF", KeyHandler.getCode(KeyEvent.KEYCODE_MOVE_END, 0, true, false))
        assertEquals("\u001b[1;5F", KeyHandler.getCode(KeyEvent.KEYCODE_MOVE_END, KeyHandler.KEYMOD_CTRL, false, false))
        assertEquals("\u001b[1;3F", KeyHandler.getCode(KeyEvent.KEYCODE_MOVE_END, KeyHandler.KEYMOD_ALT, false, false))
    }
}

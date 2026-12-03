package com.termux.lite

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SessionLifecycleTest {
    @Test
    fun lastSessionAlwaysAutoCloses() {
        assertTrue(shouldAutoCloseFinishedSession(0, 1))
        assertTrue(shouldAutoCloseFinishedSession(1, 1))
        assertTrue(shouldAutoCloseFinishedSession(137, 1))
        assertTrue(shouldAutoCloseFinishedSession(0, 0))
    }

    @Test
    fun extraSessionsAutoCloseCleanOrCtrlC() {
        assertTrue(shouldAutoCloseFinishedSession(0, 2))
        assertTrue(shouldAutoCloseFinishedSession(130, 3))
    }

    @Test
    fun extraSessionsKeepCrashesUntilEnter() {
        assertFalse(shouldAutoCloseFinishedSession(1, 2))
        assertFalse(shouldAutoCloseFinishedSession(137, 2))
        assertFalse(shouldAutoCloseFinishedSession(-9, 4))
    }

    @Test
    fun newSessionInheritsRunningSessionCwdWhenDirectoryExists() {
        val home = "/data/data/com.termux/files/home"
        val resolved = resolveNewSessionWorkingDirectory(
            sessionCwd = "/folder1",
            initialCwd = home,
            shellPid = 1234,
            defaultHome = home,
            isDir = { it == "/folder1" }
        )
        assertEquals("/folder1", resolved)
    }

    @Test
    fun newSessionFallsBackToHomeWhenMissingExitedOrUnstarted() {
        val home = "/data/data/com.termux/files/home"
        // Deleted or non-existent directory falls back to home
        assertEquals(
            home,
            resolveNewSessionWorkingDirectory("/deleted", home, 1234, home) { false }
        )
        // Exited session (-1) falls back to home even if initialCwd existed
        assertEquals(
            home,
            resolveNewSessionWorkingDirectory("/folder1", "/folder1", -1, home) { true }
        )
        // Null/blank cwd falls back to home
        assertEquals(
            home,
            resolveNewSessionWorkingDirectory("  ", home, 1234, home) { true }
        )
        // Pending session (pid == 0) inherits initialCwd if valid
        assertEquals(
            "/folder1",
            resolveNewSessionWorkingDirectory(null, "/folder1", 0, home) { it == "/folder1" }
        )
    }
}

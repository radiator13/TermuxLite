package com.termux.terminal;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class TerminalTextUtilsTest {

    @Test
    public void joinLinesAsSingleLineHandlesNullAndBlank() {
        assertNull(TerminalTextUtils.joinLinesAsSingleLine(null));
        assertEquals("", TerminalTextUtils.joinLinesAsSingleLine(""));
        assertEquals("", TerminalTextUtils.joinLinesAsSingleLine("   \n  \r\n\t "));
    }

    @Test
    public void joinLinesAsSingleLineCollapsesMargins() {
        assertEquals(
            "echo \"hello world\" && ls -la",
            TerminalTextUtils.joinLinesAsSingleLine("  echo \"hello\r\n    world\"\n   && ls -la  ")
        );
    }
}

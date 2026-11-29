package com.termux.terminal;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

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

    @Test
    public void hasLineBreakInsideQuoteDetectsSplitQuotes() {
        assertFalse(TerminalTextUtils.hasLineBreakInsideQuote(null));
        assertFalse(TerminalTextUtils.hasLineBreakInsideQuote("echo \"ok\"\nls -la\n"));
        assertTrue(TerminalTextUtils.hasLineBreakInsideQuote("echo \"hello\nworld\""));
        assertTrue(TerminalTextUtils.hasLineBreakInsideQuote("echo 'hello\nworld'"));
        assertFalse(TerminalTextUtils.hasLineBreakInsideQuote("echo \"hello \\\nworld\""));
        assertFalse(TerminalTextUtils.hasLineBreakInsideQuote("x = \"\"\"hello\nworld\"\"\""));
    }

    @Test
    public void countLinesAndPreviewHandleCrlfAndTruncation() {
        assertEquals(0, TerminalTextUtils.countLines(""));
        assertEquals(3, TerminalTextUtils.countLines("one\r\ntwo\nthree"));
        assertEquals("a\nb\nc\nd\n  …", TerminalTextUtils.buildPastePreview("a\nb\nc\nd\ne", 4, 20));
        assertEquals("a\nb\nc\nd", TerminalTextUtils.buildPastePreview("a\nb\nc\nd\n", 4, 20));
        assertEquals("12345…", TerminalTextUtils.buildPastePreview("123456789", 4, 5));
    }
}

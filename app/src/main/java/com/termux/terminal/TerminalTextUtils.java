package com.termux.terminal;

/**
 * Utilities for normalizing terminal text selections.
 */
public final class TerminalTextUtils {

    private TerminalTextUtils() {
    }

    /**
     * Join multi-line text into a single space-separated line, trimming horizontal padding
     * introduced by terminal wrapping or TUI margins.
     */
    public static String joinLinesAsSingleLine(String text) {
        if (text == null) return null;
        if (text.isEmpty()) return "";

        String[] lines = text.split("\r?\n");
        StringBuilder result = new StringBuilder(text.length());
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;
            if (result.length() > 0) result.append(' ');
            result.append(trimmed);
        }
        return result.toString();
    }
}

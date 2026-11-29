package com.termux.terminal;

/**
 * Utilities for normalizing terminal text selections, multi-line paste previews,
 * and detecting accidental line breaks inside unclosed quotes.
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

    /**
     * Detect whether a line break occurs inside an unclosed single or double quote
     * (excluding triple-quoted multi-line strings and backslash-escaped line continuations).
     */
    public static boolean hasLineBreakInsideQuote(String text) {
        if (text == null || text.isEmpty()) return false;

        int end = text.length();
        while (end > 0 && (text.charAt(end - 1) == '\n' || text.charAt(end - 1) == '\r')) {
            end--;
        }
        if (end == 0) return false;

        final int NONE = 0;
        final int SINGLE = 1;
        final int DOUBLE = 2;
        final int TRIPLE_SINGLE = 3;
        final int TRIPLE_DOUBLE = 4;

        int state = NONE;
        for (int i = 0; i < end; i++) {
            char c = text.charAt(i);

            if (c == '\r' || c == '\n') {
                if (state == SINGLE || state == DOUBLE) {
                    return true;
                }
                if (c == '\r' && i + 1 < end && text.charAt(i + 1) == '\n') {
                    i++;
                }
                continue;
            }

            if (state == NONE) {
                if (c == '\'' && i + 2 < end && text.charAt(i + 1) == '\'' && text.charAt(i + 2) == '\'') {
                    state = TRIPLE_SINGLE;
                    i += 2;
                } else if (c == '"' && i + 2 < end && text.charAt(i + 1) == '"' && text.charAt(i + 2) == '"') {
                    state = TRIPLE_DOUBLE;
                    i += 2;
                } else if (c == '\'') {
                    state = SINGLE;
                } else if (c == '"') {
                    state = DOUBLE;
                }
            } else if (state == SINGLE) {
                if (c == '\'') {
                    state = NONE;
                }
            } else if (state == DOUBLE) {
                if (c == '\\') {
                    if (i + 1 < end && text.charAt(i + 1) == '\r' && i + 2 < end && text.charAt(i + 2) == '\n') {
                        i += 2;
                    } else if (i + 1 < end) {
                        i++;
                    }
                } else if (c == '"') {
                    state = NONE;
                }
            } else if (state == TRIPLE_SINGLE) {
                if (c == '\\') {
                    if (i + 1 < end) i++;
                } else if (c == '\'' && i + 2 < end && text.charAt(i + 1) == '\'' && text.charAt(i + 2) == '\'') {
                    state = NONE;
                    i += 2;
                }
            } else {
                if (c == '\\') {
                    if (i + 1 < end) i++;
                } else if (c == '"' && i + 2 < end && text.charAt(i + 1) == '"' && text.charAt(i + 2) == '"') {
                    state = NONE;
                    i += 2;
                }
            }
        }
        return false;
    }

    /** Count logical lines (\r\n, \n, or \r) without allocating intermediate arrays. */
    public static int countLines(String text) {
        if (text == null || text.isEmpty()) return 0;
        int lines = 1;
        for (int i = 0, len = text.length(); i < len; i++) {
            char c = text.charAt(i);
            if (c == '\r') {
                lines++;
                if (i + 1 < len && text.charAt(i + 1) == '\n') i++;
            } else if (c == '\n') {
                lines++;
            }
        }
        return lines;
    }

    /** Build a bounded multi-line preview (up to maxLines, each line truncated cleanly). */
    public static String buildPastePreview(String text, int maxLines, int maxCharsPerLine) {
        if (text == null || text.isEmpty() || maxLines <= 0) return "";
        StringBuilder out = new StringBuilder();
        int line = 0;
        int i = 0;
        int len = text.length();
        while (i <= len && line < maxLines) {
            int lineStart = i;
            int lineEnd = i;
            while (lineEnd < len) {
                char c = text.charAt(lineEnd);
                if (c == '\r' || c == '\n') break;
                lineEnd++;
            }
            if (line > 0) out.append('\n');
            int visibleLen = lineEnd - lineStart;
            if (visibleLen > maxCharsPerLine) {
                out.append(text, lineStart, lineStart + maxCharsPerLine).append('…');
            } else {
                out.append(text, lineStart, lineEnd);
            }
            line++;
            if (lineEnd >= len) {
                i = len + 1;
                break;
            }
            if (text.charAt(lineEnd) == '\r' && lineEnd + 1 < len && text.charAt(lineEnd + 1) == '\n') {
                i = lineEnd + 2;
            } else {
                i = lineEnd + 1;
            }
        }
        if (i < len) {
            out.append("\n  …");
        }
        return out.toString();
    }
}

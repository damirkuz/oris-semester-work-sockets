package ru.kuzdikenov.pixelgame.common.util;

import java.util.regex.Pattern;

public final class DelimitedParser {

    private final String source;
    private final String delimiterRegex;

    public DelimitedParser(String source, String delimiter) {
        this.source = source != null ? source : "";
        this.delimiterRegex = Pattern.quote(delimiter);
    }

    public String getPart(int index) {
        if (index < 0 || source.isEmpty()) {
            return "";
        }

        String[] parts = source.split(delimiterRegex, -1);
        if (index >= parts.length) {
            return "";
        }
        return parts[index];
    }
}


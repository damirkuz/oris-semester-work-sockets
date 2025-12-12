package ru.kuzdikenov.pixelgame.common.util;

import java.util.regex.Pattern;

public record DelimitedParser(String source, String delimiterRegex) {

    public DelimitedParser(String source, String delimiterRegex) {
        this.source = source != null ? source : "";
        this.delimiterRegex = Pattern.quote(delimiterRegex);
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


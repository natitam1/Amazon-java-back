package com.wabi.amazon.swing.auth;

import java.util.LinkedHashMap;
import java.util.Map;

final class Json {

    private Json() {
    }

    static String encode(Map<String, Object> values) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, Object> entry : values.entrySet()) {
            if (!first) {
                sb.append(",");
            }
            first = false;
            sb.append("\"").append(escape(entry.getKey())).append("\":");
            Object value = entry.getValue();
            if (value instanceof Number) {
                sb.append(value.toString());
            } else {
                sb.append("\"").append(escape(String.valueOf(value))).append("\"");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    static Map<String, String> decode(String json) {
        Map<String, String> result = new LinkedHashMap<>();
        int i = 0;
        int n = json.length();
        while (i < n && json.charAt(i) != '{') {
            i++;
        }
        i++;
        while (i < n) {
            while (i < n && isWhitespace(json.charAt(i))) {
                i++;
            }
            if (i >= n || json.charAt(i) == '}') {
                break;
            }
            StringBuilder key = new StringBuilder();
            i = readString(json, i, key);
            while (i < n && json.charAt(i) != ':') {
                i++;
            }
            i++;
            while (i < n && isWhitespace(json.charAt(i))) {
                i++;
            }
            StringBuilder value = new StringBuilder();
            if (i < n && json.charAt(i) == '"') {
                i = readString(json, i, value);
            } else {
                while (i < n && json.charAt(i) != ',' && json.charAt(i) != '}') {
                    value.append(json.charAt(i));
                    i++;
                }
            }
            result.put(key.toString(), value.toString().trim());
            while (i < n && json.charAt(i) != ',' && json.charAt(i) != '}') {
                i++;
            }
            if (i < n && json.charAt(i) == ',') {
                i++;
            }
        }
        return result;
    }

    private static int readString(String json, int start, StringBuilder out) {
        int i = start + 1;
        while (i < json.length()) {
            char c = json.charAt(i);
            if (c == '\\' && i + 1 < json.length()) {
                out.append(unescape(json.charAt(i + 1)));
                i += 2;
                continue;
            }
            if (c == '"') {
                i++;
                break;
            }
            out.append(c);
            i++;
        }
        return i;
    }

    private static char unescape(char c) {
        switch (c) {
            case 'n':
                return '\n';
            case 't':
                return '\t';
            case 'r':
                return '\r';
            default:
                return c;
        }
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static boolean isWhitespace(char c) {
        return c == ' ' || c == '\n' || c == '\r' || c == '\t';
    }
}

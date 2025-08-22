package org.apache.commons.net.util;

import java.nio.charset.Charset;

public class b {
    public static Charset a(String str) {
        return str == null ? Charset.defaultCharset() : Charset.forName(str);
    }

    public static Charset b(String str, String str2) {
        return str == null ? Charset.forName(str2) : Charset.forName(str);
    }
}

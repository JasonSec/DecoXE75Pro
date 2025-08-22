package org.apache.commons.codec.digest;

import java.nio.charset.StandardCharsets;

public class b {
    public static String a(String str) {
        return b(str, (String) null);
    }

    public static String b(String str, String str2) {
        return d(str.getBytes(StandardCharsets.UTF_8), str2);
    }

    public static String c(byte[] bArr) {
        return d(bArr, (String) null);
    }

    public static String d(byte[] bArr, String str) {
        return str == null ? k.e(bArr) : str.startsWith("$6$") ? k.f(bArr, str) : str.startsWith("$5$") ? k.b(bArr, str) : str.startsWith("$1$") ? e.g(bArr, str) : l.f(bArr, str);
    }
}

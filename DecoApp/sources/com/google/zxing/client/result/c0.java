package com.google.zxing.client.result;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.zxing.k;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class c0 extends t {

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f26884f = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* renamed from: g  reason: collision with root package name */
    private static final Pattern f26885g = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    static boolean q(String str) {
        if (str.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            return false;
        }
        Matcher matcher = f26884f.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f26885g.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }

    /* renamed from: r */
    public b0 k(k kVar) {
        String c10 = t.c(kVar);
        if (c10.startsWith("URL:") || c10.startsWith("URI:")) {
            return new b0(c10.substring(4).trim(), (String) null);
        }
        String trim = c10.trim();
        if (q(trim)) {
            return new b0(trim, (String) null);
        }
        return null;
    }
}

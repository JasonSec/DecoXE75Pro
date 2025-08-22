package com.google.zxing.client.result;

import com.google.zxing.k;
import java.util.regex.Pattern;

public final class j extends a {

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f26951f = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    static boolean s(String str) {
        return str != null && f26951f.matcher(str).matches() && str.indexOf(64) >= 0;
    }

    /* renamed from: t */
    public h k(k kVar) {
        String[] q10;
        String c10 = t.c(kVar);
        if (!c10.startsWith("MATMSG:") || (q10 = a.q("TO:", c10, true)) == null) {
            return null;
        }
        for (String s10 : q10) {
            if (!s(s10)) {
                return null;
            }
        }
        return new h(q10, (String[]) null, (String[]) null, a.r("SUB:", c10, false), a.r("BODY:", c10, false));
    }
}

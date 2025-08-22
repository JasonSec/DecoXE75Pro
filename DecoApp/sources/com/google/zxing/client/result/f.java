package com.google.zxing.client.result;

import com.google.zxing.k;

public final class f extends a {
    /* renamed from: s */
    public b0 k(k kVar) {
        String g10 = kVar.g();
        if (!g10.startsWith("MEBKM:")) {
            return null;
        }
        String r10 = a.r("TITLE:", g10, true);
        String[] q10 = a.q("URL:", g10, true);
        if (q10 == null) {
            return null;
        }
        String str = q10[0];
        if (c0.q(str)) {
            return new b0(str, r10);
        }
        return null;
    }
}

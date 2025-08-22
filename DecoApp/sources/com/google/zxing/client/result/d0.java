package com.google.zxing.client.result;

import com.google.zxing.k;

public final class d0 extends t {
    /* renamed from: q */
    public b0 k(k kVar) {
        int indexOf;
        String c10 = t.c(kVar);
        String str = null;
        if ((!c10.startsWith("urlto:") && !c10.startsWith("URLTO:")) || (indexOf = c10.indexOf(58, 6)) < 0) {
            return null;
        }
        if (indexOf > 6) {
            str = c10.substring(6, indexOf);
        }
        return new b0(c10.substring(indexOf + 1), str);
    }
}

package com.google.zxing.client.result;

import com.google.zxing.k;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;

public final class b extends t {
    private static String[] q(String str, int i10, String str2, boolean z10) {
        ArrayList arrayList = null;
        for (int i11 = 1; i11 <= i10; i11++) {
            String g10 = t.g(str + i11 + ':', str2, StringUtil.CARRIAGE_RETURN, z10);
            if (g10 == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(i10);
            }
            arrayList.add(g10);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: r */
    public d k(k kVar) {
        String c10 = t.c(kVar);
        String[] strArr = null;
        if (!c10.contains("MEMORY") || !c10.contains("\r\n")) {
            return null;
        }
        String g10 = t.g("NAME1:", c10, StringUtil.CARRIAGE_RETURN, true);
        String g11 = t.g("NAME2:", c10, StringUtil.CARRIAGE_RETURN, true);
        String[] q10 = q("TEL", 3, c10, true);
        String[] q11 = q("MAIL", 3, c10, true);
        String g12 = t.g("MEMORY:", c10, StringUtil.CARRIAGE_RETURN, false);
        String g13 = t.g("ADD:", c10, StringUtil.CARRIAGE_RETURN, true);
        if (g13 != null) {
            strArr = new String[]{g13};
        }
        return new d(t.j(g10), (String[]) null, g11, q10, (String[]) null, q11, (String[]) null, (String) null, g12, strArr, (String[]) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null);
    }
}

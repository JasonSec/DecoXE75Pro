package com.tplink.apps.data.tss.repository;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u000e\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000H\u0002\u001a\u000e\u0010\u0002\u001a\u00020\u0000*\u0004\u0018\u00010\u0000H\u0002\u001a\u000e\u0010\u0003\u001a\u00020\u0000*\u0004\u0018\u00010\u0000H\u0002¨\u0006\u0004"}, d2 = {"", "f", "e", "d", "tss_release"}, k = 2, mv = {1, 7, 1})
public final class b {
    /* access modifiers changed from: private */
    public static final String d(String str) {
        if (str == null) {
            return "TP-Link";
        }
        switch (str.hashCode()) {
            case -1419579974:
                return !str.equals("aginet") ? "TP-Link" : "Aginet";
            case -877151214:
                return !str.equals("tether") ? "TP-Link" : "Archer";
            case 3079341:
                return !str.equals("deco") ? "TP-Link" : "Deco";
            case 3552556:
                return str.equals("tapo") ? "Tapo" : "TP-Link";
            default:
                return "TP-Link";
        }
    }

    /* access modifiers changed from: private */
    public static final String e(String str) {
        if (str == null) {
            return "";
        }
        int E3 = StringsKt__StringsKt.E3(str, '(', 0, false, 6, (Object) null);
        int E32 = StringsKt__StringsKt.E3(str, ')', 0, false, 6, (Object) null);
        boolean z10 = false;
        if (1 <= E3 && E3 < E32) {
            z10 = true;
        }
        if (!z10) {
            return "";
        }
        String substring = str.substring(E3 + 1, E32);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String upperCase = substring.toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase;
    }

    /* access modifiers changed from: private */
    public static final String f(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        String obj = StringsKt__StringsKt.E5(u.i2(u.i2(u.i2(u.i2(u.i2(str, "Tapo", "", true), "Deco", "", true), "Archer", "", true), "Aginet", "", true), "TP-Link", "", true)).toString();
        int q32 = StringsKt__StringsKt.q3(obj, '(', 0, false, 6, (Object) null);
        if (q32 == -1) {
            return obj;
        }
        String substring = obj.substring(0, q32);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}

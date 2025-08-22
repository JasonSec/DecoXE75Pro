package com.tplink.apps.data.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\f\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002\u001a\f\u0010\u0002\u001a\u00020\u0000*\u00020\u0000H\u0002¨\u0006\u0003"}, d2 = {"", "d", "c", "tss_release"}, k = 2, mv = {1, 7, 1})
public final class e {
    /* access modifiers changed from: private */
    public static final String c(String str) {
        return TssDeviceType.Companion.a(str).getBrandType();
    }

    /* access modifiers changed from: private */
    public static final String d(String str) {
        if (str.length() == 0) {
            return "";
        }
        String obj = StringsKt__StringsKt.E5(u.i2(u.i2(u.i2(u.i2(u.i2(str, "Tapo", "", true), "Deco", "", true), "Archer", "", true), "Aginet", "", true), "TP-Link", "", true)).toString();
        int q32 = StringsKt__StringsKt.q3(obj, '(', 0, false, 6, (Object) null);
        if (q32 != -1) {
            obj = obj.substring(0, q32);
            f0.o(obj, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        int E3 = StringsKt__StringsKt.E3(obj, ' ', 0, false, 6, (Object) null);
        if (E3 == -1) {
            return obj;
        }
        String substring = obj.substring(0, E3);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}

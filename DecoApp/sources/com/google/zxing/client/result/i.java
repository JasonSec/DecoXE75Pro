package com.google.zxing.client.result;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.net.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.google.zxing.k;
import java.util.Map;
import java.util.regex.Pattern;

public final class i extends t {

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f26942f = Pattern.compile(AppInfo.f17638o);

    /* renamed from: q */
    public h k(k kVar) {
        String str;
        String str2;
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        String str3;
        String c10 = t.c(kVar);
        String[] strArr4 = null;
        if (c10.startsWith(b.f9145b) || c10.startsWith("MAILTO:")) {
            String substring = c10.substring(7);
            int indexOf = substring.indexOf(63);
            if (indexOf >= 0) {
                substring = substring.substring(0, indexOf);
            }
            try {
                String p10 = t.p(substring);
                String[] split = !p10.isEmpty() ? f26942f.split(p10) : null;
                Map<String, String> m10 = t.m(c10);
                if (m10 != null) {
                    if (split == null && (str3 = m10.get(v.h.f6268d)) != null) {
                        split = f26942f.split(str3);
                    }
                    String str4 = m10.get("cc");
                    String[] split2 = str4 != null ? f26942f.split(str4) : null;
                    String str5 = m10.get("bcc");
                    if (str5 != null) {
                        strArr4 = f26942f.split(str5);
                    }
                    str = m10.get("body");
                    strArr3 = split;
                    strArr = strArr4;
                    strArr2 = split2;
                    str2 = m10.get("subject");
                } else {
                    strArr3 = split;
                    strArr2 = null;
                    strArr = null;
                    str2 = null;
                    str = null;
                }
                return new h(strArr3, strArr2, strArr, str2, str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } else if (!j.s(c10)) {
            return null;
        } else {
            return new h(c10);
        }
    }
}

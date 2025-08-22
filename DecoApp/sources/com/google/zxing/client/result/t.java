package com.google.zxing.client.result;

import com.google.zxing.k;
import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    private static final t[] f26978a = {new f(), new c(), new j(), new b(), new e0(), new e(), new f0(), new i(), new x(), new z(), new u(), new w(), new n(), new j0(), new d0(), new c0(), new p(), new s(), new l(), new h0()};

    /* renamed from: b  reason: collision with root package name */
    private static final Pattern f26979b = Pattern.compile("\\d+");

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f26980c = Pattern.compile(l.f58374u);

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f26981d = Pattern.compile("=");

    /* renamed from: e  reason: collision with root package name */
    private static final String f26982e = "﻿";

    private static void a(CharSequence charSequence, Map<String, String> map) {
        String[] split = f26981d.split(charSequence, 2);
        if (split.length == 2) {
            try {
                map.put(split[0], p(split[1]));
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    private static int b(CharSequence charSequence, int i10) {
        int i11 = i10 - 1;
        int i12 = 0;
        while (i11 >= 0 && charSequence.charAt(i11) == '\\') {
            i12++;
            i11--;
        }
        return i12;
    }

    protected static String c(k kVar) {
        String g10 = kVar.g();
        return g10.startsWith("﻿") ? g10.substring(1) : g10;
    }

    protected static boolean d(CharSequence charSequence, int i10) {
        return charSequence != null && i10 > 0 && i10 == charSequence.length() && f26979b.matcher(charSequence).matches();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r4 = r4 + r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static boolean e(java.lang.CharSequence r2, int r3, int r4) {
        /*
            r0 = 0
            if (r2 == 0) goto L_0x001f
            if (r4 > 0) goto L_0x0006
            goto L_0x001f
        L_0x0006:
            int r4 = r4 + r3
            int r1 = r2.length()
            if (r1 < r4) goto L_0x001f
            java.util.regex.Pattern r1 = f26979b
            java.lang.CharSequence r2 = r2.subSequence(r3, r4)
            java.util.regex.Matcher r2 = r1.matcher(r2)
            boolean r2 = r2.matches()
            if (r2 == 0) goto L_0x001f
            r2 = 1
            return r2
        L_0x001f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.t.e(java.lang.CharSequence, int, int):boolean");
    }

    static String[] f(String str, String str2, char c10, boolean z10) {
        int length = str2.length();
        ArrayList arrayList = null;
        int i10 = 0;
        while (i10 < length) {
            int indexOf = str2.indexOf(str, i10);
            if (indexOf < 0) {
                break;
            }
            int length2 = indexOf + str.length();
            boolean z11 = true;
            ArrayList arrayList2 = arrayList;
            int i11 = length2;
            while (z11) {
                int indexOf2 = str2.indexOf(c10, i11);
                if (indexOf2 < 0) {
                    i11 = str2.length();
                } else if (b(str2, indexOf2) % 2 != 0) {
                    i11 = indexOf2 + 1;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(3);
                    }
                    String o10 = o(str2.substring(length2, indexOf2));
                    if (z10) {
                        o10 = o10.trim();
                    }
                    if (!o10.isEmpty()) {
                        arrayList2.add(o10);
                    }
                    i11 = indexOf2 + 1;
                }
                z11 = false;
            }
            i10 = i11;
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    static String g(String str, String str2, char c10, boolean z10) {
        String[] f10 = f(str, str2, c10, z10);
        if (f10 == null) {
            return null;
        }
        return f10[0];
    }

    protected static void h(String str, StringBuilder sb2) {
        if (str != null) {
            sb2.append(10);
            sb2.append(str);
        }
    }

    protected static void i(String[] strArr, StringBuilder sb2) {
        if (strArr != null) {
            for (String append : strArr) {
                sb2.append(10);
                sb2.append(append);
            }
        }
    }

    protected static String[] j(String str) {
        if (str == null) {
            return null;
        }
        return new String[]{str};
    }

    protected static int l(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        char c11 = 'a';
        if (c10 < 'a' || c10 > 'f') {
            c11 = 'A';
            if (c10 < 'A' || c10 > 'F') {
                return -1;
            }
        }
        return (c10 - c11) + 10;
    }

    static Map<String, String> m(String str) {
        int indexOf = str.indexOf(63);
        if (indexOf < 0) {
            return null;
        }
        HashMap hashMap = new HashMap(3);
        for (String a10 : f26980c.split(str.substring(indexOf + 1))) {
            a(a10, hashMap);
        }
        return hashMap;
    }

    public static q n(k kVar) {
        for (t k10 : f26978a) {
            q k11 = k10.k(kVar);
            if (k11 != null) {
                return k11;
            }
        }
        return new a0(kVar.g(), (String) null);
    }

    protected static String o(String str) {
        int indexOf = str.indexOf(92);
        if (indexOf < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length - 1);
        sb2.append(str.toCharArray(), 0, indexOf);
        boolean z10 = false;
        while (indexOf < length) {
            char charAt = str.charAt(indexOf);
            if (z10 || charAt != '\\') {
                sb2.append(charAt);
                z10 = false;
            } else {
                z10 = true;
            }
            indexOf++;
        }
        return sb2.toString();
    }

    static String p(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public abstract q k(k kVar);
}

package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class b implements c0 {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, b> f101938c;

    /* renamed from: a  reason: collision with root package name */
    private final int f101939a;

    /* renamed from: b  reason: collision with root package name */
    private final String f101940b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(b("SHA-256", 32, 16, 67, 10), new b(1, "XMSS_SHA2_10_256"));
        hashMap.put(b("SHA-256", 32, 16, 67, 16), new b(2, "XMSS_SHA2_16_256"));
        hashMap.put(b("SHA-256", 32, 16, 67, 20), new b(3, "XMSS_SHA2_20_256"));
        hashMap.put(b("SHA-512", 64, 16, 131, 10), new b(4, "XMSS_SHA2_10_512"));
        hashMap.put(b("SHA-512", 64, 16, 131, 16), new b(5, "XMSS_SHA2_16_512"));
        hashMap.put(b("SHA-512", 64, 16, 131, 20), new b(6, "XMSS_SHA2_20_512"));
        hashMap.put(b("SHAKE128", 32, 16, 67, 10), new b(7, "XMSS_SHAKE_10_256"));
        hashMap.put(b("SHAKE128", 32, 16, 67, 16), new b(8, "XMSS_SHAKE_16_256"));
        hashMap.put(b("SHAKE128", 32, 16, 67, 20), new b(9, "XMSS_SHAKE_20_256"));
        hashMap.put(b("SHAKE256", 64, 16, 131, 10), new b(10, "XMSS_SHAKE_10_512"));
        hashMap.put(b("SHAKE256", 64, 16, 131, 16), new b(11, "XMSS_SHAKE_16_512"));
        hashMap.put(b("SHAKE256", 64, 16, 131, 20), new b(12, "XMSS_SHAKE_20_512"));
        f101938c = Collections.unmodifiableMap(hashMap);
    }

    private b(int i10, String str) {
        this.f101939a = i10;
        this.f101940b = str;
    }

    private static String b(String str, int i10, int i11, int i12, int i13) {
        if (str != null) {
            return str + "-" + i10 + "-" + i11 + "-" + i12 + "-" + i13;
        }
        throw new NullPointerException("algorithmName == null");
    }

    public static b c(String str, int i10, int i11, int i12, int i13) {
        if (str != null) {
            return f101938c.get(b(str, i10, i11, i12, i13));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public int a() {
        return this.f101939a;
    }

    public String toString() {
        return this.f101940b;
    }
}

package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class i implements c0 {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, i> f102014c;

    /* renamed from: a  reason: collision with root package name */
    private final int f102015a;

    /* renamed from: b  reason: collision with root package name */
    private final String f102016b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(b("SHA-256", 32, 16, 67), new i(16777217, "WOTSP_SHA2-256_W16"));
        hashMap.put(b("SHA-512", 64, 16, 131), new i(33554434, "WOTSP_SHA2-512_W16"));
        hashMap.put(b("SHAKE128", 32, 16, 67), new i(50331651, "WOTSP_SHAKE128_W16"));
        hashMap.put(b("SHAKE256", 64, 16, 131), new i(67108868, "WOTSP_SHAKE256_W16"));
        f102014c = Collections.unmodifiableMap(hashMap);
    }

    private i(int i10, String str) {
        this.f102015a = i10;
        this.f102016b = str;
    }

    private static String b(String str, int i10, int i11, int i12) {
        if (str != null) {
            return str + "-" + i10 + "-" + i11 + "-" + i12;
        }
        throw new NullPointerException("algorithmName == null");
    }

    protected static i c(String str, int i10, int i11, int i12) {
        if (str != null) {
            return f102014c.get(b(str, i10, i11, i12));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public int a() {
        return this.f102015a;
    }

    public String toString() {
        return this.f102016b;
    }
}

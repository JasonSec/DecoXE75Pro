package org.bouncycastle.crypto.signers;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.j;

public class t {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, Integer> f67644a;

    /* renamed from: b  reason: collision with root package name */
    public static final int f67645b = 188;

    /* renamed from: c  reason: collision with root package name */
    public static final int f67646c = 12748;

    /* renamed from: d  reason: collision with root package name */
    public static final int f67647d = 13004;

    /* renamed from: e  reason: collision with root package name */
    public static final int f67648e = 13260;

    /* renamed from: f  reason: collision with root package name */
    public static final int f67649f = 13516;

    /* renamed from: g  reason: collision with root package name */
    public static final int f67650g = 13772;

    /* renamed from: h  reason: collision with root package name */
    public static final int f67651h = 14028;

    /* renamed from: i  reason: collision with root package name */
    public static final int f67652i = 14284;

    /* renamed from: j  reason: collision with root package name */
    public static final int f67653j = 14540;

    /* renamed from: k  reason: collision with root package name */
    public static final int f67654k = 14796;

    /* renamed from: l  reason: collision with root package name */
    public static final int f67655l = 15052;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("RIPEMD128", j.g(13004));
        hashMap.put("RIPEMD160", j.g(12748));
        hashMap.put("SHA-1", j.g(13260));
        hashMap.put("SHA-224", j.g(14540));
        hashMap.put("SHA-256", j.g(13516));
        hashMap.put("SHA-384", j.g(14028));
        hashMap.put("SHA-512", j.g(13772));
        hashMap.put(f.f94473h, j.g(f67654k));
        hashMap.put("SHA-512/256", j.g(f67655l));
        hashMap.put("Whirlpool", j.g(14284));
        f67644a = Collections.unmodifiableMap(hashMap);
    }

    public static Integer a(s sVar) {
        return f67644a.get(sVar.b());
    }

    public static boolean b(s sVar) {
        return !f67644a.containsKey(sVar.b());
    }
}

package org.bouncycastle.crypto.util;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.j;

public class i extends j {

    /* renamed from: e  reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.b f67718e;

    /* renamed from: f  reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.b f67719f;

    /* renamed from: g  reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.b f67720g;

    /* renamed from: h  reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.b f67721h;

    /* renamed from: i  reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.b f67722i;

    /* renamed from: j  reason: collision with root package name */
    private static final Map f67723j;

    /* renamed from: b  reason: collision with root package name */
    private final int f67724b;

    /* renamed from: c  reason: collision with root package name */
    private final int f67725c;

    /* renamed from: d  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f67726d;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f67727a = 1024;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f67728b = -1;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public org.bouncycastle.asn1.x509.b f67729c = i.f67718e;

        public i d() {
            return new i(this);
        }

        public b e(int i10) {
            this.f67727a = i10;
            return this;
        }

        public b f(org.bouncycastle.asn1.x509.b bVar) {
            this.f67729c = bVar;
            return this;
        }

        public b g(int i10) {
            this.f67728b = i10;
            return this;
        }
    }

    static {
        y yVar = s.J5;
        d2 d2Var = d2.f96091b;
        f67718e = new org.bouncycastle.asn1.x509.b(yVar, d2Var);
        y yVar2 = s.L5;
        f67719f = new org.bouncycastle.asn1.x509.b(yVar2, d2Var);
        y yVar3 = s.O5;
        f67720g = new org.bouncycastle.asn1.x509.b(yVar3, d2Var);
        y yVar4 = d.f96610p;
        f67721h = new org.bouncycastle.asn1.x509.b(yVar4, d2Var);
        y yVar5 = d.f96612r;
        f67722i = new org.bouncycastle.asn1.x509.b(yVar5, d2Var);
        HashMap hashMap = new HashMap();
        f67723j = hashMap;
        hashMap.put(yVar, j.g(20));
        hashMap.put(yVar2, j.g(32));
        hashMap.put(yVar3, j.g(64));
        hashMap.put(s.K5, j.g(28));
        hashMap.put(s.N5, j.g(48));
        hashMap.put(d.f96609o, j.g(28));
        hashMap.put(yVar4, j.g(32));
        hashMap.put(d.f96611q, j.g(48));
        hashMap.put(yVar5, j.g(64));
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96025c, j.g(32));
        hashMap.put(vn.a.f98436e, j.g(32));
        hashMap.put(vn.a.f98437f, j.g(64));
        hashMap.put(org.bouncycastle.asn1.gm.b.f96379c0, j.g(32));
    }

    private i(b bVar) {
        super(s.f96867z5);
        this.f67724b = bVar.f67727a;
        org.bouncycastle.asn1.x509.b b10 = bVar.f67729c;
        this.f67726d = b10;
        this.f67725c = bVar.f67728b < 0 ? e(b10.J()) : bVar.f67728b;
    }

    static int e(y yVar) {
        Map map = f67723j;
        if (map.containsKey(yVar)) {
            return ((Integer) map.get(yVar)).intValue();
        }
        throw new IllegalStateException("no salt size for algorithm: " + yVar);
    }

    public int b() {
        return this.f67724b;
    }

    public org.bouncycastle.asn1.x509.b c() {
        return this.f67726d;
    }

    public int d() {
        return this.f67725c;
    }
}

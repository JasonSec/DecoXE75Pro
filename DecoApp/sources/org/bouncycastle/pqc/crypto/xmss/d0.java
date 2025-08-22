package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.j;

public final class d0 {

    /* renamed from: i  reason: collision with root package name */
    private static final Map<Integer, d0> f101950i;

    /* renamed from: a  reason: collision with root package name */
    private final c0 f101951a;

    /* renamed from: b  reason: collision with root package name */
    private final int f101952b;

    /* renamed from: c  reason: collision with root package name */
    private final int f101953c;

    /* renamed from: d  reason: collision with root package name */
    private final y f101954d;

    /* renamed from: e  reason: collision with root package name */
    private final int f101955e;

    /* renamed from: f  reason: collision with root package name */
    private final String f101956f;

    /* renamed from: g  reason: collision with root package name */
    private final int f101957g;

    /* renamed from: h  reason: collision with root package name */
    private final j f101958h;

    static {
        HashMap hashMap = new HashMap();
        Integer g10 = j.g(1);
        y yVar = d.f96586c;
        hashMap.put(g10, new d0(10, yVar));
        hashMap.put(j.g(2), new d0(16, yVar));
        hashMap.put(j.g(3), new d0(20, yVar));
        Integer g11 = j.g(4);
        y yVar2 = d.f96590e;
        hashMap.put(g11, new d0(10, yVar2));
        hashMap.put(j.g(5), new d0(16, yVar2));
        hashMap.put(j.g(6), new d0(20, yVar2));
        Integer g12 = j.g(7);
        y yVar3 = d.f96606m;
        hashMap.put(g12, new d0(10, yVar3));
        hashMap.put(j.g(8), new d0(16, yVar3));
        hashMap.put(j.g(9), new d0(20, yVar3));
        Integer g13 = j.g(10);
        y yVar4 = d.f96608n;
        hashMap.put(g13, new d0(10, yVar4));
        hashMap.put(j.g(11), new d0(16, yVar4));
        hashMap.put(j.g(12), new d0(20, yVar4));
        f101950i = Collections.unmodifiableMap(hashMap);
    }

    public d0(int i10, y yVar) {
        if (i10 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        } else if (yVar != null) {
            this.f101952b = i10;
            this.f101953c = a();
            String b10 = c.b(yVar);
            this.f101956f = b10;
            this.f101954d = yVar;
            j jVar = new j(yVar);
            this.f101958h = jVar;
            int f10 = jVar.f();
            this.f101957g = f10;
            int g10 = jVar.g();
            this.f101955e = g10;
            this.f101951a = b.c(b10, f10, g10, jVar.a(), i10);
        } else {
            throw new NullPointerException("digest == null");
        }
    }

    public d0(int i10, s sVar) {
        this(i10, c.c(sVar.b()));
    }

    private int a() {
        int i10 = 2;
        while (true) {
            int i11 = this.f101952b;
            if (i10 > i11) {
                throw new IllegalStateException("should never happen...");
            } else if ((i11 - i10) % 2 == 0) {
                return i10;
            } else {
                i10++;
            }
        }
    }

    public static d0 k(int i10) {
        return f101950i.get(j.g(i10));
    }

    public int b() {
        return this.f101952b;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f101953c;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f101958h.a();
    }

    /* access modifiers changed from: package-private */
    public c0 e() {
        return this.f101951a;
    }

    /* access modifiers changed from: package-private */
    public String f() {
        return this.f101956f;
    }

    public y g() {
        return this.f101954d;
    }

    public int h() {
        return this.f101957g;
    }

    /* access modifiers changed from: package-private */
    public h i() {
        return new h(this.f101958h);
    }

    /* access modifiers changed from: package-private */
    public int j() {
        return this.f101955e;
    }
}

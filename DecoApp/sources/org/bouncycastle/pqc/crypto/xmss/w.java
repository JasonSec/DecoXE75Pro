package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.j;

public final class w {

    /* renamed from: e  reason: collision with root package name */
    private static final Map<Integer, w> f102068e;

    /* renamed from: a  reason: collision with root package name */
    private final c0 f102069a;

    /* renamed from: b  reason: collision with root package name */
    private final d0 f102070b;

    /* renamed from: c  reason: collision with root package name */
    private final int f102071c;

    /* renamed from: d  reason: collision with root package name */
    private final int f102072d;

    static {
        HashMap hashMap = new HashMap();
        Integer g10 = j.g(1);
        y yVar = d.f96586c;
        hashMap.put(g10, new w(20, 2, yVar));
        hashMap.put(j.g(2), new w(20, 4, yVar));
        hashMap.put(j.g(3), new w(40, 2, yVar));
        hashMap.put(j.g(4), new w(40, 4, yVar));
        hashMap.put(j.g(5), new w(40, 8, yVar));
        hashMap.put(j.g(6), new w(60, 3, yVar));
        hashMap.put(j.g(7), new w(60, 6, yVar));
        hashMap.put(j.g(8), new w(60, 12, yVar));
        Integer g11 = j.g(9);
        y yVar2 = d.f96590e;
        hashMap.put(g11, new w(20, 2, yVar2));
        hashMap.put(j.g(10), new w(20, 4, yVar2));
        hashMap.put(j.g(11), new w(40, 2, yVar2));
        hashMap.put(j.g(12), new w(40, 4, yVar2));
        hashMap.put(j.g(13), new w(40, 8, yVar2));
        hashMap.put(j.g(14), new w(60, 3, yVar2));
        hashMap.put(j.g(15), new w(60, 6, yVar2));
        hashMap.put(j.g(16), new w(60, 12, yVar2));
        Integer g12 = j.g(17);
        y yVar3 = d.f96606m;
        hashMap.put(g12, new w(20, 2, yVar3));
        hashMap.put(j.g(18), new w(20, 4, yVar3));
        hashMap.put(j.g(19), new w(40, 2, yVar3));
        hashMap.put(j.g(20), new w(40, 4, yVar3));
        hashMap.put(j.g(21), new w(40, 8, yVar3));
        hashMap.put(j.g(22), new w(60, 3, yVar3));
        hashMap.put(j.g(23), new w(60, 6, yVar3));
        hashMap.put(j.g(24), new w(60, 12, yVar3));
        Integer g13 = j.g(25);
        y yVar4 = d.f96608n;
        hashMap.put(g13, new w(20, 2, yVar4));
        hashMap.put(j.g(26), new w(20, 4, yVar4));
        hashMap.put(j.g(27), new w(40, 2, yVar4));
        hashMap.put(j.g(28), new w(40, 4, yVar4));
        hashMap.put(j.g(29), new w(40, 8, yVar4));
        hashMap.put(j.g(30), new w(60, 3, yVar4));
        hashMap.put(j.g(31), new w(60, 6, yVar4));
        hashMap.put(j.g(32), new w(60, 12, yVar4));
        f102068e = Collections.unmodifiableMap(hashMap);
    }

    public w(int i10, int i11, y yVar) {
        this.f102071c = i10;
        this.f102072d = i11;
        this.f102070b = new d0(l(i10, i11), yVar);
        this.f102069a = a.c(e(), g(), i(), c(), a(), i11);
    }

    public w(int i10, int i11, s sVar) {
        this(i10, i11, c.c(sVar.b()));
    }

    public static w k(int i10) {
        return f102068e.get(j.g(i10));
    }

    private static int l(int i10, int i11) throws IllegalArgumentException {
        if (i10 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        } else if (i10 % i11 == 0) {
            int i12 = i10 / i11;
            if (i12 != 1) {
                return i12;
            }
            throw new IllegalArgumentException("height / layers must be greater than 1");
        } else {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
    }

    public int a() {
        return this.f102071c;
    }

    public int b() {
        return this.f102072d;
    }

    /* access modifiers changed from: protected */
    public int c() {
        return this.f102070b.d();
    }

    /* access modifiers changed from: protected */
    public c0 d() {
        return this.f102069a;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return this.f102070b.f();
    }

    public y f() {
        return this.f102070b.g();
    }

    public int g() {
        return this.f102070b.h();
    }

    /* access modifiers changed from: protected */
    public h h() {
        return this.f102070b.i();
    }

    /* access modifiers changed from: package-private */
    public int i() {
        return this.f102070b.j();
    }

    /* access modifiers changed from: protected */
    public d0 j() {
        return this.f102070b;
    }
}

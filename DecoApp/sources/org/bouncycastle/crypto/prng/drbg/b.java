package org.bouncycastle.crypto.prng.drbg;

import org.bouncycastle.math.ec.i;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final i f51220a;

    /* renamed from: b  reason: collision with root package name */
    private final i f51221b;

    /* renamed from: c  reason: collision with root package name */
    private final int f51222c;

    /* renamed from: d  reason: collision with root package name */
    private final int f51223d;

    public b(int i10, i iVar, i iVar2, int i11) {
        if (iVar.i().m(iVar2.i())) {
            this.f51222c = i10;
            this.f51220a = iVar;
            this.f51221b = iVar2;
            this.f51223d = i11;
            return;
        }
        throw new IllegalArgumentException("points need to be on the same curve");
    }

    private static int g(int i10) {
        int i11 = 0;
        while (true) {
            i10 >>= 1;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    public int a() {
        return this.f51223d;
    }

    public int b() {
        return ((this.f51220a.i().v() - (g(this.f51223d) + 13)) / 8) * 8;
    }

    public i c() {
        return this.f51220a;
    }

    public i d() {
        return this.f51221b;
    }

    public int e() {
        return this.f51222c;
    }

    public int f() {
        return this.f51220a.i().v();
    }
}

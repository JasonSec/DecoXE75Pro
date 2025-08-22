package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class a extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f99885r = c.f99918h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f99886s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f99887t = {new c(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected d f99888q = new d(this, (f) null, (f) null);

    /* renamed from: org.bouncycastle.math.ec.custom.sec.a$a  reason: collision with other inner class name */
    class C0666a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99889a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f99890b;

        C0666a(int i10, int[] iArr) {
            this.f99889a = i10;
            this.f99890b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return a.this.j(new c(iArr), new c(iArr2), a.f99887t);
        }

        public int a() {
            return this.f99889a;
        }

        public i b(int i10) {
            int[] j10 = vo.e.j();
            int[] j11 = vo.e.j();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99889a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 4; i14++) {
                    int i15 = j10[i14];
                    int[] iArr = this.f99890b;
                    j10[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    j11[i14] = j11[i14] ^ (iArr[(i11 + 4) + i14] & i13);
                }
                i11 += 8;
            }
            return d(j10, j11);
        }

        public i c(int i10) {
            int[] j10 = vo.e.j();
            int[] j11 = vo.e.j();
            int i11 = i10 * 4 * 2;
            for (int i12 = 0; i12 < 4; i12++) {
                int[] iArr = this.f99890b;
                j10[i12] = iArr[i11 + i12];
                j11[i12] = iArr[i11 + 4 + i12];
            }
            return d(j10, j11);
        }
    }

    public a() {
        super(f99885r);
        this.f100210b = n(new BigInteger(1, h.d("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f100211c = n(new BigInteger(1, h.d("E87579C11079F43DD824993C2CEE5ED3")));
        this.f100212d = new BigInteger(1, h.d("FFFFFFFE0000000075A30D1B9038A115"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] j10 = vo.e.j();
        b.l(secureRandom, j10);
        return new c(j10);
    }

    public f G(SecureRandom secureRandom) {
        int[] j10 = vo.e.j();
        b.m(secureRandom, j10);
        return new c(j10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f99885r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new a();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 4 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.e.f(((c) iVar.n()).f99919g, 0, iArr, i12);
            int i14 = i12 + 4;
            vo.e.f(((c) iVar.o()).f99919g, 0, iArr, i14);
            i12 = i14 + 4;
        }
        return new C0666a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new d(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new d(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    public int v() {
        return f99885r.bitLength();
    }

    public i w() {
        return this.f99888q;
    }
}

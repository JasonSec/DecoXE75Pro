package org.bouncycastle.math.ec.custom.djb;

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
    public static final BigInteger f99854r = c.f99868h;

    /* renamed from: s  reason: collision with root package name */
    private static final BigInteger f99855s;

    /* renamed from: t  reason: collision with root package name */
    private static final BigInteger f99856t = new BigInteger(1, h.d("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864"));

    /* renamed from: u  reason: collision with root package name */
    private static final int f99857u = 4;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public static final f[] f99858v;

    /* renamed from: q  reason: collision with root package name */
    protected d f99859q = new d(this, (f) null, (f) null);

    /* renamed from: org.bouncycastle.math.ec.custom.djb.a$a  reason: collision with other inner class name */
    class C0664a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99860a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f99861b;

        C0664a(int i10, int[] iArr) {
            this.f99860a = i10;
            this.f99861b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return a.this.j(new c(iArr), new c(iArr2), a.f99858v);
        }

        public int a() {
            return this.f99860a;
        }

        public i b(int i10) {
            int[] l10 = vo.i.l();
            int[] l11 = vo.i.l();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99860a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = l10[i14];
                    int[] iArr = this.f99861b;
                    l10[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    l11[i14] = l11[i14] ^ (iArr[(i11 + 8) + i14] & i13);
                }
                i11 += 16;
            }
            return d(l10, l11);
        }

        public i c(int i10) {
            int[] l10 = vo.i.l();
            int[] l11 = vo.i.l();
            int i11 = i10 * 8 * 2;
            for (int i12 = 0; i12 < 8; i12++) {
                int[] iArr = this.f99861b;
                l10[i12] = iArr[i11 + i12];
                l11[i12] = iArr[i11 + 8 + i12];
            }
            return d(l10, l11);
        }
    }

    static {
        BigInteger bigInteger = new BigInteger(1, h.d("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144"));
        f99855s = bigInteger;
        f99858v = new f[]{new c(d.f100195b), new c(bigInteger)};
    }

    public a() {
        super(f99854r);
        this.f100210b = n(f99855s);
        this.f100211c = n(f99856t);
        this.f100212d = new BigInteger(1, h.d("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.f100213e = BigInteger.valueOf(8);
        this.f100214f = 4;
    }

    public f F(SecureRandom secureRandom) {
        int[] l10 = vo.i.l();
        b.m(secureRandom, l10);
        return new c(l10);
    }

    public f G(SecureRandom secureRandom) {
        int[] l10 = vo.i.l();
        b.n(secureRandom, l10);
        return new c(l10);
    }

    public boolean H(int i10) {
        return i10 == 4;
    }

    public BigInteger M() {
        return f99854r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new a();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 8 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.i.h(((c) iVar.n()).f99870g, 0, iArr, i12);
            int i14 = i12 + 8;
            vo.i.h(((c) iVar.o()).f99870g, 0, iArr, i14);
            i12 = i14 + 8;
        }
        return new C0664a(i11, iArr);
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
        return f99854r.bitLength();
    }

    public i w() {
        return this.f99859q;
    }
}

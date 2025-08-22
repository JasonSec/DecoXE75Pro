package org.bouncycastle.math.ec.custom.gm;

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
    public static final BigInteger f99871r = c.f99883h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f99872s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f99873t = {new c(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected d f99874q = new d(this, (f) null, (f) null);

    /* renamed from: org.bouncycastle.math.ec.custom.gm.a$a  reason: collision with other inner class name */
    class C0665a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99875a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f99876b;

        C0665a(int i10, int[] iArr) {
            this.f99875a = i10;
            this.f99876b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return a.this.j(new c(iArr), new c(iArr2), a.f99873t);
        }

        public int a() {
            return this.f99875a;
        }

        public i b(int i10) {
            int[] l10 = vo.i.l();
            int[] l11 = vo.i.l();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99875a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = l10[i14];
                    int[] iArr = this.f99876b;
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
                int[] iArr = this.f99876b;
                l10[i12] = iArr[i11 + i12];
                l11[i12] = iArr[i11 + 8 + i12];
            }
            return d(l10, l11);
        }
    }

    public a() {
        super(f99871r);
        this.f100210b = n(new BigInteger(1, h.d("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.f100211c = n(new BigInteger(1, h.d("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.f100212d = new BigInteger(1, h.d("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] l10 = vo.i.l();
        b.l(secureRandom, l10);
        return new c(l10);
    }

    public f G(SecureRandom secureRandom) {
        int[] l10 = vo.i.l();
        b.m(secureRandom, l10);
        return new c(l10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f99871r;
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
            vo.i.h(((c) iVar.n()).f99884g, 0, iArr, i12);
            int i14 = i12 + 8;
            vo.i.h(((c) iVar.o()).f99884g, 0, iArr, i14);
            i12 = i14 + 8;
        }
        return new C0665a(i11, iArr);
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
        return f99871r.bitLength();
    }

    public i w() {
        return this.f99874q;
    }
}

package com.tplink.security.spake2p.cipher.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class a extends e.c {

    /* renamed from: s  reason: collision with root package name */
    private static final BigInteger f57474s = new BigInteger(1, h.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* renamed from: t  reason: collision with root package name */
    private static final BigInteger f57475t = BigInteger.ONE;

    /* renamed from: u  reason: collision with root package name */
    private static final BigInteger f57476u = new BigInteger("-39081");

    /* renamed from: v  reason: collision with root package name */
    private static final BigInteger f57477v = new BigInteger(1, h.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7CCA23E9C44EDB49AED63690216CC2728DC58F552378C292AB5844F3"));

    /* renamed from: w  reason: collision with root package name */
    private static final BigInteger f57478w = BigInteger.valueOf(4);

    /* renamed from: x  reason: collision with root package name */
    private static final int f57479x = 2;

    /* renamed from: q  reason: collision with root package name */
    protected final i f57480q = new c(this, (f) null, (f) null);

    /* renamed from: r  reason: collision with root package name */
    private BigInteger f57481r;

    /* renamed from: com.tplink.security.spake2p.cipher.ec.a$a  reason: collision with other inner class name */
    class C0461a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f57482a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i[] f57483b;

        C0461a(int i10, i[] iVarArr) {
            this.f57482a = i10;
            this.f57483b = iVarArr;
        }

        public int a() {
            return this.f57482a;
        }

        public i b(int i10) {
            return this.f57483b[i10];
        }

        public i c(int i10) {
            return this.f57483b[i10];
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a() {
        /*
            r2 = this;
            java.math.BigInteger r0 = f57474s
            r2.<init>(r0)
            java.math.BigInteger r0 = com.tplink.security.spake2p.cipher.ec.b.w(r0)
            r2.f57481r = r0
            com.tplink.security.spake2p.cipher.ec.c r0 = new com.tplink.security.spake2p.cipher.ec.c
            r1 = 0
            r0.<init>(r2, r1, r1)
            r2.f57480q = r0
            java.math.BigInteger r0 = f57475t
            org.bouncycastle.math.ec.f r0 = r2.n(r0)
            r2.f100210b = r0
            java.math.BigInteger r0 = f57476u
            org.bouncycastle.math.ec.f r0 = r2.n(r0)
            r2.f100211c = r0
            java.math.BigInteger r0 = f57477v
            r2.f100212d = r0
            java.math.BigInteger r0 = f57478w
            r2.f100213e = r0
            r0 = 2
            r2.f100214f = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.security.spake2p.cipher.ec.a.<init>():void");
    }

    public f F(SecureRandom secureRandom) {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        do {
            bigInteger2 = f57474s;
            bigInteger = new BigInteger(bigInteger2.bitLength(), secureRandom);
        } while (bigInteger.compareTo(bigInteger2) >= 0);
        return n(bigInteger);
    }

    public f G(SecureRandom secureRandom) {
        BigInteger bigInteger;
        do {
            bigInteger = new BigInteger(252, secureRandom);
        } while (bigInteger.signum() == 0);
        return n(bigInteger);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new a();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        i[] iVarArr2 = new i[i11];
        System.arraycopy(iVarArr, i10, iVarArr2, 0, i11);
        return new C0461a(i11, iVarArr2);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new c(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new c(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new b(f57474s, this.f57481r, bigInteger);
    }

    public BigInteger r() {
        return f57478w;
    }

    public int v() {
        return f57474s.bitLength();
    }

    public i w() {
        return this.f57480q;
    }

    public BigInteger y() {
        return f57477v;
    }
}

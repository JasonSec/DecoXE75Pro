package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Random;
import org.bouncycastle.util.j;

public abstract class f implements d {

    public static abstract class a extends f {
        public f w() {
            int g10 = g();
            if ((g10 & 1) != 0) {
                int i10 = (g10 + 1) >>> 1;
                int a10 = 31 - j.a(i10);
                f fVar = this;
                int i11 = 1;
                while (a10 > 0) {
                    fVar = fVar.s(i11 << 1).a(fVar);
                    a10--;
                    i11 = i10 >>> a10;
                    if ((i11 & 1) != 0) {
                        fVar = fVar.s(2).a(this);
                    }
                }
                return fVar;
            }
            throw new IllegalStateException("Half-trace only defined for odd m");
        }

        public boolean x() {
            return false;
        }

        public int y() {
            int g10 = g();
            int a10 = 31 - j.a(g10);
            f fVar = this;
            int i10 = 1;
            while (a10 > 0) {
                fVar = fVar.s(i10).a(fVar);
                a10--;
                i10 = g10 >>> a10;
                if ((i10 & 1) != 0) {
                    fVar = fVar.p().a(this);
                }
            }
            if (fVar.j()) {
                return 0;
            }
            if (fVar.i()) {
                return 1;
            }
            throw new IllegalStateException("Internal error in trace calculation");
        }
    }

    public static abstract class b extends f {
    }

    public static class c extends a {

        /* renamed from: k  reason: collision with root package name */
        public static final int f100265k = 1;

        /* renamed from: l  reason: collision with root package name */
        public static final int f100266l = 2;

        /* renamed from: m  reason: collision with root package name */
        public static final int f100267m = 3;

        /* renamed from: g  reason: collision with root package name */
        private int f100268g;

        /* renamed from: h  reason: collision with root package name */
        private int f100269h;

        /* renamed from: i  reason: collision with root package name */
        private int[] f100270i;

        /* renamed from: j  reason: collision with root package name */
        o f100271j;

        c(int i10, int i11, int i12, int i13, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i10) {
                throw new IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i12 == 0 && i13 == 0) {
                this.f100268g = 2;
                this.f100270i = new int[]{i11};
            } else if (i12 >= i13) {
                throw new IllegalArgumentException("k2 must be smaller than k3");
            } else if (i12 > 0) {
                this.f100268g = 3;
                this.f100270i = new int[]{i11, i12, i13};
            } else {
                throw new IllegalArgumentException("k2 must be larger than 0");
            }
            this.f100269h = i10;
            this.f100271j = new o(bigInteger);
        }

        c(int i10, int[] iArr, o oVar) {
            this.f100269h = i10;
            this.f100268g = iArr.length == 1 ? 2 : 3;
            this.f100270i = iArr;
            this.f100271j = oVar;
        }

        public int A() {
            int[] iArr = this.f100270i;
            if (iArr.length >= 2) {
                return iArr[1];
            }
            return 0;
        }

        public int B() {
            int[] iArr = this.f100270i;
            if (iArr.length >= 3) {
                return iArr[2];
            }
            return 0;
        }

        public int C() {
            return this.f100269h;
        }

        public int D() {
            return this.f100268g;
        }

        public f a(f fVar) {
            o oVar = (o) this.f100271j.clone();
            oVar.g(((c) fVar).f100271j, 0);
            return new c(this.f100269h, this.f100270i, oVar);
        }

        public f b() {
            return new c(this.f100269h, this.f100270i, this.f100271j.e());
        }

        public int c() {
            return this.f100271j.l();
        }

        public f d(f fVar) {
            return k(fVar.h());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f100269h == cVar.f100269h && this.f100268g == cVar.f100268g && org.bouncycastle.util.a.i(this.f100270i, cVar.f100270i) && this.f100271j.equals(cVar.f100271j);
        }

        public String f() {
            return "F2m";
        }

        public int g() {
            return this.f100269h;
        }

        public f h() {
            int i10 = this.f100269h;
            int[] iArr = this.f100270i;
            return new c(i10, iArr, this.f100271j.K(i10, iArr));
        }

        public int hashCode() {
            return (this.f100271j.hashCode() ^ this.f100269h) ^ org.bouncycastle.util.a.v0(this.f100270i);
        }

        public boolean i() {
            return this.f100271j.I();
        }

        public boolean j() {
            return this.f100271j.J();
        }

        public f k(f fVar) {
            int i10 = this.f100269h;
            int[] iArr = this.f100270i;
            return new c(i10, iArr, this.f100271j.L(((c) fVar).f100271j, i10, iArr));
        }

        public f l(f fVar, f fVar2, f fVar3) {
            return m(fVar, fVar2, fVar3);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: org.bouncycastle.math.ec.o} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public org.bouncycastle.math.ec.f m(org.bouncycastle.math.ec.f r5, org.bouncycastle.math.ec.f r6, org.bouncycastle.math.ec.f r7) {
            /*
                r4 = this;
                org.bouncycastle.math.ec.o r0 = r4.f100271j
                org.bouncycastle.math.ec.f$c r5 = (org.bouncycastle.math.ec.f.c) r5
                org.bouncycastle.math.ec.o r5 = r5.f100271j
                org.bouncycastle.math.ec.f$c r6 = (org.bouncycastle.math.ec.f.c) r6
                org.bouncycastle.math.ec.o r6 = r6.f100271j
                org.bouncycastle.math.ec.f$c r7 = (org.bouncycastle.math.ec.f.c) r7
                org.bouncycastle.math.ec.o r7 = r7.f100271j
                int r1 = r4.f100269h
                int[] r2 = r4.f100270i
                org.bouncycastle.math.ec.o r1 = r0.R(r5, r1, r2)
                int r2 = r4.f100269h
                int[] r3 = r4.f100270i
                org.bouncycastle.math.ec.o r6 = r6.R(r7, r2, r3)
                if (r1 == r0) goto L_0x0022
                if (r1 != r5) goto L_0x0029
            L_0x0022:
                java.lang.Object r5 = r1.clone()
                r1 = r5
                org.bouncycastle.math.ec.o r1 = (org.bouncycastle.math.ec.o) r1
            L_0x0029:
                r5 = 0
                r1.g(r6, r5)
                int r5 = r4.f100269h
                int[] r6 = r4.f100270i
                r1.T(r5, r6)
                org.bouncycastle.math.ec.f$c r5 = new org.bouncycastle.math.ec.f$c
                int r6 = r4.f100269h
                int[] r7 = r4.f100270i
                r5.<init>(r6, r7, r1)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.f.c.m(org.bouncycastle.math.ec.f, org.bouncycastle.math.ec.f, org.bouncycastle.math.ec.f):org.bouncycastle.math.ec.f");
        }

        public f n() {
            return this;
        }

        public f o() {
            return (this.f100271j.J() || this.f100271j.I()) ? this : s(this.f100269h - 1);
        }

        public f p() {
            int i10 = this.f100269h;
            int[] iArr = this.f100270i;
            return new c(i10, iArr, this.f100271j.P(i10, iArr));
        }

        public f q(f fVar, f fVar2) {
            return r(fVar, fVar2);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: org.bouncycastle.math.ec.o} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public org.bouncycastle.math.ec.f r(org.bouncycastle.math.ec.f r5, org.bouncycastle.math.ec.f r6) {
            /*
                r4 = this;
                org.bouncycastle.math.ec.o r0 = r4.f100271j
                org.bouncycastle.math.ec.f$c r5 = (org.bouncycastle.math.ec.f.c) r5
                org.bouncycastle.math.ec.o r5 = r5.f100271j
                org.bouncycastle.math.ec.f$c r6 = (org.bouncycastle.math.ec.f.c) r6
                org.bouncycastle.math.ec.o r6 = r6.f100271j
                int r1 = r4.f100269h
                int[] r2 = r4.f100270i
                org.bouncycastle.math.ec.o r1 = r0.g0(r1, r2)
                int r2 = r4.f100269h
                int[] r3 = r4.f100270i
                org.bouncycastle.math.ec.o r5 = r5.R(r6, r2, r3)
                if (r1 != r0) goto L_0x0023
                java.lang.Object r6 = r1.clone()
                r1 = r6
                org.bouncycastle.math.ec.o r1 = (org.bouncycastle.math.ec.o) r1
            L_0x0023:
                r6 = 0
                r1.g(r5, r6)
                int r5 = r4.f100269h
                int[] r6 = r4.f100270i
                r1.T(r5, r6)
                org.bouncycastle.math.ec.f$c r5 = new org.bouncycastle.math.ec.f$c
                int r6 = r4.f100269h
                int[] r0 = r4.f100270i
                r5.<init>(r6, r0, r1)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.f.c.r(org.bouncycastle.math.ec.f, org.bouncycastle.math.ec.f):org.bouncycastle.math.ec.f");
        }

        public f s(int i10) {
            if (i10 < 1) {
                return this;
            }
            int i11 = this.f100269h;
            int[] iArr = this.f100270i;
            return new c(i11, iArr, this.f100271j.Q(i10, i11, iArr));
        }

        public f t(f fVar) {
            return a(fVar);
        }

        public boolean u() {
            return this.f100271j.j0();
        }

        public BigInteger v() {
            return this.f100271j.k0();
        }

        public int z() {
            return this.f100270i[0];
        }
    }

    public static class d extends b {

        /* renamed from: g  reason: collision with root package name */
        BigInteger f100272g;

        /* renamed from: h  reason: collision with root package name */
        BigInteger f100273h;

        /* renamed from: i  reason: collision with root package name */
        BigInteger f100274i;

        d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                throw new IllegalArgumentException("x value invalid in Fp field element");
            }
            this.f100272g = bigInteger;
            this.f100273h = bigInteger2;
            this.f100274i = bigInteger3;
        }

        static BigInteger w(BigInteger bigInteger) {
            int bitLength = bigInteger.bitLength();
            if (bitLength < 96 || bigInteger.shiftRight(bitLength - 64).longValue() != -1) {
                return null;
            }
            return d.f100195b.shiftLeft(bitLength).subtract(bigInteger);
        }

        private f x(f fVar) {
            if (fVar.p().equals(this)) {
                return fVar;
            }
            return null;
        }

        private BigInteger[] z(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int bitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigInteger4 = d.f100195b;
            BigInteger bigInteger5 = bigInteger;
            BigInteger bigInteger6 = bigInteger4;
            BigInteger bigInteger7 = d.f100196c;
            BigInteger bigInteger8 = bigInteger6;
            for (int i10 = bitLength - 1; i10 >= lowestSetBit + 1; i10--) {
                bigInteger4 = F(bigInteger4, bigInteger8);
                if (bigInteger3.testBit(i10)) {
                    bigInteger8 = F(bigInteger4, bigInteger2);
                    bigInteger6 = F(bigInteger6, bigInteger5);
                    bigInteger7 = G(bigInteger5.multiply(bigInteger7).subtract(bigInteger.multiply(bigInteger4)));
                    bigInteger5 = G(bigInteger5.multiply(bigInteger5).subtract(bigInteger8.shiftLeft(1)));
                } else {
                    BigInteger G = G(bigInteger6.multiply(bigInteger7).subtract(bigInteger4));
                    BigInteger G2 = G(bigInteger5.multiply(bigInteger7).subtract(bigInteger.multiply(bigInteger4)));
                    bigInteger7 = G(bigInteger7.multiply(bigInteger7).subtract(bigInteger4.shiftLeft(1)));
                    bigInteger5 = G2;
                    bigInteger6 = G;
                    bigInteger8 = bigInteger4;
                }
            }
            BigInteger F = F(bigInteger4, bigInteger8);
            BigInteger F2 = F(F, bigInteger2);
            BigInteger G3 = G(bigInteger6.multiply(bigInteger7).subtract(F));
            BigInteger G4 = G(bigInteger5.multiply(bigInteger7).subtract(bigInteger.multiply(F)));
            BigInteger F3 = F(F, F2);
            for (int i11 = 1; i11 <= lowestSetBit; i11++) {
                G3 = F(G3, G4);
                G4 = G(G4.multiply(G4).subtract(F3.shiftLeft(1)));
                F3 = F(F3, F3);
            }
            return new BigInteger[]{G3, G4};
        }

        /* access modifiers changed from: protected */
        public BigInteger A(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger add = bigInteger.add(bigInteger2);
            return add.compareTo(this.f100272g) >= 0 ? add.subtract(this.f100272g) : add;
        }

        /* access modifiers changed from: protected */
        public BigInteger B(BigInteger bigInteger) {
            BigInteger shiftLeft = bigInteger.shiftLeft(1);
            return shiftLeft.compareTo(this.f100272g) >= 0 ? shiftLeft.subtract(this.f100272g) : shiftLeft;
        }

        /* access modifiers changed from: protected */
        public BigInteger C(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f100272g.add(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        /* access modifiers changed from: protected */
        public BigInteger D(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f100272g.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        /* access modifiers changed from: protected */
        public BigInteger E(BigInteger bigInteger) {
            return org.bouncycastle.util.b.n(this.f100272g, bigInteger);
        }

        /* access modifiers changed from: protected */
        public BigInteger F(BigInteger bigInteger, BigInteger bigInteger2) {
            return G(bigInteger.multiply(bigInteger2));
        }

        /* access modifiers changed from: protected */
        public BigInteger G(BigInteger bigInteger) {
            if (this.f100273h == null) {
                return bigInteger.mod(this.f100272g);
            }
            boolean z10 = bigInteger.signum() < 0;
            if (z10) {
                bigInteger = bigInteger.abs();
            }
            int bitLength = this.f100272g.bitLength();
            boolean equals = this.f100273h.equals(d.f100195b);
            while (bigInteger.bitLength() > bitLength + 1) {
                BigInteger shiftRight = bigInteger.shiftRight(bitLength);
                BigInteger subtract = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
                if (!equals) {
                    shiftRight = shiftRight.multiply(this.f100273h);
                }
                bigInteger = shiftRight.add(subtract);
            }
            while (bigInteger.compareTo(this.f100272g) >= 0) {
                bigInteger = bigInteger.subtract(this.f100272g);
            }
            return (!z10 || bigInteger.signum() == 0) ? bigInteger : this.f100272g.subtract(bigInteger);
        }

        /* access modifiers changed from: protected */
        public BigInteger H(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger subtract = bigInteger.subtract(bigInteger2);
            return subtract.signum() < 0 ? subtract.add(this.f100272g) : subtract;
        }

        public f a(f fVar) {
            return new d(this.f100272g, this.f100273h, A(this.f100274i, fVar.v()));
        }

        public f b() {
            BigInteger add = this.f100274i.add(d.f100195b);
            if (add.compareTo(this.f100272g) == 0) {
                add = d.f100194a;
            }
            return new d(this.f100272g, this.f100273h, add);
        }

        public f d(f fVar) {
            return new d(this.f100272g, this.f100273h, F(this.f100274i, E(fVar.v())));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f100272g.equals(dVar.f100272g) && this.f100274i.equals(dVar.f100274i);
        }

        public String f() {
            return "Fp";
        }

        public int g() {
            return this.f100272g.bitLength();
        }

        public f h() {
            return new d(this.f100272g, this.f100273h, E(this.f100274i));
        }

        public int hashCode() {
            return this.f100272g.hashCode() ^ this.f100274i.hashCode();
        }

        public f k(f fVar) {
            return new d(this.f100272g, this.f100273h, F(this.f100274i, fVar.v()));
        }

        public f l(f fVar, f fVar2, f fVar3) {
            BigInteger bigInteger = this.f100274i;
            BigInteger v10 = fVar.v();
            BigInteger v11 = fVar2.v();
            BigInteger v12 = fVar3.v();
            return new d(this.f100272g, this.f100273h, G(bigInteger.multiply(v10).subtract(v11.multiply(v12))));
        }

        public f m(f fVar, f fVar2, f fVar3) {
            BigInteger bigInteger = this.f100274i;
            BigInteger v10 = fVar.v();
            BigInteger v11 = fVar2.v();
            BigInteger v12 = fVar3.v();
            return new d(this.f100272g, this.f100273h, G(bigInteger.multiply(v10).add(v11.multiply(v12))));
        }

        public f n() {
            if (this.f100274i.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f100272g;
            return new d(bigInteger, this.f100273h, bigInteger.subtract(this.f100274i));
        }

        public f o() {
            if (j() || i()) {
                return this;
            }
            if (!this.f100272g.testBit(0)) {
                throw new RuntimeException("not done yet");
            } else if (this.f100272g.testBit(1)) {
                BigInteger add = this.f100272g.shiftRight(2).add(d.f100195b);
                BigInteger bigInteger = this.f100272g;
                return x(new d(bigInteger, this.f100273h, this.f100274i.modPow(add, bigInteger)));
            } else if (this.f100272g.testBit(2)) {
                BigInteger modPow = this.f100274i.modPow(this.f100272g.shiftRight(3), this.f100272g);
                BigInteger F = F(modPow, this.f100274i);
                if (F(F, modPow).equals(d.f100195b)) {
                    return x(new d(this.f100272g, this.f100273h, F));
                }
                return x(new d(this.f100272g, this.f100273h, F(F, d.f100196c.modPow(this.f100272g.shiftRight(2), this.f100272g))));
            } else {
                BigInteger shiftRight = this.f100272g.shiftRight(1);
                BigInteger modPow2 = this.f100274i.modPow(shiftRight, this.f100272g);
                BigInteger bigInteger2 = d.f100195b;
                if (!modPow2.equals(bigInteger2)) {
                    return null;
                }
                BigInteger bigInteger3 = this.f100274i;
                BigInteger B = B(B(bigInteger3));
                BigInteger add2 = shiftRight.add(bigInteger2);
                BigInteger subtract = this.f100272g.subtract(bigInteger2);
                Random random = new Random();
                while (true) {
                    BigInteger bigInteger4 = new BigInteger(this.f100272g.bitLength(), random);
                    if (bigInteger4.compareTo(this.f100272g) < 0 && G(bigInteger4.multiply(bigInteger4).subtract(B)).modPow(shiftRight, this.f100272g).equals(subtract)) {
                        BigInteger[] z10 = z(bigInteger4, bigInteger3, add2);
                        BigInteger bigInteger5 = z10[0];
                        BigInteger bigInteger6 = z10[1];
                        if (F(bigInteger6, bigInteger6).equals(B)) {
                            return new d(this.f100272g, this.f100273h, D(bigInteger6));
                        }
                        if (!bigInteger5.equals(d.f100195b) && !bigInteger5.equals(subtract)) {
                            return null;
                        }
                    }
                }
            }
        }

        public f p() {
            BigInteger bigInteger = this.f100272g;
            BigInteger bigInteger2 = this.f100273h;
            BigInteger bigInteger3 = this.f100274i;
            return new d(bigInteger, bigInteger2, F(bigInteger3, bigInteger3));
        }

        public f q(f fVar, f fVar2) {
            BigInteger bigInteger = this.f100274i;
            BigInteger v10 = fVar.v();
            BigInteger v11 = fVar2.v();
            return new d(this.f100272g, this.f100273h, G(bigInteger.multiply(bigInteger).subtract(v10.multiply(v11))));
        }

        public f r(f fVar, f fVar2) {
            BigInteger bigInteger = this.f100274i;
            BigInteger v10 = fVar.v();
            BigInteger v11 = fVar2.v();
            return new d(this.f100272g, this.f100273h, G(bigInteger.multiply(bigInteger).add(v10.multiply(v11))));
        }

        public f t(f fVar) {
            return new d(this.f100272g, this.f100273h, H(this.f100274i, fVar.v()));
        }

        public BigInteger v() {
            return this.f100274i;
        }

        public BigInteger y() {
            return this.f100272g;
        }
    }

    public abstract f a(f fVar);

    public abstract f b();

    public int c() {
        return v().bitLength();
    }

    public abstract f d(f fVar);

    public byte[] e() {
        return org.bouncycastle.util.b.b((g() + 7) / 8, v());
    }

    public abstract String f();

    public abstract int g();

    public abstract f h();

    public boolean i() {
        return c() == 1;
    }

    public boolean j() {
        return v().signum() == 0;
    }

    public abstract f k(f fVar);

    public f l(f fVar, f fVar2, f fVar3) {
        return k(fVar).t(fVar2.k(fVar3));
    }

    public f m(f fVar, f fVar2, f fVar3) {
        return k(fVar).a(fVar2.k(fVar3));
    }

    public abstract f n();

    public abstract f o();

    public abstract f p();

    public f q(f fVar, f fVar2) {
        return p().t(fVar.k(fVar2));
    }

    public f r(f fVar, f fVar2) {
        return p().a(fVar.k(fVar2));
    }

    public f s(int i10) {
        f fVar = this;
        for (int i11 = 0; i11 < i10; i11++) {
            fVar = fVar.p();
        }
        return fVar;
    }

    public abstract f t(f fVar);

    public String toString() {
        return v().toString(16);
    }

    public boolean u() {
        return v().testBit(0);
    }

    public abstract BigInteger v();
}

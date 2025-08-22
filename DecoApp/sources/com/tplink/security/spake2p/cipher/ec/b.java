package com.tplink.security.spake2p.cipher.ec;

import java.math.BigInteger;
import java.util.Random;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.f;

public class b extends f.b {

    /* renamed from: g  reason: collision with root package name */
    BigInteger f57485g;

    /* renamed from: h  reason: collision with root package name */
    BigInteger f57486h;

    /* renamed from: i  reason: collision with root package name */
    BigInteger f57487i;

    public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f57485g = bigInteger;
        this.f57486h = bigInteger2;
        this.f57487i = bigInteger3;
    }

    public static BigInteger w(BigInteger bigInteger) {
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
        return add.compareTo(this.f57485g) >= 0 ? add.subtract(this.f57485g) : add;
    }

    /* access modifiers changed from: protected */
    public BigInteger B(BigInteger bigInteger) {
        BigInteger shiftLeft = bigInteger.shiftLeft(1);
        return shiftLeft.compareTo(this.f57485g) >= 0 ? shiftLeft.subtract(this.f57485g) : shiftLeft;
    }

    /* access modifiers changed from: protected */
    public BigInteger C(BigInteger bigInteger) {
        if (bigInteger.testBit(0)) {
            bigInteger = this.f57485g.add(bigInteger);
        }
        return bigInteger.shiftRight(1);
    }

    /* access modifiers changed from: protected */
    public BigInteger D(BigInteger bigInteger) {
        if (bigInteger.testBit(0)) {
            bigInteger = this.f57485g.subtract(bigInteger);
        }
        return bigInteger.shiftRight(1);
    }

    /* access modifiers changed from: protected */
    public BigInteger E(BigInteger bigInteger) {
        return org.bouncycastle.util.b.n(this.f57485g, bigInteger);
    }

    /* access modifiers changed from: protected */
    public BigInteger F(BigInteger bigInteger, BigInteger bigInteger2) {
        return G(bigInteger.multiply(bigInteger2));
    }

    /* access modifiers changed from: protected */
    public BigInteger G(BigInteger bigInteger) {
        if (this.f57486h == null) {
            return bigInteger.mod(this.f57485g);
        }
        boolean z10 = bigInteger.signum() < 0;
        if (z10) {
            bigInteger = bigInteger.abs();
        }
        int bitLength = this.f57485g.bitLength();
        boolean equals = this.f57486h.equals(d.f100195b);
        while (bigInteger.bitLength() > bitLength + 1) {
            BigInteger shiftRight = bigInteger.shiftRight(bitLength);
            BigInteger subtract = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
            if (!equals) {
                shiftRight = shiftRight.multiply(this.f57486h);
            }
            bigInteger = shiftRight.add(subtract);
        }
        while (bigInteger.compareTo(this.f57485g) >= 0) {
            bigInteger = bigInteger.subtract(this.f57485g);
        }
        return (!z10 || bigInteger.signum() == 0) ? bigInteger : this.f57485g.subtract(bigInteger);
    }

    /* access modifiers changed from: protected */
    public BigInteger H(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger subtract = bigInteger.subtract(bigInteger2);
        return subtract.signum() < 0 ? subtract.add(this.f57485g) : subtract;
    }

    public f a(f fVar) {
        return new b(this.f57485g, this.f57486h, A(this.f57487i, fVar.v()));
    }

    public f b() {
        BigInteger add = this.f57487i.add(d.f100195b);
        if (add.compareTo(this.f57485g) == 0) {
            add = d.f100194a;
        }
        return new b(this.f57485g, this.f57486h, add);
    }

    public f d(f fVar) {
        return new b(this.f57485g, this.f57486h, F(this.f57487i, E(fVar.v())));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f57485g.equals(bVar.f57485g) && this.f57487i.equals(bVar.f57487i);
    }

    public String f() {
        return "Ed448FieldElement";
    }

    public int g() {
        return this.f57485g.bitLength();
    }

    public f h() {
        return new b(this.f57485g, this.f57486h, E(this.f57487i));
    }

    public int hashCode() {
        return this.f57485g.hashCode() ^ this.f57487i.hashCode();
    }

    public f k(f fVar) {
        return new b(this.f57485g, this.f57486h, F(this.f57487i, fVar.v()));
    }

    public f l(f fVar, f fVar2, f fVar3) {
        BigInteger bigInteger = this.f57487i;
        BigInteger v10 = fVar.v();
        BigInteger v11 = fVar2.v();
        BigInteger v12 = fVar3.v();
        return new b(this.f57485g, this.f57486h, G(bigInteger.multiply(v10).subtract(v11.multiply(v12))));
    }

    public f m(f fVar, f fVar2, f fVar3) {
        BigInteger bigInteger = this.f57487i;
        BigInteger v10 = fVar.v();
        BigInteger v11 = fVar2.v();
        BigInteger v12 = fVar3.v();
        return new b(this.f57485g, this.f57486h, G(bigInteger.multiply(v10).add(v11.multiply(v12))));
    }

    public f n() {
        if (this.f57487i.signum() == 0) {
            return this;
        }
        BigInteger bigInteger = this.f57485g;
        return new b(bigInteger, this.f57486h, bigInteger.subtract(this.f57487i));
    }

    public f o() {
        if (j() || i()) {
            return this;
        }
        if (!this.f57485g.testBit(0)) {
            throw new RuntimeException("not done yet");
        } else if (this.f57485g.testBit(1)) {
            BigInteger add = this.f57485g.shiftRight(2).add(d.f100195b);
            BigInteger bigInteger = this.f57485g;
            return x(new b(bigInteger, this.f57486h, this.f57487i.modPow(add, bigInteger)));
        } else if (this.f57485g.testBit(2)) {
            BigInteger modPow = this.f57487i.modPow(this.f57485g.shiftRight(3), this.f57485g);
            BigInteger F = F(modPow, this.f57487i);
            if (F(F, modPow).equals(d.f100195b)) {
                return x(new b(this.f57485g, this.f57486h, F));
            }
            return x(new b(this.f57485g, this.f57486h, F(F, d.f100196c.modPow(this.f57485g.shiftRight(2), this.f57485g))));
        } else {
            BigInteger shiftRight = this.f57485g.shiftRight(1);
            BigInteger modPow2 = this.f57487i.modPow(shiftRight, this.f57485g);
            BigInteger bigInteger2 = d.f100195b;
            if (!modPow2.equals(bigInteger2)) {
                return null;
            }
            BigInteger bigInteger3 = this.f57487i;
            BigInteger B = B(B(bigInteger3));
            BigInteger add2 = shiftRight.add(bigInteger2);
            BigInteger subtract = this.f57485g.subtract(bigInteger2);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger4 = new BigInteger(this.f57485g.bitLength(), random);
                if (bigInteger4.compareTo(this.f57485g) < 0 && G(bigInteger4.multiply(bigInteger4).subtract(B)).modPow(shiftRight, this.f57485g).equals(subtract)) {
                    BigInteger[] z10 = z(bigInteger4, bigInteger3, add2);
                    BigInteger bigInteger5 = z10[0];
                    BigInteger bigInteger6 = z10[1];
                    if (F(bigInteger6, bigInteger6).equals(B)) {
                        return new b(this.f57485g, this.f57486h, D(bigInteger6));
                    }
                    if (!bigInteger5.equals(d.f100195b) && !bigInteger5.equals(subtract)) {
                        return null;
                    }
                }
            }
        }
    }

    public f p() {
        BigInteger bigInteger = this.f57485g;
        BigInteger bigInteger2 = this.f57486h;
        BigInteger bigInteger3 = this.f57487i;
        return new b(bigInteger, bigInteger2, F(bigInteger3, bigInteger3));
    }

    public f q(f fVar, f fVar2) {
        BigInteger bigInteger = this.f57487i;
        BigInteger v10 = fVar.v();
        BigInteger v11 = fVar2.v();
        return new b(this.f57485g, this.f57486h, G(bigInteger.multiply(bigInteger).subtract(v10.multiply(v11))));
    }

    public f r(f fVar, f fVar2) {
        BigInteger bigInteger = this.f57487i;
        BigInteger v10 = fVar.v();
        BigInteger v11 = fVar2.v();
        return new b(this.f57485g, this.f57486h, G(bigInteger.multiply(bigInteger).add(v10.multiply(v11))));
    }

    public f t(f fVar) {
        return new b(this.f57485g, this.f57486h, H(this.f57487i, fVar.v()));
    }

    public BigInteger v() {
        return this.f57487i;
    }

    public BigInteger y() {
        return this.f57485g;
    }
}

package org.bouncycastle.asn1.eac;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class i extends l {

    /* renamed from: j  reason: collision with root package name */
    private static final int f96230j = 1;

    /* renamed from: k  reason: collision with root package name */
    private static final int f96231k = 2;

    /* renamed from: l  reason: collision with root package name */
    private static final int f96232l = 4;

    /* renamed from: m  reason: collision with root package name */
    private static final int f96233m = 8;

    /* renamed from: n  reason: collision with root package name */
    private static final int f96234n = 16;

    /* renamed from: o  reason: collision with root package name */
    private static final int f96235o = 32;

    /* renamed from: p  reason: collision with root package name */
    private static final int f96236p = 64;

    /* renamed from: a  reason: collision with root package name */
    private y f96237a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f96238b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f96239c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f96240d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f96241e;

    /* renamed from: f  reason: collision with root package name */
    private BigInteger f96242f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f96243g;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f96244h;

    /* renamed from: i  reason: collision with root package name */
    private int f96245i;

    i(f0 f0Var) throws IllegalArgumentException {
        Enumeration d02 = f0Var.d0();
        this.f96237a = y.e0(d02.nextElement());
        this.f96245i = 0;
        while (d02.hasMoreElements()) {
            Object nextElement = d02.nextElement();
            if (nextElement instanceof n0) {
                n0 n0Var = (n0) nextElement;
                switch (n0Var.n()) {
                    case 1:
                        e0(n.K(n0Var).L());
                        break;
                    case 2:
                        c0(n.K(n0Var).L());
                        break;
                    case 3:
                        g0(n.K(n0Var).L());
                        break;
                    case 4:
                        a0(z.a0(n0Var, false));
                        break;
                    case 5:
                        d0(n.K(n0Var).L());
                        break;
                    case 6:
                        f0(z.a0(n0Var, false));
                        break;
                    case 7:
                        b0(n.K(n0Var).L());
                        break;
                    default:
                        this.f96245i = 0;
                        throw new IllegalArgumentException("Unknown Object Identifier!");
                }
            } else {
                throw new IllegalArgumentException("Unknown Object Identifier!");
            }
        }
        int i10 = this.f96245i;
        if (i10 != 32 && i10 != 127) {
            throw new IllegalArgumentException("All options must be either present or absent!");
        }
    }

    public i(y yVar, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte[] bArr, BigInteger bigInteger4, byte[] bArr2, int i10) {
        this.f96237a = yVar;
        e0(bigInteger);
        c0(bigInteger2);
        g0(bigInteger3);
        a0(new f2(bArr));
        d0(bigInteger4);
        f0(new f2(bArr2));
        b0(BigInteger.valueOf((long) i10));
    }

    public i(y yVar, byte[] bArr) throws IllegalArgumentException {
        this.f96237a = yVar;
        f0(new f2(bArr));
    }

    private void a0(z zVar) throws IllegalArgumentException {
        int i10 = this.f96245i;
        if ((i10 & 8) == 0) {
            this.f96245i = i10 | 8;
            this.f96241e = zVar.b0();
            return;
        }
        throw new IllegalArgumentException("Base Point G already set");
    }

    private void b0(BigInteger bigInteger) throws IllegalArgumentException {
        int i10 = this.f96245i;
        if ((i10 & 64) == 0) {
            this.f96245i = i10 | 64;
            this.f96244h = bigInteger;
            return;
        }
        throw new IllegalArgumentException("Cofactor F already set");
    }

    private void c0(BigInteger bigInteger) throws IllegalArgumentException {
        int i10 = this.f96245i;
        if ((i10 & 2) == 0) {
            this.f96245i = i10 | 2;
            this.f96239c = bigInteger;
            return;
        }
        throw new IllegalArgumentException("First Coef A already set");
    }

    private void d0(BigInteger bigInteger) throws IllegalArgumentException {
        int i10 = this.f96245i;
        if ((i10 & 16) == 0) {
            this.f96245i = i10 | 16;
            this.f96242f = bigInteger;
            return;
        }
        throw new IllegalArgumentException("Order of base point R already set");
    }

    private void e0(BigInteger bigInteger) {
        int i10 = this.f96245i;
        if ((i10 & 1) == 0) {
            this.f96245i = i10 | 1;
            this.f96238b = bigInteger;
            return;
        }
        throw new IllegalArgumentException("Prime Modulus P already set");
    }

    private void f0(z zVar) throws IllegalArgumentException {
        int i10 = this.f96245i;
        if ((i10 & 32) == 0) {
            this.f96245i = i10 | 32;
            this.f96243g = zVar.b0();
            return;
        }
        throw new IllegalArgumentException("Public Point Y already set");
    }

    private void g0(BigInteger bigInteger) throws IllegalArgumentException {
        int i10 = this.f96245i;
        if ((i10 & 4) == 0) {
            this.f96245i = i10 | 4;
            this.f96240d = bigInteger;
            return;
        }
        throw new IllegalArgumentException("Second Coef B already set");
    }

    public y K() {
        return this.f96237a;
    }

    public org.bouncycastle.asn1.i L(y yVar, boolean z10) {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(8);
        iVar.a(yVar);
        if (!z10) {
            iVar.a(new n(1, W()));
            iVar.a(new n(2, T()));
            iVar.a(new n(3, Y()));
            iVar.a(new n2(false, 4, (h) new f2(Q())));
            iVar.a(new n(5, V()));
        }
        iVar.a(new n2(false, 6, (h) new f2(X())));
        if (!z10) {
            iVar.a(new n(7, S()));
        }
        return iVar;
    }

    public byte[] Q() {
        if ((this.f96245i & 8) != 0) {
            return a.p(this.f96241e);
        }
        return null;
    }

    public BigInteger S() {
        if ((this.f96245i & 64) != 0) {
            return this.f96244h;
        }
        return null;
    }

    public BigInteger T() {
        if ((this.f96245i & 2) != 0) {
            return this.f96239c;
        }
        return null;
    }

    public BigInteger V() {
        if ((this.f96245i & 16) != 0) {
            return this.f96242f;
        }
        return null;
    }

    public BigInteger W() {
        if ((this.f96245i & 1) != 0) {
            return this.f96238b;
        }
        return null;
    }

    public byte[] X() {
        if ((this.f96245i & 32) != 0) {
            return a.p(this.f96243g);
        }
        return null;
    }

    public BigInteger Y() {
        if ((this.f96245i & 4) != 0) {
            return this.f96240d;
        }
        return null;
    }

    public boolean Z() {
        return this.f96238b != null;
    }

    public c0 o() {
        return new j2(L(this.f96237a, !Z()));
    }
}

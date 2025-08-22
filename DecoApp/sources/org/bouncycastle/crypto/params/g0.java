package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class g0 implements d {

    /* renamed from: g  reason: collision with root package name */
    private final e f51017g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f51018h;

    /* renamed from: i  reason: collision with root package name */
    private final i f51019i;

    /* renamed from: j  reason: collision with root package name */
    private final BigInteger f51020j;

    /* renamed from: k  reason: collision with root package name */
    private final BigInteger f51021k;

    /* renamed from: l  reason: collision with root package name */
    private BigInteger f51022l;

    public g0(l lVar) {
        this(lVar.K(), lVar.S(), lVar.W(), lVar.T(), lVar.X());
    }

    public g0(e eVar, i iVar, BigInteger bigInteger) {
        this(eVar, iVar, bigInteger, d.f100195b, (byte[]) null);
    }

    public g0(e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eVar, iVar, bigInteger, bigInteger2, (byte[]) null);
    }

    public g0(e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f51022l = null;
        if (eVar == null) {
            throw new NullPointerException("curve");
        } else if (bigInteger != null) {
            this.f51017g = eVar;
            this.f51019i = h(eVar, iVar);
            this.f51020j = bigInteger;
            this.f51021k = bigInteger2;
            this.f51018h = a.p(bArr);
        } else {
            throw new NullPointerException("n");
        }
    }

    static i h(e eVar, i iVar) {
        if (iVar != null) {
            i B = c.l(eVar, iVar).B();
            if (B.v()) {
                throw new IllegalArgumentException("Point at infinity");
            } else if (B.x()) {
                return B;
            } else {
                throw new IllegalArgumentException("Point not on curve");
            }
        } else {
            throw new NullPointerException("Point cannot be null");
        }
    }

    public e a() {
        return this.f51017g;
    }

    public i b() {
        return this.f51019i;
    }

    public BigInteger c() {
        return this.f51021k;
    }

    public synchronized BigInteger d() {
        if (this.f51022l == null) {
            this.f51022l = b.o(this.f51020j, this.f51021k);
        }
        return this.f51022l;
    }

    public BigInteger e() {
        return this.f51020j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f51017g.m(g0Var.f51017g) && this.f51019i.e(g0Var.f51019i) && this.f51020j.equals(g0Var.f51020j);
    }

    public byte[] f() {
        return a.p(this.f51018h);
    }

    public BigInteger g(BigInteger bigInteger) {
        if (bigInteger == null) {
            throw new NullPointerException("Scalar cannot be null");
        } else if (bigInteger.compareTo(d.f100195b) >= 0 && bigInteger.compareTo(e()) < 0) {
            return bigInteger;
        } else {
            throw new IllegalArgumentException("Scalar is not in the interval [1, n - 1]");
        }
    }

    public int hashCode() {
        return ((((this.f51017g.hashCode() ^ 1028) * 257) ^ this.f51019i.hashCode()) * 257) ^ this.f51020j.hashCode();
    }

    public i i(i iVar) {
        return h(a(), iVar);
    }
}

package org.bouncycastle.asn1.eac;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.y;

public class m extends l {

    /* renamed from: e  reason: collision with root package name */
    private static int f96251e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static int f96252f = 2;

    /* renamed from: a  reason: collision with root package name */
    private y f96253a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f96254b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f96255c;

    /* renamed from: d  reason: collision with root package name */
    private int f96256d = 0;

    m(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96253a = y.e0(d02.nextElement());
        while (d02.hasMoreElements()) {
            n K = n.K(d02.nextElement());
            int n10 = K.n();
            if (n10 == 1) {
                T(K);
            } else if (n10 == 2) {
                S(K);
            } else {
                throw new IllegalArgumentException("Unknown DERTaggedObject :" + K.n() + "-> not an Iso7816RSAPublicKeyStructure");
            }
        }
        if (this.f96256d != 3) {
            throw new IllegalArgumentException("missing argument -> not an Iso7816RSAPublicKeyStructure");
        }
    }

    public m(y yVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f96253a = yVar;
        this.f96254b = bigInteger;
        this.f96255c = bigInteger2;
    }

    private void S(n nVar) {
        int i10 = this.f96256d;
        int i11 = f96252f;
        if ((i10 & i11) == 0) {
            this.f96256d = i10 | i11;
            this.f96255c = nVar.L();
            return;
        }
        throw new IllegalArgumentException("Exponent already set");
    }

    private void T(n nVar) {
        int i10 = this.f96256d;
        int i11 = f96251e;
        if ((i10 & i11) == 0) {
            this.f96256d = i10 | i11;
            this.f96254b = nVar.L();
            return;
        }
        throw new IllegalArgumentException("Modulus already set");
    }

    public y K() {
        return this.f96253a;
    }

    public BigInteger L() {
        return this.f96254b;
    }

    public BigInteger Q() {
        return this.f96255c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96253a);
        iVar.a(new n(1, L()));
        iVar.a(new n(2, Q()));
        return new j2(iVar);
    }
}

package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.field.g;
import org.bouncycastle.util.a;

public class l extends w implements r {

    /* renamed from: g  reason: collision with root package name */
    private static final BigInteger f97753g = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private p f97754a;

    /* renamed from: b  reason: collision with root package name */
    private e f97755b;

    /* renamed from: c  reason: collision with root package name */
    private n f97756c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f97757d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f97758e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f97759f;

    private l(f0 f0Var) {
        if (!(f0Var.c0(0) instanceof t) || !((t) f0Var.c0(0)).d0(1)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        this.f97757d = ((t) f0Var.c0(4)).c0();
        if (f0Var.size() == 6) {
            this.f97758e = ((t) f0Var.c0(5)).c0();
        }
        k kVar = new k(p.K(f0Var.c0(1)), this.f97757d, this.f97758e, f0.a0(f0Var.c0(2)));
        this.f97755b = kVar.J();
        h c02 = f0Var.c0(3);
        if (c02 instanceof n) {
            this.f97756c = (n) c02;
        } else {
            this.f97756c = new n(this.f97755b, (z) c02);
        }
        this.f97759f = kVar.K();
    }

    public l(e eVar, n nVar, BigInteger bigInteger) {
        this(eVar, nVar, bigInteger, (BigInteger) null, (byte[]) null);
    }

    public l(e eVar, n nVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eVar, nVar, bigInteger, bigInteger2, (byte[]) null);
    }

    public l(e eVar, n nVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        p pVar;
        this.f97755b = eVar;
        this.f97756c = nVar;
        this.f97757d = bigInteger;
        this.f97758e = bigInteger2;
        this.f97759f = a.p(bArr);
        if (c.o(eVar)) {
            pVar = new p(eVar.u().c());
        } else if (c.m(eVar)) {
            int[] b10 = ((g) eVar.u()).e().b();
            if (b10.length == 3) {
                pVar = new p(b10[2], b10[1]);
            } else if (b10.length == 5) {
                pVar = new p(b10[4], b10[1], b10[2], b10[3]);
            } else {
                throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
            }
        } else {
            throw new IllegalArgumentException("'curve' is of an unsupported type");
        }
        this.f97754a = pVar;
    }

    public static l V(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public n J() {
        return this.f97756c;
    }

    public e K() {
        return this.f97755b;
    }

    public k L() {
        return new k(this.f97755b, this.f97759f);
    }

    public p Q() {
        return this.f97754a;
    }

    public i S() {
        return this.f97756c.J();
    }

    public BigInteger T() {
        return this.f97758e;
    }

    public BigInteger W() {
        return this.f97757d;
    }

    public byte[] X() {
        return a.p(this.f97759f);
    }

    public boolean Y() {
        return this.f97759f != null;
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(6);
        iVar.a(new t(f97753g));
        iVar.a(this.f97754a);
        iVar.a(new k(this.f97755b, this.f97759f));
        iVar.a(this.f97756c);
        iVar.a(new t(this.f97757d));
        if (this.f97758e != null) {
            iVar.a(new t(this.f97758e));
        }
        return new j2(iVar);
    }
}

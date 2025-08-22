package org.bouncycastle.asn1.sec;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.b;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f96930a;

    public a(int i10, BigInteger bigInteger) {
        byte[] b10 = b.b((i10 + 7) / 8, bigInteger);
        i iVar = new i(2);
        iVar.a(new t(1));
        iVar.a(new f2(b10));
        this.f96930a = new j2(iVar);
    }

    public a(int i10, BigInteger bigInteger, d dVar, h hVar) {
        byte[] b10 = b.b((i10 + 7) / 8, bigInteger);
        i iVar = new i(4);
        iVar.a(new t(1));
        iVar.a(new f2(b10));
        if (hVar != null) {
            iVar.a(new n2(true, 0, hVar));
        }
        if (dVar != null) {
            iVar.a(new n2(true, 1, (h) dVar));
        }
        this.f96930a = new j2(iVar);
    }

    public a(int i10, BigInteger bigInteger, h hVar) {
        this(i10, bigInteger, (d) null, hVar);
    }

    public a(BigInteger bigInteger) {
        this(bigInteger.bitLength(), bigInteger);
    }

    public a(BigInteger bigInteger, d dVar, h hVar) {
        this(bigInteger.bitLength(), bigInteger, dVar, hVar);
    }

    public a(BigInteger bigInteger, h hVar) {
        this(bigInteger, (d) null, hVar);
    }

    private a(f0 f0Var) {
        this.f96930a = f0Var;
    }

    public static a J(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    private w L(int i10, int i11) {
        Enumeration d02 = this.f96930a.d0();
        while (d02.hasMoreElements()) {
            h hVar = (h) d02.nextElement();
            if (hVar instanceof n0) {
                n0 n0Var = (n0) hVar;
                if (n0Var.v(i10)) {
                    return i11 < 0 ? n0Var.h0().o() : n0Var.e0(true, i11);
                }
            }
        }
        return null;
    }

    public BigInteger K() {
        return new BigInteger(1, ((z) this.f96930a.c0(1)).b0());
    }

    public c0 Q() {
        return S().o();
    }

    public w S() {
        return L(0, -1);
    }

    public d T() {
        return (d) L(1, 3);
    }

    public c0 o() {
        return this.f96930a;
    }
}

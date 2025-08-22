package org.bouncycastle.dvcs;

import in.g;
import in.j;
import java.math.BigInteger;
import java.util.Date;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.s0;
import org.bouncycastle.tsp.h;
import org.bouncycastle.util.a;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private g f67753a;

    public i(g gVar) {
        this.f67753a = gVar;
    }

    public i(byte[] bArr) {
        this(g.Q(bArr));
    }

    private static boolean a(Object obj, Object obj2) {
        return (obj == null && obj2 == null) || (obj != null && obj.equals(obj2));
    }

    public static boolean k(i iVar, i iVar2) {
        g gVar = iVar.f67753a;
        g gVar2 = iVar2.f67753a;
        if (gVar.Z() != gVar2.Z() || !a(gVar.Y(), gVar2.Y()) || !a(gVar.W(), gVar2.W()) || !a(gVar.V(), gVar2.V()) || !a(gVar.L(), gVar2.L())) {
            return false;
        }
        if (gVar.T() == null) {
            return true;
        }
        if (gVar2.T() == null) {
            return false;
        }
        byte[] byteArray = gVar.T().toByteArray();
        byte[] byteArray2 = gVar2.T().toByteArray();
        return byteArray2.length >= byteArray.length && a.g(byteArray, a.W(byteArray2, 0, byteArray.length));
    }

    public c0 b() {
        return this.f67753a.J();
    }

    public c0 c() {
        return this.f67753a.K();
    }

    public BigInteger d() {
        return this.f67753a.T();
    }

    public s0 e() {
        if (this.f67753a.V() != null) {
            return this.f67753a.V();
        }
        return null;
    }

    public Date f() throws DVCSParsingException {
        j W = this.f67753a.W();
        if (W == null) {
            return null;
        }
        try {
            return W.J() != null ? W.J().c0() : new h(W.Q()).i().d();
        } catch (Exception e10) {
            throw new DVCSParsingException("unable to extract time: " + e10.getMessage(), e10);
        }
    }

    public c0 g() {
        return this.f67753a.X();
    }

    public int h() {
        return this.f67753a.Y().L().intValue();
    }

    public int i() {
        return this.f67753a.Z();
    }

    public g j() {
        return this.f67753a;
    }
}

package dn;

import java.math.BigInteger;
import java.util.Date;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z1;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f87619a;

    /* renamed from: b  reason: collision with root package name */
    private final b f87620b;

    /* renamed from: c  reason: collision with root package name */
    private final o f87621c;

    /* renamed from: d  reason: collision with root package name */
    private final o f87622d;

    /* renamed from: e  reason: collision with root package name */
    private final g f87623e;

    /* renamed from: f  reason: collision with root package name */
    private final String f87624f;

    private i(f0 f0Var) {
        this.f87619a = t.Z(f0Var.c0(0)).c0();
        this.f87620b = b.K(f0Var.c0(1));
        this.f87621c = o.d0(f0Var.c0(2));
        this.f87622d = o.d0(f0Var.c0(3));
        this.f87623e = g.J(f0Var.c0(4));
        this.f87624f = f0Var.size() == 6 ? r0.Z(f0Var.c0(5)).getString() : null;
    }

    public i(b bVar, Date date, Date date2, g gVar, String str) {
        this.f87619a = BigInteger.valueOf(1);
        this.f87620b = bVar;
        this.f87621c = new z1(date);
        this.f87622d = new z1(date2);
        this.f87623e = gVar;
        this.f87624f = str;
    }

    public static i L(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public String J() {
        return this.f87624f;
    }

    public o K() {
        return this.f87621c;
    }

    public b Q() {
        return this.f87620b;
    }

    public o S() {
        return this.f87622d;
    }

    public g T() {
        return this.f87623e;
    }

    public BigInteger V() {
        return this.f87619a;
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(6);
        iVar.a(new t(this.f87619a));
        iVar.a(this.f87620b);
        iVar.a(this.f87621c);
        iVar.a(this.f87622d);
        iVar.a(this.f87623e);
        if (this.f87624f != null) {
            iVar.a(new p2(this.f87624f));
        }
        return new j2(iVar);
    }
}

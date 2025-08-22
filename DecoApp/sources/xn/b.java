package xn;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private a f98510a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f98511b;

    /* renamed from: c  reason: collision with root package name */
    private o f98512c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.x500.b f98513d;

    /* renamed from: e  reason: collision with root package name */
    private String f98514e;

    /* renamed from: f  reason: collision with root package name */
    private org.bouncycastle.asn1.x500.b f98515f;

    private b(f0 f0Var) {
        if (f0Var.size() >= 1) {
            Enumeration d02 = f0Var.d0();
            this.f98510a = a.K(d02.nextElement());
            while (d02.hasMoreElements()) {
                n0 k02 = n0.k0(d02.nextElement());
                int n10 = k02.n();
                if (n10 == 0) {
                    this.f98511b = t.a0(k02, false).c0();
                } else if (n10 == 1) {
                    this.f98512c = o.e0(k02, false);
                } else if (n10 == 2) {
                    this.f98513d = org.bouncycastle.asn1.x500.b.K(k02, true);
                } else if (n10 == 3) {
                    this.f98514e = d0.a0(k02, false).getString();
                } else if (n10 == 4) {
                    this.f98515f = org.bouncycastle.asn1.x500.b.K(k02, true);
                } else {
                    throw new IllegalArgumentException("Bad tag number: " + k02.n());
                }
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public b(a aVar, BigInteger bigInteger, o oVar, org.bouncycastle.asn1.x500.b bVar, String str, org.bouncycastle.asn1.x500.b bVar2) {
        this.f98510a = aVar;
        this.f98512c = oVar;
        this.f98514e = str;
        this.f98511b = bigInteger;
        this.f98515f = bVar2;
        this.f98513d = bVar;
    }

    public static b L(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof f0) {
            return new b((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public o J() {
        return this.f98512c;
    }

    public String K() {
        return this.f98514e;
    }

    public BigInteger Q() {
        return this.f98511b;
    }

    public a S() {
        return this.f98510a;
    }

    public org.bouncycastle.asn1.x500.b T() {
        return this.f98513d;
    }

    public org.bouncycastle.asn1.x500.b V() {
        return this.f98515f;
    }

    public c0 o() {
        i iVar = new i(6);
        iVar.a(this.f98510a);
        if (this.f98511b != null) {
            iVar.a(new n2(false, 0, (h) new t(this.f98511b)));
        }
        o oVar = this.f98512c;
        if (oVar != null) {
            iVar.a(new n2(false, 1, (h) oVar));
        }
        org.bouncycastle.asn1.x500.b bVar = this.f98513d;
        if (bVar != null) {
            iVar.a(new n2(true, 2, (h) bVar));
        }
        if (this.f98514e != null) {
            iVar.a(new n2(false, 3, (h) new i2(this.f98514e, true)));
        }
        org.bouncycastle.asn1.x500.b bVar2 = this.f98515f;
        if (bVar2 != null) {
            iVar.a(new n2(true, 4, (h) bVar2));
        }
        return new j2(iVar);
    }
}

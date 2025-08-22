package org.bouncycastle.asn1.x509.qualified;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private h f97481a;

    /* renamed from: b  reason: collision with root package name */
    private b f97482b;

    /* renamed from: c  reason: collision with root package name */
    private z f97483c;

    /* renamed from: d  reason: collision with root package name */
    private r f97484d;

    private a(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f97481a = h.K(d02.nextElement());
        this.f97482b = b.K(d02.nextElement());
        this.f97483c = z.Z(d02.nextElement());
        if (d02.hasMoreElements()) {
            this.f97484d = r.Z(d02.nextElement());
        }
    }

    public a(h hVar, b bVar, z zVar) {
        this.f97481a = hVar;
        this.f97482b = bVar;
        this.f97483c = zVar;
        this.f97484d = null;
    }

    public a(h hVar, b bVar, z zVar, r rVar) {
        this.f97481a = hVar;
        this.f97482b = bVar;
        this.f97483c = zVar;
        this.f97484d = rVar;
    }

    public static a L(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public z J() {
        return this.f97483c;
    }

    public b K() {
        return this.f97482b;
    }

    public c2 Q() {
        r rVar = this.f97484d;
        return (rVar == null || (rVar instanceof c2)) ? (c2) rVar : new c2(this.f97484d.getString(), false);
    }

    public r S() {
        return this.f97484d;
    }

    public h T() {
        return this.f97481a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f97481a);
        iVar.a(this.f97482b);
        iVar.a(this.f97483c);
        r rVar = this.f97484d;
        if (rVar != null) {
            iVar.a(rVar);
        }
        return new j2(iVar);
    }
}

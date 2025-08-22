package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    private b0 f95742a;

    /* renamed from: b  reason: collision with root package name */
    private t f95743b;

    /* renamed from: c  reason: collision with root package name */
    private v f95744c;

    public l(b0 b0Var) {
        this(b0Var, (t) null, (v) null);
    }

    public l(b0 b0Var, t tVar, v vVar) {
        if (b0Var != null) {
            this.f95742a = b0Var;
            this.f95743b = tVar;
            this.f95744c = vVar;
            return;
        }
        throw new IllegalArgumentException("'pkiStatusInfo' cannot be null");
    }

    private l(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f95742a = b0.K(d02.nextElement());
        while (d02.hasMoreElements()) {
            Object nextElement = d02.nextElement();
            if (nextElement instanceof t) {
                this.f95743b = t.Z(nextElement);
            } else {
                this.f95744c = v.J(nextElement);
            }
        }
    }

    private void J(i iVar, h hVar) {
        if (hVar != null) {
            iVar.a(hVar);
        }
    }

    public static l Q(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public t K() {
        return this.f95743b;
    }

    public v L() {
        return this.f95744c;
    }

    public b0 S() {
        return this.f95742a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95742a);
        J(iVar, this.f95743b);
        J(iVar, this.f95744c);
        return new j2(iVar);
    }
}

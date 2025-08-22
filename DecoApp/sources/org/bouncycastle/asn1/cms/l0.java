package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class l0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95933a;

    /* renamed from: b  reason: collision with root package name */
    private b f95934b;

    /* renamed from: c  reason: collision with root package name */
    private b f95935c;

    /* renamed from: d  reason: collision with root package name */
    private z f95936d;

    private l0(f0 f0Var) {
        h hVar;
        this.f95933a = (t) f0Var.c0(0);
        if (f0Var.c0(1) instanceof n0) {
            this.f95934b = b.L((n0) f0Var.c0(1), false);
            this.f95935c = b.K(f0Var.c0(2));
            hVar = f0Var.c0(3);
        } else {
            this.f95935c = b.K(f0Var.c0(1));
            hVar = f0Var.c0(2);
        }
        this.f95936d = (z) hVar;
    }

    public l0(b bVar, b bVar2, z zVar) {
        this.f95933a = new t(0);
        this.f95934b = bVar;
        this.f95935c = bVar2;
        this.f95936d = zVar;
    }

    public l0(b bVar, z zVar) {
        this.f95933a = new t(0);
        this.f95935c = bVar;
        this.f95936d = zVar;
    }

    public static l0 K(Object obj) {
        if (obj instanceof l0) {
            return (l0) obj;
        }
        if (obj != null) {
            return new l0(f0.a0(obj));
        }
        return null;
    }

    public static l0 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public z J() {
        return this.f95936d;
    }

    public b Q() {
        return this.f95934b;
    }

    public b S() {
        return this.f95935c;
    }

    public t T() {
        return this.f95933a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95933a);
        b bVar = this.f95934b;
        if (bVar != null) {
            iVar.a(new n2(false, 0, (h) bVar));
        }
        iVar.a(this.f95935c);
        iVar.a(this.f95936d);
        return new j2(iVar);
    }
}

package org.bouncycastle.asn1.cms;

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

public class c0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95860a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f95861b;

    /* renamed from: c  reason: collision with root package name */
    private z f95862c;

    /* renamed from: d  reason: collision with root package name */
    private b f95863d;

    /* renamed from: e  reason: collision with root package name */
    private f0 f95864e;

    public c0(f0 f0Var, z zVar, b bVar, f0 f0Var2) {
        this.f95860a = new t(3);
        this.f95861b = f0Var;
        this.f95862c = zVar;
        this.f95863d = bVar;
        this.f95864e = f0Var2;
    }

    private c0(f0 f0Var) {
        this.f95860a = (t) f0Var.c0(0);
        this.f95861b = f0.L((n0) f0Var.c0(1), true);
        int i10 = 2;
        if (f0Var.c0(2) instanceof n0) {
            this.f95862c = z.a0((n0) f0Var.c0(2), true);
            i10 = 3;
        }
        this.f95863d = b.K(f0Var.c0(i10));
        this.f95864e = (f0) f0Var.c0(i10 + 1);
    }

    public static c0 J(Object obj) {
        if (obj instanceof c0) {
            return (c0) obj;
        }
        if (obj != null) {
            return new c0(f0.a0(obj));
        }
        return null;
    }

    public static c0 K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public b L() {
        return this.f95863d;
    }

    public f0 Q() {
        return this.f95861b;
    }

    public f0 S() {
        return this.f95864e;
    }

    public z T() {
        return this.f95862c;
    }

    public t V() {
        return this.f95860a;
    }

    public org.bouncycastle.asn1.c0 o() {
        i iVar = new i(5);
        iVar.a(this.f95860a);
        iVar.a(new n2(true, 0, (h) this.f95861b));
        z zVar = this.f95862c;
        if (zVar != null) {
            iVar.a(new n2(true, 1, (h) zVar));
        }
        iVar.a(this.f95863d);
        iVar.a(this.f95864e);
        return new j2(iVar);
    }
}

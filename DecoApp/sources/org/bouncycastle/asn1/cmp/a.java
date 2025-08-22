package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f95652a;

    /* renamed from: b  reason: collision with root package name */
    private b f95653b;

    /* renamed from: c  reason: collision with root package name */
    private b f95654c;

    public a(b bVar, b bVar2, b bVar3) {
        this.f95652a = bVar;
        this.f95653b = bVar2;
        this.f95654c = bVar3;
    }

    private a(f0 f0Var) {
        this.f95652a = b.J(f0Var.c0(0));
        this.f95653b = b.J(f0Var.c0(1));
        this.f95654c = b.J(f0Var.c0(2));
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

    public b K() {
        return this.f95654c;
    }

    public b L() {
        return this.f95653b;
    }

    public b Q() {
        return this.f95652a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95652a);
        iVar.a(this.f95653b);
        iVar.a(this.f95654c);
        return new j2(iVar);
    }
}

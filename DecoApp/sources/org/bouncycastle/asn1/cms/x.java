package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class x extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f96008a;

    /* renamed from: b  reason: collision with root package name */
    private final b f96009b;

    private x(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96008a = b.K(f0Var.c0(0));
            this.f96009b = b.K(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("ASN.1 SEQUENCE should be of length 2");
    }

    public x(b bVar, b bVar2) {
        this.f96008a = bVar;
        this.f96009b = bVar2;
    }

    public static x K(Object obj) {
        if (obj instanceof x) {
            return (x) obj;
        }
        if (obj != null) {
            return new x(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f96009b;
    }

    public b L() {
        return this.f96008a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96008a);
        iVar.a(this.f96009b);
        return new j2(iVar);
    }
}

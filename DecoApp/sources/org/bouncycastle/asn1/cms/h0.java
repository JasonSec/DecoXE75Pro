package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class h0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f95903a;

    /* renamed from: b  reason: collision with root package name */
    private u1 f95904b;

    private h0(f0 f0Var) {
        this.f95903a = b.K(f0Var.c0(0));
        this.f95904b = (u1) f0Var.c0(1);
    }

    public h0(b bVar, byte[] bArr) {
        this.f95903a = bVar;
        this.f95904b = new u1(bArr);
    }

    public static h0 K(Object obj) {
        if (obj instanceof h0) {
            return (h0) obj;
        }
        if (obj != null) {
            return new h0(f0.a0(obj));
        }
        return null;
    }

    public static h0 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f95903a;
    }

    public u1 Q() {
        return this.f95904b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95903a);
        iVar.a(this.f95904b);
        return new j2(iVar);
    }
}

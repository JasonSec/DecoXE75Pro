package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.h0;
import org.bouncycastle.asn1.z;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private z f96327a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f96328b;

    private c(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f96327a = z.Z(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f96328b = h0.J(f0Var.c0(1));
        }
    }

    public c(byte[] bArr) {
        this.f96327a = new f2(bArr);
    }

    public c(byte[] bArr, h0 h0Var) {
        this.f96327a = new f2(bArr);
        this.f96328b = h0Var;
    }

    public static c K(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return this.f96327a.b0();
    }

    public h0 L() {
        return this.f96328b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96327a);
        h0 h0Var = this.f96328b;
        if (h0Var != null) {
            iVar.a(h0Var);
        }
        return new j2(iVar);
    }
}

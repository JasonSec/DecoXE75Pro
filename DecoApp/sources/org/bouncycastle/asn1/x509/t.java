package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class t extends w {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f97513a;

    /* renamed from: b  reason: collision with root package name */
    private b f97514b;

    public t(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f97514b = b.K(d02.nextElement());
        this.f97513a = z.Z(d02.nextElement()).b0();
    }

    public t(b bVar, byte[] bArr) {
        this.f97513a = a.p(bArr);
        this.f97514b = bVar;
    }

    public static t L(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(f0.a0(obj));
        }
        return null;
    }

    public static t Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f97514b;
    }

    public byte[] K() {
        return a.p(this.f97513a);
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97514b);
        iVar.a(new f2(this.f97513a));
        return new j2(iVar);
    }
}

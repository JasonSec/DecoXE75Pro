package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    z f96521a;

    private b(f0 f0Var) {
        this.f96521a = f0Var.size() == 1 ? (z) f0Var.c0(0) : null;
    }

    public b(byte[] bArr) {
        this.f96521a = new f2(bArr);
    }

    public static b K(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        z zVar = this.f96521a;
        if (zVar != null) {
            return a.p(zVar.b0());
        }
        return null;
    }

    public c0 o() {
        i iVar = new i(1);
        z zVar = this.f96521a;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return new j2(iVar);
    }
}

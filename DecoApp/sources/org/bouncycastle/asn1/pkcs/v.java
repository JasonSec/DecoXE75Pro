package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class v extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96877a;

    /* renamed from: b  reason: collision with root package name */
    z f96878b;

    public v(int i10, byte[] bArr) {
        this.f96877a = new t((long) i10);
        this.f96878b = new f2(bArr);
    }

    private v(f0 f0Var) {
        h hVar;
        if (f0Var.size() == 1) {
            this.f96877a = null;
            hVar = f0Var.c0(0);
        } else {
            this.f96877a = (t) f0Var.c0(0);
            hVar = f0Var.c0(1);
        }
        this.f96878b = (z) hVar;
    }

    public v(byte[] bArr) {
        this.f96877a = null;
        this.f96878b = new f2(bArr);
    }

    public static v K(Object obj) {
        if (obj instanceof v) {
            return (v) obj;
        }
        if (obj != null) {
            return new v(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return this.f96878b.b0();
    }

    public BigInteger L() {
        t tVar = this.f96877a;
        if (tVar == null) {
            return null;
        }
        return tVar.c0();
    }

    public c0 o() {
        i iVar = new i(2);
        t tVar = this.f96877a;
        if (tVar != null) {
            iVar.a(tVar);
        }
        iVar.a(this.f96878b);
        return new j2(iVar);
    }
}

package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class v extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f95637a;

    /* renamed from: b  reason: collision with root package name */
    private final b f95638b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f95639c;

    private v(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95637a = b.K(f0Var.c0(0));
            this.f95638b = b.K(f0Var.c0(1));
            this.f95639c = a.p(z.Z(f0Var.c0(2)).b0());
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public v(b bVar, b bVar2, byte[] bArr) {
        this.f95637a = bVar;
        this.f95638b = bVar2;
        this.f95639c = a.p(bArr);
    }

    public static v J(Object obj) {
        if (obj instanceof v) {
            return (v) obj;
        }
        if (obj != null) {
            return new v(f0.a0(obj));
        }
        return null;
    }

    public b K() {
        return this.f95638b;
    }

    public b L() {
        return this.f95637a;
    }

    public byte[] Q() {
        return a.p(this.f95639c);
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95637a);
        iVar.a(this.f95638b);
        iVar.a(new f2(Q()));
        return new j2(iVar);
    }
}

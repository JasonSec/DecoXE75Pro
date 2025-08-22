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

public class d0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f95511a;

    /* renamed from: b  reason: collision with root package name */
    private final b f95512b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f95513c;

    private d0(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95511a = b.K(f0Var.c0(0));
            this.f95512b = b.K(f0Var.c0(1));
            this.f95513c = a.p(z.Z(f0Var.c0(2)).b0());
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public d0(b bVar, b bVar2, byte[] bArr) {
        this.f95511a = bVar;
        this.f95512b = bVar2;
        this.f95513c = a.p(bArr);
    }

    public static d0 J(Object obj) {
        if (obj instanceof d0) {
            return (d0) obj;
        }
        if (obj != null) {
            return new d0(f0.a0(obj));
        }
        return null;
    }

    public b K() {
        return this.f95511a;
    }

    public b L() {
        return this.f95512b;
    }

    public byte[] Q() {
        return a.p(this.f95513c);
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95511a);
        iVar.a(this.f95512b);
        iVar.a(new f2(Q()));
        return new j2(iVar);
    }
}

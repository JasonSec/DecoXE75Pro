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

public class p extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a f95620a;

    /* renamed from: b  reason: collision with root package name */
    private final b f95621b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f95622c;

    public p(a aVar, b bVar, byte[] bArr) {
        this.f95620a = aVar;
        this.f95621b = bVar;
        this.f95622c = a.p(bArr);
    }

    private p(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95620a = a.L(f0Var.c0(0));
            this.f95621b = b.K(f0Var.c0(1));
            this.f95622c = a.p(z.Z(f0Var.c0(2)).b0());
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static p K(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public a J() {
        return this.f95620a;
    }

    public byte[] L() {
        return a.p(this.f95622c);
    }

    public b Q() {
        return this.f95621b;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95620a);
        iVar.a(this.f95621b);
        iVar.a(new f2(this.f95622c));
        return new j2(iVar);
    }
}

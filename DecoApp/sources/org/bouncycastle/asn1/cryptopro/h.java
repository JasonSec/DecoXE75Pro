package org.bouncycastle.asn1.cryptopro;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f96073a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f96074b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f96075c;

    private h(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96073a = a.p(z.Z(f0Var.c0(0)).b0());
            this.f96075c = a.p(z.Z(f0Var.c0(1)).b0());
            this.f96074b = null;
        } else if (f0Var.size() == 3) {
            this.f96073a = a.p(z.Z(f0Var.c0(0)).b0());
            this.f96074b = a.p(z.a0(n0.k0(f0Var.c0(1)), false).b0());
            this.f96075c = a.p(z.Z(f0Var.c0(2)).b0());
        } else {
            throw new IllegalArgumentException("unknown sequence length: " + f0Var.size());
        }
    }

    public h(byte[] bArr, byte[] bArr2) {
        this(bArr, (byte[]) null, bArr2);
    }

    public h(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f96073a = a.p(bArr);
        this.f96074b = a.p(bArr2);
        this.f96075c = a.p(bArr3);
    }

    public static h K(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return a.p(this.f96073a);
    }

    public byte[] L() {
        return a.p(this.f96075c);
    }

    public byte[] Q() {
        return a.p(this.f96074b);
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(new f2(this.f96073a));
        if (this.f96074b != null) {
            iVar.a(new n2(false, 0, (org.bouncycastle.asn1.h) new f2(this.f96073a)));
        }
        iVar.a(new f2(this.f96075c));
        return new j2(iVar);
    }
}

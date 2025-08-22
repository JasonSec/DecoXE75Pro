package org.bouncycastle.asn1.nist;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class b extends w {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f96576c = new byte[0];

    /* renamed from: d  reason: collision with root package name */
    private static final int f96577d = 512;

    /* renamed from: a  reason: collision with root package name */
    private final int f96578a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f96579b;

    public b(int i10) {
        this.f96578a = i10;
        this.f96579b = f96576c;
    }

    public b(int i10, byte[] bArr) {
        this.f96578a = i10;
        this.f96579b = a.p(bArr);
    }

    private b(f0 f0Var) {
        if (f0Var.size() > 2) {
            throw new IllegalArgumentException("sequence size greater than 2");
        } else if (f0Var.size() == 2) {
            this.f96578a = t.Z(f0Var.c0(0)).i0();
            this.f96579b = a.p(z.Z(f0Var.c0(1)).b0());
        } else if (f0Var.size() != 1) {
            this.f96578a = 512;
            this.f96579b = f96576c;
        } else if (f0Var.c0(0) instanceof t) {
            this.f96578a = t.Z(f0Var.c0(0)).i0();
            this.f96579b = f96576c;
        } else {
            this.f96578a = 512;
            this.f96579b = a.p(z.Z(f0Var.c0(0)).b0());
        }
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
        return a.p(this.f96579b);
    }

    public int L() {
        return this.f96578a;
    }

    public c0 o() {
        i iVar = new i();
        if (this.f96578a != 512) {
            iVar.a(new t((long) this.f96578a));
        }
        if (this.f96579b.length != 0) {
            iVar.a(new f2(J()));
        }
        return new j2(iVar);
    }
}

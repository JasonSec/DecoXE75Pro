package org.bouncycastle.asn1.nist;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class a extends w {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f96572c = new byte[0];

    /* renamed from: d  reason: collision with root package name */
    private static final int f96573d = 256;

    /* renamed from: a  reason: collision with root package name */
    private final int f96574a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f96575b;

    public a(int i10) {
        this.f96574a = i10;
        this.f96575b = f96572c;
    }

    public a(int i10, byte[] bArr) {
        this.f96574a = i10;
        this.f96575b = org.bouncycastle.util.a.p(bArr);
    }

    private a(f0 f0Var) {
        if (f0Var.size() > 2) {
            throw new IllegalArgumentException("sequence size greater than 2");
        } else if (f0Var.size() == 2) {
            this.f96574a = t.Z(f0Var.c0(0)).i0();
            this.f96575b = org.bouncycastle.util.a.p(z.Z(f0Var.c0(1)).b0());
        } else if (f0Var.size() != 1) {
            this.f96574a = 256;
            this.f96575b = f96572c;
        } else if (f0Var.c0(0) instanceof t) {
            this.f96574a = t.Z(f0Var.c0(0)).i0();
            this.f96575b = f96572c;
        } else {
            this.f96574a = 256;
            this.f96575b = org.bouncycastle.util.a.p(z.Z(f0Var.c0(0)).b0());
        }
    }

    public static a K(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return org.bouncycastle.util.a.p(this.f96575b);
    }

    public int L() {
        return this.f96574a;
    }

    public c0 o() {
        i iVar = new i();
        if (this.f96574a != 256) {
            iVar.a(new t((long) this.f96574a));
        }
        if (this.f96575b.length != 0) {
            iVar.a(new f2(J()));
        }
        return new j2(iVar);
    }
}

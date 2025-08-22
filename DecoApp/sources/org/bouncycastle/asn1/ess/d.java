package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.h0;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class d extends w {

    /* renamed from: d  reason: collision with root package name */
    private static final b f96329d = new b(org.bouncycastle.asn1.nist.d.f96586c);

    /* renamed from: a  reason: collision with root package name */
    private b f96330a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f96331b;

    /* renamed from: c  reason: collision with root package name */
    private h0 f96332c;

    private d(f0 f0Var) {
        if (f0Var.size() <= 3) {
            int i10 = 0;
            if (f0Var.c0(0) instanceof z) {
                this.f96330a = f96329d;
            } else {
                this.f96330a = b.K(f0Var.c0(0).o());
                i10 = 1;
            }
            int i11 = i10 + 1;
            this.f96331b = z.Z(f0Var.c0(i10).o()).b0();
            if (f0Var.size() > i11) {
                this.f96332c = h0.J(f0Var.c0(i11));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public d(b bVar, byte[] bArr) {
        this(bVar, bArr, (h0) null);
    }

    public d(b bVar, byte[] bArr, h0 h0Var) {
        this.f96330a = bVar == null ? f96329d : bVar;
        this.f96331b = a.p(bArr);
        this.f96332c = h0Var;
    }

    public d(byte[] bArr) {
        this((b) null, bArr, (h0) null);
    }

    public d(byte[] bArr, h0 h0Var) {
        this((b) null, bArr, h0Var);
    }

    public static d L(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return a.p(this.f96331b);
    }

    public b K() {
        return this.f96330a;
    }

    public h0 Q() {
        return this.f96332c;
    }

    public c0 o() {
        i iVar = new i(3);
        if (!this.f96330a.equals(f96329d)) {
            iVar.a(this.f96330a);
        }
        iVar.a(new f2(this.f96331b).o());
        h0 h0Var = this.f96332c;
        if (h0Var != null) {
            iVar.a(h0Var);
        }
        return new j2(iVar);
    }
}

package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.h0;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.asn1.z;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private h f96333a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f96334b;

    private e(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        boolean z10 = f0Var.c0(0).o() instanceof z;
        h c02 = f0Var.c0(0);
        this.f96333a = z10 ? z.Z(c02) : t.L(c02);
        if (f0Var.size() > 1) {
            this.f96334b = h0.J(f0Var.c0(1));
        }
    }

    public e(b bVar, byte[] bArr) {
        this.f96333a = new t(bVar, bArr);
    }

    public e(b bVar, byte[] bArr, h0 h0Var) {
        this.f96333a = new t(bVar, bArr);
        this.f96334b = h0Var;
    }

    public static e L(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f96333a.o() instanceof z ? new b(org.bouncycastle.asn1.oiw.b.f96700i) : t.L(this.f96333a).J();
    }

    public byte[] K() {
        return this.f96333a.o() instanceof z ? ((z) this.f96333a.o()).b0() : t.L(this.f96333a).K();
    }

    public h0 Q() {
        return this.f96334b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96333a);
        h0 h0Var = this.f96334b;
        if (h0Var != null) {
            iVar.a(h0Var);
        }
        return new j2(iVar);
    }
}

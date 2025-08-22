package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.x509.b;

public class w extends org.bouncycastle.asn1.w {

    /* renamed from: d  reason: collision with root package name */
    public static final b f96879d;

    /* renamed from: e  reason: collision with root package name */
    public static final b f96880e;

    /* renamed from: f  reason: collision with root package name */
    public static final b f96881f = new b(s.f96813h5, new f2(new byte[0]));

    /* renamed from: a  reason: collision with root package name */
    private b f96882a;

    /* renamed from: b  reason: collision with root package name */
    private b f96883b;

    /* renamed from: c  reason: collision with root package name */
    private b f96884c;

    static {
        b bVar = new b(org.bouncycastle.asn1.oiw.b.f96700i, d2.f96091b);
        f96879d = bVar;
        f96880e = new b(s.f96810g5, bVar);
    }

    public w() {
        this.f96882a = f96879d;
        this.f96883b = f96880e;
        this.f96884c = f96881f;
    }

    private w(f0 f0Var) {
        this.f96882a = f96879d;
        this.f96883b = f96880e;
        this.f96884c = f96881f;
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            n0 n0Var = (n0) f0Var.c0(i10);
            int n10 = n0Var.n();
            if (n10 == 0) {
                this.f96882a = b.L(n0Var, true);
            } else if (n10 == 1) {
                this.f96883b = b.L(n0Var, true);
            } else if (n10 == 2) {
                this.f96884c = b.L(n0Var, true);
            } else {
                throw new IllegalArgumentException("unknown tag");
            }
        }
    }

    public w(b bVar, b bVar2, b bVar3) {
        this.f96882a = bVar;
        this.f96883b = bVar2;
        this.f96884c = bVar3;
    }

    public static w K(Object obj) {
        if (obj instanceof w) {
            return (w) obj;
        }
        if (obj != null) {
            return new w(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f96882a;
    }

    public b L() {
        return this.f96883b;
    }

    public b Q() {
        return this.f96884c;
    }

    public c0 o() {
        i iVar = new i(3);
        if (!this.f96882a.equals(f96879d)) {
            iVar.a(new n2(true, 0, (h) this.f96882a));
        }
        if (!this.f96883b.equals(f96880e)) {
            iVar.a(new n2(true, 1, (h) this.f96883b));
        }
        if (!this.f96884c.equals(f96881f)) {
            iVar.a(new n2(true, 2, (h) this.f96884c));
        }
        return new j2(iVar);
    }
}

package org.bouncycastle.asn1.icao;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class d extends w implements c {

    /* renamed from: e  reason: collision with root package name */
    public static final int f96434e = 16;

    /* renamed from: a  reason: collision with root package name */
    private t f96435a;

    /* renamed from: b  reason: collision with root package name */
    private b f96436b;

    /* renamed from: c  reason: collision with root package name */
    private b[] f96437c;

    /* renamed from: d  reason: collision with root package name */
    private e f96438d;

    private d(f0 f0Var) {
        this.f96435a = new t(0);
        if (f0Var == null || f0Var.size() == 0) {
            throw new IllegalArgumentException("null or empty sequence passed.");
        }
        Enumeration d02 = f0Var.d0();
        this.f96435a = t.Z(d02.nextElement());
        this.f96436b = b.K(d02.nextElement());
        f0 a02 = f0.a0(d02.nextElement());
        if (this.f96435a.d0(1)) {
            this.f96438d = e.J(d02.nextElement());
        }
        J(a02.size());
        this.f96437c = new b[a02.size()];
        for (int i10 = 0; i10 < a02.size(); i10++) {
            this.f96437c[i10] = b.L(a02.c0(i10));
        }
    }

    public d(b bVar, b[] bVarArr) {
        this.f96435a = new t(0);
        this.f96435a = new t(0);
        this.f96436b = bVar;
        this.f96437c = K(bVarArr);
        J(bVarArr.length);
    }

    public d(b bVar, b[] bVarArr, e eVar) {
        this.f96435a = new t(0);
        this.f96435a = new t(1);
        this.f96436b = bVar;
        this.f96437c = K(bVarArr);
        this.f96438d = eVar;
        J(bVarArr.length);
    }

    private void J(int i10) {
        if (i10 < 2 || i10 > 16) {
            throw new IllegalArgumentException("wrong size in DataGroupHashValues : not in (2..16)");
        }
    }

    private b[] K(b[] bVarArr) {
        int length = bVarArr.length;
        b[] bVarArr2 = new b[length];
        System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
        return bVarArr2;
    }

    public static d S(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public b[] L() {
        return K(this.f96437c);
    }

    public b Q() {
        return this.f96436b;
    }

    public int T() {
        return this.f96435a.i0();
    }

    public e V() {
        return this.f96438d;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f96435a);
        iVar.a(this.f96436b);
        iVar.a(new j2((h[]) this.f96437c));
        e eVar = this.f96438d;
        if (eVar != null) {
            iVar.a(eVar);
        }
        return new j2(iVar);
    }
}

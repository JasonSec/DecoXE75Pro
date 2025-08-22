package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class e0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private t[] f95706a;

    /* renamed from: b  reason: collision with root package name */
    private t[] f95707b;

    /* renamed from: c  reason: collision with root package name */
    private v[] f95708c;

    private e0(f0 f0Var) {
        this.f95706a = new t[f0Var.size()];
        this.f95707b = new t[f0Var.size()];
        this.f95708c = new v[f0Var.size()];
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            f0 a02 = f0.a0(f0Var.c0(i10));
            this.f95706a[i10] = t.Z(a02.c0(0));
            this.f95707b[i10] = t.Z(a02.c0(1));
            if (a02.size() > 2) {
                this.f95708c[i10] = v.J(a02.c0(2));
            }
        }
    }

    public e0(t tVar, t tVar2) {
        this(tVar, tVar2, (v) null);
    }

    public e0(t tVar, t tVar2, v vVar) {
        t[] tVarArr = new t[1];
        this.f95706a = tVarArr;
        t[] tVarArr2 = new t[1];
        this.f95707b = tVarArr2;
        v[] vVarArr = new v[1];
        this.f95708c = vVarArr;
        tVarArr[0] = tVar;
        tVarArr2[0] = tVar2;
        vVarArr[0] = vVar;
    }

    public static e0 L(Object obj) {
        if (obj instanceof e0) {
            return (e0) obj;
        }
        if (obj != null) {
            return new e0(f0.a0(obj));
        }
        return null;
    }

    public t J(int i10) {
        return this.f95706a[i10];
    }

    public t K(int i10) {
        return this.f95707b[i10];
    }

    public v Q(int i10) {
        return this.f95708c[i10];
    }

    public c0 o() {
        i iVar = new i(this.f95706a.length);
        for (int i10 = 0; i10 != this.f95706a.length; i10++) {
            i iVar2 = new i(3);
            iVar2.a(this.f95706a[i10]);
            iVar2.a(this.f95707b[i10]);
            v vVar = this.f95708c[i10];
            if (vVar != null) {
                iVar2.a(vVar);
            }
            iVar.a(new j2(iVar2));
        }
        return new j2(iVar);
    }

    public int size() {
        return this.f95706a.length;
    }
}

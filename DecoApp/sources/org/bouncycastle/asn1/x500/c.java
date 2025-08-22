package org.bouncycastle.asn1.x500;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private h0 f97143a;

    private c(h0 h0Var) {
        this.f97143a = h0Var;
    }

    public c(a aVar) {
        this.f97143a = new l2((h) aVar);
    }

    public c(y yVar, h hVar) {
        i iVar = new i(2);
        iVar.a(yVar);
        iVar.a(hVar);
        this.f97143a = new l2((h) new j2(iVar));
    }

    public c(a[] aVarArr) {
        this.f97143a = new l2((h[]) aVarArr);
    }

    public static c Q(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(h0.Z(obj));
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public int J(y[] yVarArr, int i10) {
        int size = this.f97143a.size();
        for (int i11 = 0; i11 < size; i11++) {
            yVarArr[i10 + i11] = a.J(this.f97143a.b0(i11)).K();
        }
        return size;
    }

    /* access modifiers changed from: package-private */
    public boolean K(y yVar) {
        int size = this.f97143a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (a.J(this.f97143a.b0(i10)).K().T(yVar)) {
                return true;
            }
        }
        return false;
    }

    public a L() {
        if (this.f97143a.size() == 0) {
            return null;
        }
        return a.J(this.f97143a.b0(0));
    }

    public a[] S() {
        int size = this.f97143a.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = a.J(this.f97143a.b0(i10));
        }
        return aVarArr;
    }

    public boolean T() {
        return this.f97143a.size() > 1;
    }

    public c0 o() {
        return this.f97143a;
    }

    public int size() {
        return this.f97143a.size();
    }
}

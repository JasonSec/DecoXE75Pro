package org.bouncycastle.asn1;

import java.io.IOException;

public class b3 extends h0 {

    /* renamed from: d  reason: collision with root package name */
    private int f95490d = -1;

    public b3() {
    }

    public b3(h hVar) {
        super(hVar);
    }

    public b3(i iVar) {
        super(iVar, false);
    }

    b3(boolean z10, h[] hVarArr) {
        super(z10, hVarArr);
    }

    public b3(h[] hVarArr) {
        super(hVarArr, false);
    }

    private int h0() throws IOException {
        if (this.f95490d < 0) {
            int i10 = 0;
            for (h o10 : this.f96414a) {
                i10 += o10.o().X().Q(true);
            }
            this.f95490d = i10;
        }
        return this.f95490d;
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.v(z10, 49);
        y2 g10 = b0Var.g();
        int length = this.f96414a.length;
        int i10 = 0;
        if (this.f95490d >= 0 || length > 16) {
            b0Var.m(h0());
            while (i10 < length) {
                g10.z(this.f96414a[i10].o(), true);
                i10++;
            }
            return;
        }
        c0[] c0VarArr = new c0[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            c0 X = this.f96414a[i12].o().X();
            c0VarArr[i12] = X;
            i11 += X.Q(true);
        }
        this.f95490d = i11;
        b0Var.m(i11);
        while (i10 < length) {
            g10.z(c0VarArr[i10], true);
            i10++;
        }
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        return b0.i(z10, h0());
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }
}

package com.google.zxing.qrcode.decoder;

import com.google.zxing.l;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f27522a;

    f(boolean z10) {
        this.f27522a = z10;
    }

    public void a(l[] lVarArr) {
        if (this.f27522a && lVarArr != null && lVarArr.length >= 3) {
            l lVar = lVarArr[0];
            lVarArr[0] = lVarArr[2];
            lVarArr[2] = lVar;
        }
    }

    public boolean b() {
        return this.f27522a;
    }
}

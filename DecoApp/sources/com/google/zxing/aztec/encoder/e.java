package com.google.zxing.aztec.encoder;

import com.google.zxing.common.a;
import kotlin.text.y;

final class e extends g {

    /* renamed from: c  reason: collision with root package name */
    private final short f26866c;

    /* renamed from: d  reason: collision with root package name */
    private final short f26867d;

    e(g gVar, int i10, int i11) {
        super(gVar);
        this.f26866c = (short) i10;
        this.f26867d = (short) i11;
    }

    /* access modifiers changed from: package-private */
    public void c(a aVar, byte[] bArr) {
        aVar.d(this.f26866c, this.f26867d);
    }

    public String toString() {
        short s10 = this.f26866c;
        short s11 = this.f26867d;
        short s12 = (s10 & ((1 << s11) - 1)) | (1 << s11);
        return "<" + Integer.toBinaryString(s12 | (1 << this.f26867d)).substring(1) + y.f92899f;
    }
}

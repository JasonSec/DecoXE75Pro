package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.a;
import com.google.zxing.k;

final class w {

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f27372c = {1, 1, 2};

    /* renamed from: a  reason: collision with root package name */
    private final u f27373a = new u();

    /* renamed from: b  reason: collision with root package name */
    private final v f27374b = new v();

    w() {
    }

    /* access modifiers changed from: package-private */
    public k a(int i10, a aVar, int i11) throws NotFoundException {
        int[] n10 = x.n(aVar, i11, false, f27372c);
        try {
            return this.f27374b.b(i10, aVar, n10);
        } catch (ReaderException unused) {
            return this.f27373a.b(i10, aVar, n10);
        }
    }
}

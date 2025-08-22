package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

abstract class f extends i {

    /* renamed from: d  reason: collision with root package name */
    private static final int f27339d = 5;

    /* renamed from: e  reason: collision with root package name */
    private static final int f27340e = 15;

    f(a aVar) {
        super(aVar);
    }

    public String d() throws NotFoundException {
        if (c().n() == 60) {
            StringBuilder sb2 = new StringBuilder();
            f(sb2, 5);
            j(sb2, 45, 15);
            return sb2.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}

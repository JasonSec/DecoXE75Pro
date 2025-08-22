package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

final class c extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final int f27329d = 8;

    /* renamed from: e  reason: collision with root package name */
    private static final int f27330e = 2;

    c(a aVar) {
        super(aVar);
    }

    public String d() throws NotFoundException, FormatException {
        if (c().n() >= 48) {
            StringBuilder sb2 = new StringBuilder();
            f(sb2, 8);
            int f10 = b().f(48, 2);
            sb2.append("(392");
            sb2.append(f10);
            sb2.append(')');
            sb2.append(b().c(50, (String) null).b());
            return sb2.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}

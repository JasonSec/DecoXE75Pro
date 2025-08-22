package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

final class d extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final int f27331d = 8;

    /* renamed from: e  reason: collision with root package name */
    private static final int f27332e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final int f27333f = 10;

    d(a aVar) {
        super(aVar);
    }

    public String d() throws NotFoundException, FormatException {
        if (c().n() >= 48) {
            StringBuilder sb2 = new StringBuilder();
            f(sb2, 8);
            int f10 = b().f(48, 2);
            sb2.append("(393");
            sb2.append(f10);
            sb2.append(')');
            int f11 = b().f(50, 10);
            if (f11 / 100 == 0) {
                sb2.append('0');
            }
            if (f11 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(f11);
            sb2.append(b().c(60, (String) null).b());
            return sb2.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}

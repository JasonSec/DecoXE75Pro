package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.common.a;

final class b extends f {
    b(a aVar) {
        super(aVar);
    }

    /* access modifiers changed from: protected */
    public void h(StringBuilder sb2, int i10) {
        sb2.append(i10 < 10000 ? "(3202)" : "(3203)");
    }

    /* access modifiers changed from: protected */
    public int i(int i10) {
        return i10 < 10000 ? i10 : i10 - 10000;
    }
}

package org.bouncycastle.pqc.crypto.newhope;

import org.bouncycastle.crypto.params.c;
import org.bouncycastle.util.a;

public class g extends c {

    /* renamed from: b  reason: collision with root package name */
    final short[] f101625b;

    public g(short[] sArr) {
        super(true);
        this.f101625b = a.w(sArr);
    }

    public short[] f() {
        return a.w(this.f101625b);
    }
}

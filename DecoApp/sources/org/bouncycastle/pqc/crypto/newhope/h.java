package org.bouncycastle.pqc.crypto.newhope;

import org.bouncycastle.crypto.params.c;
import org.bouncycastle.util.a;

public class h extends c {

    /* renamed from: b  reason: collision with root package name */
    final byte[] f101626b;

    public h(byte[] bArr) {
        super(false);
        this.f101626b = a.p(bArr);
    }

    public byte[] f() {
        return a.p(this.f101626b);
    }
}

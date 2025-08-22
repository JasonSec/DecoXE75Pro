package org.bouncycastle.pqc.crypto.qtesla;

import org.bouncycastle.crypto.params.c;
import org.bouncycastle.util.a;

public final class f extends c {

    /* renamed from: b  reason: collision with root package name */
    private int f101664b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f101665c;

    public f(int i10, byte[] bArr) {
        super(false);
        if (bArr.length == g.c(i10)) {
            this.f101664b = i10;
            this.f101665c = a.p(bArr);
            return;
        }
        throw new IllegalArgumentException("invalid key size for security category");
    }

    public byte[] f() {
        return a.p(this.f101665c);
    }

    public int g() {
        return this.f101664b;
    }
}

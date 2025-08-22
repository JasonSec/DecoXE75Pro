package org.bouncycastle.pqc.crypto.qtesla;

import org.bouncycastle.crypto.params.c;
import org.bouncycastle.util.a;

public final class e extends c {

    /* renamed from: b  reason: collision with root package name */
    private int f101662b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f101663c;

    public e(int i10, byte[] bArr) {
        super(true);
        if (bArr.length == g.b(i10)) {
            this.f101662b = i10;
            this.f101663c = a.p(bArr);
            return;
        }
        throw new IllegalArgumentException("invalid key size for security category");
    }

    public byte[] f() {
        return a.p(this.f101663c);
    }

    public int g() {
        return this.f101662b;
    }
}

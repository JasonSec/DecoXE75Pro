package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.util.a;

public class i extends h {

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f101811e;

    public i(byte[] bArr) {
        super(true, (String) null);
        this.f101811e = a.p(bArr);
    }

    public i(byte[] bArr, String str) {
        super(true, str);
        this.f101811e = a.p(bArr);
    }

    public byte[] g() {
        return a.p(this.f101811e);
    }
}

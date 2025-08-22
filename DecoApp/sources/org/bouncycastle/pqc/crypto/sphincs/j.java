package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.util.a;

public class j extends h {

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f101812e;

    public j(byte[] bArr) {
        super(false, (String) null);
        this.f101812e = a.p(bArr);
    }

    public j(byte[] bArr, String str) {
        super(false, str);
        this.f101812e = a.p(bArr);
    }

    public byte[] g() {
        return a.p(this.f101812e);
    }
}

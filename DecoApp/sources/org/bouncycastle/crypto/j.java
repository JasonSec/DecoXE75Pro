package org.bouncycastle.crypto;

import java.security.SecureRandom;

public class j {

    /* renamed from: a  reason: collision with root package name */
    protected SecureRandom f34652a;

    /* renamed from: b  reason: collision with root package name */
    protected int f34653b;

    public byte[] a() {
        byte[] bArr = new byte[this.f34653b];
        this.f34652a.nextBytes(bArr);
        return bArr;
    }

    public void b(y yVar) {
        this.f34652a = yVar.a();
        this.f34653b = (yVar.b() + 7) / 8;
    }
}

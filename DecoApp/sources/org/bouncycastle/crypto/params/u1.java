package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class u1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private k f51159a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f51160b;

    public u1(k kVar, byte[] bArr) {
        this.f51159a = kVar;
        this.f51160b = bArr;
    }

    public byte[] a() {
        return this.f51160b;
    }

    public k b() {
        return this.f51159a;
    }
}

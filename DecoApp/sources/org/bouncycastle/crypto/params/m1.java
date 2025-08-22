package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.r;

public class m1 implements r {

    /* renamed from: a  reason: collision with root package name */
    byte[] f51090a;

    /* renamed from: b  reason: collision with root package name */
    byte[] f51091b;

    public m1(byte[] bArr, byte[] bArr2) {
        this.f51091b = bArr;
        this.f51090a = bArr2;
    }

    public byte[] a() {
        return this.f51090a;
    }

    public byte[] b() {
        return this.f51091b;
    }
}

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class v1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51166a;

    /* renamed from: b  reason: collision with root package name */
    private k f51167b;

    public v1(k kVar, byte[] bArr) {
        this(kVar, bArr, 0, bArr.length);
    }

    public v1(k kVar, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f51166a = bArr2;
        this.f51167b = kVar;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    public byte[] a() {
        return this.f51166a;
    }

    public k b() {
        return this.f51167b;
    }
}

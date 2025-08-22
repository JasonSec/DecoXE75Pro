package org.bouncycastle.crypto.params;

public class a2 extends n1 {

    /* renamed from: b  reason: collision with root package name */
    private int f50940b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a2(byte[] bArr) {
        this(bArr, bArr.length > 128 ? 1024 : bArr.length * 8);
    }

    public a2(byte[] bArr, int i10) {
        super(bArr);
        this.f50940b = i10;
    }

    public int b() {
        return this.f50940b;
    }
}

package oe;

import com.tplink.security.cipher.SecEncryptor;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final com.tplink.security.cipher.a f67427a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f67428b;

    public a(SecEncryptor secEncryptor, byte[] bArr, byte[] bArr2) {
        this.f67427a = new com.tplink.security.cipher.a(secEncryptor, bArr2);
        this.f67428b = bArr;
    }

    public byte[] a() {
        return this.f67428b;
    }

    public com.tplink.security.cipher.a b() {
        return this.f67427a;
    }
}

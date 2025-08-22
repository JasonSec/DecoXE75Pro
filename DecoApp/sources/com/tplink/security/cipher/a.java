package com.tplink.security.cipher;

import com.tplink.security.cipher.SecEncryptor;
import com.tplink.security.exception.SecException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final SecEncryptor f57441a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f57442b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f57443c;

    public a(SecEncryptor secEncryptor, byte[] bArr) {
        this.f57441a = secEncryptor;
        byte[] buildKey = secEncryptor.buildKey(bArr);
        byte[] buildNonce = secEncryptor.buildNonce(bArr);
        this.f57442b = Arrays.copyOfRange(buildKey, 0, Math.min(buildKey.length, secEncryptor.getKeyLength()));
        this.f57443c = Arrays.copyOfRange(buildNonce, 0, secEncryptor.getNonceLength());
    }

    private byte[] c() {
        return this.f57442b;
    }

    private byte[] d(int i10) {
        ByteBuffer allocate = ByteBuffer.allocate(this.f57443c.length);
        byte[] bArr = this.f57443c;
        return allocate.put(Arrays.copyOfRange(bArr, 0, bArr.length - 4)).order(ByteOrder.BIG_ENDIAN).putInt(i10).array();
    }

    public byte[] a(byte[] bArr, int i10) {
        if (bArr.length >= 16) {
            return this.f57441a.decrypt(c(), d(i10), new SecEncryptor.a(Arrays.copyOfRange(bArr, 0, bArr.length - 16), Arrays.copyOfRange(bArr, bArr.length - 16, bArr.length)));
        }
        throw new SecException(-3002);
    }

    public SecEncryptor.a b(byte[] bArr, int i10) {
        return this.f57441a.encrypt(c(), d(i10), bArr);
    }
}

package org.bouncycastle.crypto.params;

import dp.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.rfc7748.a;

public final class m2 extends c {

    /* renamed from: c  reason: collision with root package name */
    public static final int f51092c = 32;

    /* renamed from: d  reason: collision with root package name */
    public static final int f51093d = 32;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f51094b;

    public m2(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[32];
        this.f51094b = bArr;
        if (32 != c.g(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of X25519 private key");
        }
    }

    public m2(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.f51094b = bArr;
        a.d(secureRandom, bArr);
    }

    public m2(byte[] bArr) {
        this(i(bArr), 0);
    }

    public m2(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.f51094b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }

    private static byte[] i(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void f(byte[] bArr, int i10) {
        System.arraycopy(this.f51094b, 0, bArr, i10, 32);
    }

    public n2 g() {
        byte[] bArr = new byte[32];
        a.e(this.f51094b, 0, bArr, 0);
        return new n2(bArr, 0);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.p(this.f51094b);
    }

    public void h(n2 n2Var, byte[] bArr, int i10) {
        byte[] bArr2 = new byte[32];
        n2Var.f(bArr2, 0);
        if (!a.a(this.f51094b, 0, bArr2, 0, bArr, i10)) {
            throw new IllegalStateException("X25519 agreement failed");
        }
    }
}

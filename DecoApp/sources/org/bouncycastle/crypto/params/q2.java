package org.bouncycastle.crypto.params;

import dp.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.a;

public final class q2 extends c {

    /* renamed from: c  reason: collision with root package name */
    public static final int f51127c = 56;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f51128b;

    public q2(InputStream inputStream) throws IOException {
        super(false);
        byte[] bArr = new byte[56];
        this.f51128b = bArr;
        if (56 != c.g(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of X448 public key");
        }
    }

    public q2(byte[] bArr) {
        this(g(bArr), 0);
    }

    public q2(byte[] bArr, int i10) {
        super(false);
        byte[] bArr2 = new byte[56];
        this.f51128b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 56);
    }

    private static byte[] g(byte[] bArr) {
        if (bArr.length == 56) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 56");
    }

    public void f(byte[] bArr, int i10) {
        System.arraycopy(this.f51128b, 0, bArr, i10, 56);
    }

    public byte[] getEncoded() {
        return a.p(this.f51128b);
    }
}

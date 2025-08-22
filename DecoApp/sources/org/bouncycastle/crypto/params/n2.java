package org.bouncycastle.crypto.params;

import dp.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.a;

public final class n2 extends c {

    /* renamed from: c  reason: collision with root package name */
    public static final int f51097c = 32;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f51098b;

    public n2(InputStream inputStream) throws IOException {
        super(false);
        byte[] bArr = new byte[32];
        this.f51098b = bArr;
        if (32 != c.g(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of X25519 public key");
        }
    }

    public n2(byte[] bArr) {
        this(g(bArr), 0);
    }

    public n2(byte[] bArr, int i10) {
        super(false);
        byte[] bArr2 = new byte[32];
        this.f51098b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }

    private static byte[] g(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void f(byte[] bArr, int i10) {
        System.arraycopy(this.f51098b, 0, bArr, i10, 32);
    }

    public byte[] getEncoded() {
        return a.p(this.f51098b);
    }
}

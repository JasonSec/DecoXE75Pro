package org.bouncycastle.crypto.params;

import dp.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.a;

public final class s0 extends c {

    /* renamed from: c  reason: collision with root package name */
    public static final int f51143c = 57;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f51144b;

    public s0(InputStream inputStream) throws IOException {
        super(false);
        byte[] bArr = new byte[57];
        this.f51144b = bArr;
        if (57 != c.g(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of Ed448 public key");
        }
    }

    public s0(byte[] bArr) {
        this(g(bArr), 0);
    }

    public s0(byte[] bArr, int i10) {
        super(false);
        byte[] bArr2 = new byte[57];
        this.f51144b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 57);
    }

    private static byte[] g(byte[] bArr) {
        if (bArr.length == 57) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 57");
    }

    public void f(byte[] bArr, int i10) {
        System.arraycopy(this.f51144b, 0, bArr, i10, 57);
    }

    public byte[] getEncoded() {
        return a.p(this.f51144b);
    }
}

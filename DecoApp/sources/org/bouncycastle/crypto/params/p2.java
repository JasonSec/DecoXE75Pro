package org.bouncycastle.crypto.params;

import dp.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import org.bouncycastle.util.a;

public final class p2 extends c {

    /* renamed from: c  reason: collision with root package name */
    public static final int f51114c = 56;

    /* renamed from: d  reason: collision with root package name */
    public static final int f51115d = 56;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f51116b;

    public p2(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[56];
        this.f51116b = bArr;
        if (56 != c.g(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of X448 private key");
        }
    }

    public p2(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[56];
        this.f51116b = bArr;
        org.bouncycastle.math.ec.rfc7748.c.d(secureRandom, bArr);
    }

    public p2(byte[] bArr) {
        this(i(bArr), 0);
    }

    public p2(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[56];
        this.f51116b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 56);
    }

    private static byte[] i(byte[] bArr) {
        if (bArr.length == 56) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 56");
    }

    public void f(byte[] bArr, int i10) {
        System.arraycopy(this.f51116b, 0, bArr, i10, 56);
    }

    public q2 g() {
        byte[] bArr = new byte[56];
        org.bouncycastle.math.ec.rfc7748.c.e(this.f51116b, 0, bArr, 0);
        return new q2(bArr, 0);
    }

    public byte[] getEncoded() {
        return a.p(this.f51116b);
    }

    public void h(q2 q2Var, byte[] bArr, int i10) {
        byte[] bArr2 = new byte[56];
        q2Var.f(bArr2, 0);
        if (!org.bouncycastle.math.ec.rfc7748.c.a(this.f51116b, 0, bArr2, 0, bArr, i10)) {
            throw new IllegalStateException("X448 agreement failed");
        }
    }
}

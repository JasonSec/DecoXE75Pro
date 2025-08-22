package org.bouncycastle.crypto.params;

import dp.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.rfc8032.b;
import org.bouncycastle.util.a;

public final class r0 extends c {

    /* renamed from: d  reason: collision with root package name */
    public static final int f51130d = 57;

    /* renamed from: e  reason: collision with root package name */
    public static final int f51131e = 114;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f51132b;

    /* renamed from: c  reason: collision with root package name */
    private s0 f51133c;

    public r0(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[57];
        this.f51132b = bArr;
        if (57 != c.g(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of Ed448 private key");
        }
    }

    public r0(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[57];
        this.f51132b = bArr;
        b.u(secureRandom, bArr);
    }

    public r0(byte[] bArr) {
        this(j(bArr), 0);
    }

    public r0(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[57];
        this.f51132b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 57);
    }

    private static byte[] j(byte[] bArr) {
        if (bArr.length == 57) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 57");
    }

    public void f(byte[] bArr, int i10) {
        System.arraycopy(this.f51132b, 0, bArr, i10, 57);
    }

    public s0 g() {
        s0 s0Var;
        synchronized (this.f51132b) {
            if (this.f51133c == null) {
                byte[] bArr = new byte[57];
                b.v(this.f51132b, 0, bArr, 0);
                this.f51133c = new s0(bArr, 0);
            }
            s0Var = this.f51133c;
        }
        return s0Var;
    }

    public byte[] getEncoded() {
        return a.p(this.f51132b);
    }

    public void h(int i10, s0 s0Var, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        i(i10, bArr, bArr2, i11, i12, bArr3, i13);
    }

    public void i(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        int i14 = i10;
        byte[] bArr4 = new byte[57];
        g().f(bArr4, 0);
        if (i14 == 0) {
            int i15 = i12;
            b.Y(this.f51132b, 0, bArr4, 0, bArr, bArr2, i11, i12, bArr3, i13);
        } else if (i14 != 1) {
            throw new IllegalArgumentException("algorithm");
        } else if (64 == i12) {
            b.b0(this.f51132b, 0, bArr4, 0, bArr, bArr2, i11, bArr3, i13);
        } else {
            throw new IllegalArgumentException("msgLen");
        }
    }
}

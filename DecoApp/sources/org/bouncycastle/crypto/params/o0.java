package org.bouncycastle.crypto.params;

import dp.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.rfc8032.a;

public final class o0 extends c {

    /* renamed from: d  reason: collision with root package name */
    public static final int f51102d = 32;

    /* renamed from: e  reason: collision with root package name */
    public static final int f51103e = 64;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f51104b;

    /* renamed from: c  reason: collision with root package name */
    private p0 f51105c;

    public o0(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[32];
        this.f51104b = bArr;
        if (32 != c.g(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of Ed25519 private key");
        }
    }

    public o0(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.f51104b = bArr;
        a.t(secureRandom, bArr);
    }

    public o0(byte[] bArr) {
        this(j(bArr), 0);
    }

    public o0(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.f51104b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }

    private static byte[] j(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void f(byte[] bArr, int i10) {
        System.arraycopy(this.f51104b, 0, bArr, i10, 32);
    }

    public p0 g() {
        p0 p0Var;
        synchronized (this.f51104b) {
            if (this.f51105c == null) {
                byte[] bArr = new byte[32];
                a.u(this.f51104b, 0, bArr, 0);
                this.f51105c = new p0(bArr, 0);
            }
            p0Var = this.f51105c;
        }
        return p0Var;
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.p(this.f51104b);
    }

    public void h(int i10, p0 p0Var, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        i(i10, bArr, bArr2, i11, i12, bArr3, i13);
    }

    public void i(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        int i14 = i10;
        byte[] bArr4 = new byte[32];
        g().f(bArr4, 0);
        if (i14 == 0) {
            int i15 = i12;
            if (bArr == null) {
                a.h0(this.f51104b, 0, bArr4, 0, bArr2, i11, i12, bArr3, i13);
                return;
            }
            throw new IllegalArgumentException("ctx");
        } else if (i14 == 1) {
            int i16 = i12;
            a.i0(this.f51104b, 0, bArr4, 0, bArr, bArr2, i11, i12, bArr3, i13);
        } else if (i14 != 2) {
            throw new IllegalArgumentException("algorithm");
        } else if (64 == i12) {
            a.l0(this.f51104b, 0, bArr4, 0, bArr, bArr2, i11, bArr3, i13);
        } else {
            throw new IllegalArgumentException("msgLen");
        }
    }
}

package org.bouncycastle.oer;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import pe.h;

public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f100534c = {Byte.MIN_VALUE, h.J, 32, 16, 8, 4, 2, 1};

    /* renamed from: a  reason: collision with root package name */
    byte[] f100535a = new byte[1];

    /* renamed from: b  reason: collision with root package name */
    int f100536b = 0;

    public void a() {
        int i10 = this.f100536b;
        this.f100536b = i10 + (i10 % 8);
    }

    public int b(OutputStream outputStream) throws IOException {
        int i10 = this.f100536b;
        int i11 = (i10 + (i10 % 8)) / 8;
        outputStream.write(this.f100535a, 0, i11);
        outputStream.flush();
        return i11;
    }

    public void c(int i10) {
        boolean z10 = false;
        for (int i11 = 4; i11 >= 0; i11--) {
            if (!z10 && (-33554432 & i10) != 0) {
                z10 = true;
            }
            if (z10) {
                f(i11).h((long) i10, 32, 7);
            }
            i10 <<= 7;
        }
    }

    public void d(BigInteger bigInteger) {
        int bitLength = (bigInteger.bitLength() + (bigInteger.bitLength() % 8)) / 8;
        int i10 = bitLength * 8;
        BigInteger shiftLeft = BigInteger.valueOf(254).shiftLeft(i10);
        boolean z10 = false;
        while (bitLength >= 0) {
            if (!z10 && bigInteger.and(shiftLeft).compareTo(BigInteger.ZERO) != 0) {
                z10 = true;
            }
            if (z10) {
                f(bitLength).h((long) bigInteger.and(shiftLeft).shiftRight(i10 - 8).intValue(), 8, 7);
            }
            bigInteger = bigInteger.shiftLeft(7);
            bitLength--;
        }
    }

    public int e(OutputStream outputStream) throws IOException {
        int i10 = this.f100536b;
        int i11 = (i10 + (i10 % 8)) / 8;
        outputStream.write(this.f100535a, 0, i11);
        outputStream.flush();
        i();
        return i11;
    }

    public a f(int i10) {
        int i11 = this.f100536b;
        int i12 = i11 / 8;
        byte[] bArr = this.f100535a;
        if (i12 >= bArr.length) {
            byte[] bArr2 = new byte[(bArr.length + 4)];
            System.arraycopy(bArr, 0, bArr2, 0, i11 / 8);
            org.bouncycastle.util.a.n(this.f100535a);
            this.f100535a = bArr2;
        }
        if (i10 == 0) {
            byte[] bArr3 = this.f100535a;
            int i13 = this.f100536b;
            int i14 = i13 / 8;
            bArr3[i14] = (byte) ((~f100534c[i13 % 8]) & bArr3[i14]);
        } else {
            byte[] bArr4 = this.f100535a;
            int i15 = this.f100536b;
            int i16 = i15 / 8;
            bArr4[i16] = (byte) (f100534c[i15 % 8] | bArr4[i16]);
        }
        this.f100536b++;
        return this;
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        i();
        super.finalize();
    }

    public a g(long j10, int i10) {
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            f(((1 << i11) & j10) > 0 ? 1 : 0);
        }
        return this;
    }

    public a h(long j10, int i10, int i11) {
        for (int i12 = i10 - 1; i12 >= i10 - i11; i12--) {
            f(((1 << i12) & j10) != 0 ? 1 : 0);
        }
        return this;
    }

    public void i() {
        org.bouncycastle.util.a.n(this.f100535a);
        this.f100536b = 0;
    }
}

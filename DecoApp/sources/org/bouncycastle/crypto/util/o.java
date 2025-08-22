package org.bouncycastle.crypto.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.math.BigInteger;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;

class o {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f67733a;

    /* renamed from: b  reason: collision with root package name */
    private int f67734b = 0;

    public o(byte[] bArr) {
        this.f67733a = bArr;
    }

    public o(byte[] bArr, byte[] bArr2) {
        int i10 = 0;
        this.f67733a = bArr2;
        while (i10 != bArr.length) {
            if (bArr[i10] == bArr2[i10]) {
                i10++;
            } else {
                throw new IllegalArgumentException("magic-number incorrect");
            }
        }
        this.f67734b += bArr.length;
    }

    public byte[] a() {
        return a.p(this.f67733a);
    }

    public boolean b() {
        return this.f67734b < this.f67733a.length;
    }

    public BigInteger c() {
        int h10 = h();
        int i10 = this.f67734b;
        int i11 = i10 + h10;
        byte[] bArr = this.f67733a;
        if (i11 <= bArr.length) {
            int i12 = h10 + i10;
            this.f67734b = i12;
            return new BigInteger(1, a.W(bArr, i10, i12));
        }
        throw new IllegalArgumentException("not enough data for big num");
    }

    public byte[] d() {
        int h10 = h();
        if (h10 == 0) {
            return new byte[0];
        }
        int i10 = this.f67734b;
        byte[] bArr = this.f67733a;
        if (i10 <= bArr.length - h10) {
            int i11 = h10 + i10;
            this.f67734b = i11;
            return a.W(bArr, i10, i11);
        }
        throw new IllegalArgumentException("not enough data for block");
    }

    public byte[] e() {
        return f(8);
    }

    public byte[] f(int i10) {
        byte b10;
        int h10 = h();
        if (h10 == 0) {
            return new byte[0];
        }
        int i11 = this.f67734b;
        byte[] bArr = this.f67733a;
        if (i11 > bArr.length - h10) {
            throw new IllegalArgumentException("not enough data for block");
        } else if (h10 % i10 == 0) {
            int i12 = i11 + h10;
            this.f67734b = i12;
            if (h10 > 0 && (b10 = bArr[i12 - 1] & 255) > 0 && b10 < i10) {
                i12 -= b10;
                int i13 = 1;
                int i14 = i12;
                while (i13 <= b10) {
                    if (i13 == (this.f67733a[i14] & 255)) {
                        i13++;
                        i14++;
                    } else {
                        throw new IllegalArgumentException("incorrect padding");
                    }
                }
            }
            return a.W(this.f67733a, i11, i12);
        } else {
            throw new IllegalArgumentException("missing padding");
        }
    }

    public String g() {
        return Strings.c(d());
    }

    public int h() {
        int i10 = this.f67734b;
        byte[] bArr = this.f67733a;
        if (i10 <= bArr.length - 4) {
            int i11 = i10 + 1;
            int i12 = i11 + 1;
            byte b10 = ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i11] & 255) << 16);
            int i13 = i12 + 1;
            byte b11 = b10 | ((bArr[i12] & 255) << 8);
            this.f67734b = i13 + 1;
            return b11 | (bArr[i13] & 255);
        }
        throw new IllegalArgumentException("4 bytes for U32 exceeds buffer.");
    }

    public void i() {
        int h10 = h();
        int i10 = this.f67734b;
        if (i10 <= this.f67733a.length - h10) {
            this.f67734b = i10 + h10;
            return;
        }
        throw new IllegalArgumentException("not enough data for block");
    }
}

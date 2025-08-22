package org.bouncycastle.asn1;

import dp.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

class g3 extends l3 {

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f96366e = new byte[0];

    /* renamed from: c  reason: collision with root package name */
    private final int f96367c;

    /* renamed from: d  reason: collision with root package name */
    private int f96368d;

    g3(InputStream inputStream, int i10, int i11) {
        super(inputStream, i11);
        if (i10 <= 0) {
            if (i10 >= 0) {
                c(true);
            } else {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
        }
        this.f96367c = i10;
        this.f96368d = i10;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f96368d;
    }

    /* access modifiers changed from: package-private */
    public void g(byte[] bArr) throws IOException {
        int i10 = this.f96368d;
        if (i10 != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        } else if (i10 != 0) {
            int a10 = a();
            int i11 = this.f96368d;
            if (i11 < a10) {
                int h10 = i11 - c.h(this.f96512a, bArr, 0, bArr.length);
                this.f96368d = h10;
                if (h10 == 0) {
                    c(true);
                    return;
                }
                throw new EOFException("DEF length " + this.f96367c + " object truncated by " + this.f96368d);
            }
            throw new IOException("corrupted stream - out of bounds length found: " + this.f96368d + " >= " + a10);
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] h() throws IOException {
        if (this.f96368d == 0) {
            return f96366e;
        }
        int a10 = a();
        int i10 = this.f96368d;
        if (i10 < a10) {
            byte[] bArr = new byte[i10];
            int h10 = i10 - c.h(this.f96512a, bArr, 0, i10);
            this.f96368d = h10;
            if (h10 == 0) {
                c(true);
                return bArr;
            }
            throw new EOFException("DEF length " + this.f96367c + " object truncated by " + this.f96368d);
        }
        throw new IOException("corrupted stream - out of bounds length found: " + this.f96368d + " >= " + a10);
    }

    public int read() throws IOException {
        if (this.f96368d == 0) {
            return -1;
        }
        int read = this.f96512a.read();
        if (read >= 0) {
            int i10 = this.f96368d - 1;
            this.f96368d = i10;
            if (i10 == 0) {
                c(true);
            }
            return read;
        }
        throw new EOFException("DEF length " + this.f96367c + " object truncated by " + this.f96368d);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f96368d;
        if (i12 == 0) {
            return -1;
        }
        int read = this.f96512a.read(bArr, i10, Math.min(i11, i12));
        if (read >= 0) {
            int i13 = this.f96368d - read;
            this.f96368d = i13;
            if (i13 == 0) {
                c(true);
            }
            return read;
        }
        throw new EOFException("DEF length " + this.f96367c + " object truncated by " + this.f96368d);
    }
}

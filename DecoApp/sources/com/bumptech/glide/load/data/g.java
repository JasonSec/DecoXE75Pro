package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class g extends FilterInputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final int f18649c = 2;

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f18650d;

    /* renamed from: e  reason: collision with root package name */
    private static final int f18651e;

    /* renamed from: f  reason: collision with root package name */
    private static final int f18652f;

    /* renamed from: a  reason: collision with root package name */
    private final byte f18653a;

    /* renamed from: b  reason: collision with root package name */
    private int f18654b;

    static {
        byte[] bArr = {-1, -31, 0, BinaryMemcacheOpcodes.TOUCH, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f18650d = bArr;
        int length = bArr.length;
        f18651e = length;
        f18652f = length + 2;
    }

    public g(InputStream inputStream, int i10) {
        super(inputStream);
        if (i10 < -1 || i10 > 8) {
            throw new IllegalArgumentException("Cannot add invalid orientation: " + i10);
        }
        this.f18653a = (byte) i10;
    }

    public void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    public boolean markSupported() {
        return false;
    }

    public int read() throws IOException {
        int i10;
        int i11 = this.f18654b;
        int read = (i11 < 2 || i11 > (i10 = f18652f)) ? super.read() : i11 == i10 ? this.f18653a : f18650d[i11 - 2] & 255;
        if (read != -1) {
            this.f18654b++;
        }
        return read;
    }

    public int read(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.f18654b;
        int i14 = f18652f;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f18653a;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int min = Math.min(i14 - i13, i11);
            System.arraycopy(f18650d, this.f18654b - 2, bArr, i10, min);
            i12 = min;
        }
        if (i12 > 0) {
            this.f18654b += i12;
        }
        return i12;
    }

    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    public long skip(long j10) throws IOException {
        long skip = super.skip(j10);
        if (skip > 0) {
            this.f18654b = (int) (((long) this.f18654b) + skip);
        }
        return skip;
    }
}

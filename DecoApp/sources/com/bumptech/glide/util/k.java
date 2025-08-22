package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class k extends FilterInputStream {

    /* renamed from: b  reason: collision with root package name */
    private static final int f19841b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private static final int f19842c = -1;

    /* renamed from: a  reason: collision with root package name */
    private int f19843a = Integer.MIN_VALUE;

    public k(@NonNull InputStream inputStream) {
        super(inputStream);
    }

    private long a(long j10) {
        int i10 = this.f19843a;
        if (i10 == 0) {
            return -1;
        }
        return (i10 == Integer.MIN_VALUE || j10 <= ((long) i10)) ? j10 : (long) i10;
    }

    private void c(long j10) {
        int i10 = this.f19843a;
        if (i10 != Integer.MIN_VALUE && j10 != -1) {
            this.f19843a = (int) (((long) i10) - j10);
        }
    }

    public int available() throws IOException {
        int i10 = this.f19843a;
        return i10 == Integer.MIN_VALUE ? super.available() : Math.min(i10, super.available());
    }

    public synchronized void mark(int i10) {
        super.mark(i10);
        this.f19843a = i10;
    }

    public int read() throws IOException {
        if (a(1) == -1) {
            return -1;
        }
        int read = super.read();
        c(1);
        return read;
    }

    public int read(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        int a10 = (int) a((long) i11);
        if (a10 == -1) {
            return -1;
        }
        int read = super.read(bArr, i10, a10);
        c((long) read);
        return read;
    }

    public synchronized void reset() throws IOException {
        super.reset();
        this.f19843a = Integer.MIN_VALUE;
    }

    public long skip(long j10) throws IOException {
        long a10 = a(j10);
        if (a10 == -1) {
            return 0;
        }
        long skip = super.skip(a10);
        c(skip);
        return skip;
    }
}

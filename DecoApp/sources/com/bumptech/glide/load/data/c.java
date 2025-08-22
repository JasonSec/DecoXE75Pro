package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.io.IOException;
import java.io.OutputStream;

public final class c extends OutputStream {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f18642a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f18643b;

    /* renamed from: c  reason: collision with root package name */
    private b f18644c;

    /* renamed from: d  reason: collision with root package name */
    private int f18645d;

    public c(@NonNull OutputStream outputStream, @NonNull b bVar) {
        this(outputStream, bVar, 65536);
    }

    @VisibleForTesting
    c(@NonNull OutputStream outputStream, b bVar, int i10) {
        this.f18642a = outputStream;
        this.f18644c = bVar;
        this.f18643b = (byte[]) bVar.c(i10, byte[].class);
    }

    private void a() throws IOException {
        int i10 = this.f18645d;
        if (i10 > 0) {
            this.f18642a.write(this.f18643b, 0, i10);
            this.f18645d = 0;
        }
    }

    private void c() throws IOException {
        if (this.f18645d == this.f18643b.length) {
            a();
        }
    }

    private void release() {
        byte[] bArr = this.f18643b;
        if (bArr != null) {
            this.f18644c.e(bArr);
            this.f18643b = null;
        }
    }

    /* JADX INFO: finally extract failed */
    public void close() throws IOException {
        try {
            flush();
            this.f18642a.close();
            release();
        } catch (Throwable th2) {
            this.f18642a.close();
            throw th2;
        }
    }

    public void flush() throws IOException {
        a();
        this.f18642a.flush();
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f18643b;
        int i11 = this.f18645d;
        this.f18645d = i11 + 1;
        bArr[i11] = (byte) i10;
        c();
    }

    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f18645d;
            if (i15 != 0 || i13 < this.f18643b.length) {
                int min = Math.min(i13, this.f18643b.length - i15);
                System.arraycopy(bArr, i14, this.f18643b, this.f18645d, min);
                this.f18645d += min;
                i12 += min;
                c();
            } else {
                this.f18642a.write(bArr, i14, i13);
                return;
            }
        } while (i12 < i11);
    }
}

package org.apache.commons.codec.binary;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.codec.binary.j;

public class k extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private final j f94432a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f94433b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f94434c = new byte[1];

    /* renamed from: d  reason: collision with root package name */
    private final j.a f94435d = new j.a();

    protected k(InputStream inputStream, j jVar, boolean z10) {
        super(inputStream);
        this.f94433b = z10;
        this.f94432a = jVar;
    }

    public boolean a() {
        return this.f94432a.y();
    }

    public int available() throws IOException {
        return this.f94435d.f94429f ^ true ? 1 : 0;
    }

    public synchronized void mark(int i10) {
    }

    public boolean markSupported() {
        return false;
    }

    public int read() throws IOException {
        int read = read(this.f94434c, 0, 1);
        while (read == 0) {
            read = read(this.f94434c, 0, 1);
        }
        if (read <= 0) {
            return -1;
        }
        byte b10 = this.f94434c[0];
        return b10 < 0 ? b10 + 256 : b10;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        Objects.requireNonNull(bArr, "array");
        if (i10 < 0 || i11 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i10 > bArr.length || i10 + i11 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else if (i11 == 0) {
            return 0;
        } else {
            int i12 = 0;
            while (i12 == 0) {
                if (!this.f94432a.u(this.f94435d)) {
                    byte[] bArr2 = new byte[(this.f94433b ? 4096 : 8192)];
                    int read = this.in.read(bArr2);
                    if (this.f94433b) {
                        this.f94432a.l(bArr2, 0, read, this.f94435d);
                    } else {
                        this.f94432a.j(bArr2, 0, read, this.f94435d);
                    }
                }
                i12 = this.f94432a.A(bArr, i10, i11, this.f94435d);
            }
            return i12;
        }
    }

    public synchronized void reset() throws IOException {
        throw new IOException("mark/reset not supported");
    }

    public long skip(long j10) throws IOException {
        int read;
        if (j10 >= 0) {
            byte[] bArr = new byte[512];
            long j11 = j10;
            while (j11 > 0 && (read = read(bArr, 0, (int) Math.min((long) 512, j11))) != -1) {
                j11 -= (long) read;
            }
            return j10 - j11;
        }
        throw new IllegalArgumentException("Negative skip length: " + j10);
    }
}

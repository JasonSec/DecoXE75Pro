package org.jsoup.internal;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import org.jsoup.helper.c;

public final class a extends BufferedInputStream {

    /* renamed from: g  reason: collision with root package name */
    private static final int f102960g = 32768;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f102961a;

    /* renamed from: b  reason: collision with root package name */
    private final int f102962b;

    /* renamed from: c  reason: collision with root package name */
    private long f102963c;

    /* renamed from: d  reason: collision with root package name */
    private long f102964d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f102965e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f102966f;

    private a(InputStream inputStream, int i10, int i11) {
        super(inputStream, i10);
        boolean z10 = true;
        c.d(i11 >= 0);
        this.f102962b = i11;
        this.f102965e = i11;
        this.f102961a = i11 == 0 ? false : z10;
        this.f102963c = System.nanoTime();
    }

    private boolean a() {
        return this.f102964d != 0 && System.nanoTime() - this.f102963c > this.f102964d;
    }

    public static a g(InputStream inputStream, int i10, int i11) {
        return inputStream instanceof a ? (a) inputStream : new a(inputStream, i10, i11);
    }

    public ByteBuffer c(int i10) throws IOException {
        boolean z10 = true;
        c.e(i10 >= 0, "maxSize must be 0 (unlimited) or larger");
        if (i10 <= 0) {
            z10 = false;
        }
        int i11 = 32768;
        if (z10 && i10 < 32768) {
            i11 = i10;
        }
        byte[] bArr = new byte[i11];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i11);
        while (true) {
            int read = read(bArr);
            if (read == -1) {
                break;
            }
            if (z10) {
                if (read >= i10) {
                    byteArrayOutputStream.write(bArr, 0, i10);
                    break;
                }
                i10 -= read;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    public a e(long j10, long j11) {
        this.f102963c = j10;
        this.f102964d = j11 * 1000000;
        return this;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        if (this.f102966f || (this.f102961a && this.f102965e <= 0)) {
            return -1;
        }
        if (Thread.interrupted()) {
            this.f102966f = true;
            return -1;
        } else if (!a()) {
            if (this.f102961a && i11 > (i12 = this.f102965e)) {
                i11 = i12;
            }
            try {
                int read = super.read(bArr, i10, i11);
                this.f102965e -= read;
                return read;
            } catch (SocketTimeoutException unused) {
                return 0;
            }
        } else {
            throw new SocketTimeoutException("Read timeout");
        }
    }

    public void reset() throws IOException {
        super.reset();
        this.f102965e = this.f102962b - this.markpos;
    }
}

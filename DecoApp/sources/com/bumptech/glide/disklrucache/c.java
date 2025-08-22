package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

class c implements Closeable {

    /* renamed from: f  reason: collision with root package name */
    private static final byte f18467f = 13;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f18468g = 10;

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f18469a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Charset f18470b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f18471c;

    /* renamed from: d  reason: collision with root package name */
    private int f18472d;

    /* renamed from: e  reason: collision with root package name */
    private int f18473e;

    class a extends ByteArrayOutputStream {
        a(int i10) {
            super(i10);
        }

        public String toString() {
            int i10 = this.count;
            if (i10 > 0 && this.buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(this.buf, 0, i10, c.this.f18470b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public c(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        } else if (i10 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(d.f18475a)) {
            this.f18469a = inputStream;
            this.f18470b = charset;
            this.f18471c = new byte[i10];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    public c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void c() throws IOException {
        InputStream inputStream = this.f18469a;
        byte[] bArr = this.f18471c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f18472d = 0;
            this.f18473e = read;
            return;
        }
        throw new EOFException();
    }

    public void close() throws IOException {
        synchronized (this.f18469a) {
            if (this.f18471c != null) {
                this.f18471c = null;
                this.f18469a.close();
            }
        }
    }

    public boolean e() {
        return this.f18473e == -1;
    }

    public String g() throws IOException {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f18469a) {
            if (this.f18471c != null) {
                if (this.f18472d >= this.f18473e) {
                    c();
                }
                for (int i12 = this.f18472d; i12 != this.f18473e; i12++) {
                    byte[] bArr2 = this.f18471c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f18472d;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] == 13) {
                                String str = new String(bArr2, i13, i11 - i13, this.f18470b.name());
                                this.f18472d = i12 + 1;
                                return str;
                            }
                        }
                        i11 = i12;
                        String str2 = new String(bArr2, i13, i11 - i13, this.f18470b.name());
                        this.f18472d = i12 + 1;
                        return str2;
                    }
                }
                a aVar = new a((this.f18473e - this.f18472d) + 80);
                loop1:
                while (true) {
                    byte[] bArr3 = this.f18471c;
                    int i14 = this.f18472d;
                    aVar.write(bArr3, i14, this.f18473e - i14);
                    this.f18473e = -1;
                    c();
                    i10 = this.f18472d;
                    while (true) {
                        if (i10 != this.f18473e) {
                            bArr = this.f18471c;
                            if (bArr[i10] == 10) {
                                break loop1;
                            }
                            i10++;
                        }
                    }
                }
                int i15 = this.f18472d;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f18472d = i10 + 1;
                String byteArrayOutputStream = aVar.toString();
                return byteArrayOutputStream;
            }
            throw new IOException("LineReader is closed");
        }
    }
}

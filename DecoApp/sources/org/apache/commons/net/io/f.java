package org.apache.commons.net.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.io.UnsupportedEncodingException;
import um.c;

public final class f extends PushbackInputStream {

    /* renamed from: b  reason: collision with root package name */
    static final boolean f95048b;

    /* renamed from: c  reason: collision with root package name */
    static final String f95049c;

    /* renamed from: d  reason: collision with root package name */
    static final byte[] f95050d;

    /* renamed from: a  reason: collision with root package name */
    private int f95051a = 0;

    static {
        String property = System.getProperty("line.separator");
        f95049c = property;
        f95048b = property.equals("\r\n");
        try {
            f95050d = property.getBytes(c.f98360b);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("Broken JVM - cannot find US-ASCII charset!", e10);
        }
    }

    public f(InputStream inputStream) {
        super(inputStream, f95050d.length + 1);
    }

    private int a() throws IOException {
        int read = super.read();
        if (read != 13) {
            return read;
        }
        int read2 = super.read();
        if (read2 == 10) {
            unread(f95050d);
            this.f95051a--;
            return super.read();
        }
        if (read2 != -1) {
            unread(read2);
        }
        return 13;
    }

    public static final boolean c() {
        return !f95048b;
    }

    public int available() throws IOException {
        if (this.in != null) {
            return (this.buf.length - this.pos) + this.in.available();
        }
        throw new IOException("Stream closed");
    }

    public int read() throws IOException {
        return f95048b ? super.read() : a();
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        if (f95048b) {
            return super.read(bArr, i10, i11);
        }
        if (i11 < 1) {
            return 0;
        }
        int available = available();
        if (i11 > available) {
            i11 = available;
        }
        this.f95051a = i11;
        if (i11 < 1) {
            this.f95051a = 1;
        }
        int a10 = a();
        if (a10 == -1) {
            return -1;
        }
        int i13 = i10;
        while (true) {
            i12 = i13 + 1;
            bArr[i13] = (byte) a10;
            int i14 = this.f95051a - 1;
            this.f95051a = i14;
            if (i14 > 0 && (a10 = a()) != -1) {
                i13 = i12;
            }
        }
        return i12 - i10;
    }
}

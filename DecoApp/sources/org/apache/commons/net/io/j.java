package org.apache.commons.net.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class j extends FilterInputStream {

    /* renamed from: b  reason: collision with root package name */
    private static final int f95055b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f95056c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f95057d = 2;

    /* renamed from: a  reason: collision with root package name */
    private int f95058a = 0;

    public j(InputStream inputStream) {
        super(inputStream);
    }

    public int available() throws IOException {
        int available = this.in.available();
        return this.f95058a == 2 ? available + 1 : available;
    }

    public boolean markSupported() {
        return false;
    }

    public int read() throws IOException {
        if (this.f95058a == 2) {
            this.f95058a = 0;
            return 10;
        }
        int read = this.in.read();
        if (read != 10) {
            if (read == 13) {
                this.f95058a = 1;
                return 13;
            }
        } else if (this.f95058a != 1) {
            this.f95058a = 2;
            return 13;
        }
        this.f95058a = 0;
        return read;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = 1;
        if (i11 < 1) {
            return 0;
        }
        int available = available();
        if (i11 > available) {
            i11 = available;
        }
        if (i11 >= 1) {
            i13 = i11;
        }
        int read = read();
        if (read == -1) {
            return -1;
        }
        int i14 = i10;
        while (true) {
            i12 = i14 + 1;
            bArr[i14] = (byte) read;
            i13--;
            if (i13 > 0 && (read = read()) != -1) {
                i14 = i12;
            }
        }
        return i12 - i10;
    }
}

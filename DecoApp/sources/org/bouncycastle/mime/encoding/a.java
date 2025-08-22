package org.bouncycastle.mime.encoding;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class a extends InputStream {

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f100449d = new byte[128];

    /* renamed from: a  reason: collision with root package name */
    InputStream f100450a;

    /* renamed from: b  reason: collision with root package name */
    int[] f100451b = new int[3];

    /* renamed from: c  reason: collision with root package name */
    int f100452c = 3;

    static {
        for (int i10 = 65; i10 <= 90; i10++) {
            f100449d[i10] = (byte) (i10 - 65);
        }
        for (int i11 = 97; i11 <= 122; i11++) {
            f100449d[i11] = (byte) ((i11 - 97) + 26);
        }
        for (int i12 = 48; i12 <= 57; i12++) {
            f100449d[i12] = (byte) ((i12 - 48) + 52);
        }
        byte[] bArr = f100449d;
        bArr[43] = 62;
        bArr[47] = 63;
    }

    public a(InputStream inputStream) {
        this.f100450a = inputStream;
    }

    private int a(int i10, int i11, int i12, int i13, int[] iArr) throws EOFException {
        if (i13 < 0) {
            throw new EOFException("unexpected end of file in armored stream.");
        } else if (i12 == 61) {
            byte[] bArr = f100449d;
            iArr[2] = (((bArr[i10] & 255) << 2) | ((bArr[i11] & 255) >> 4)) & 255;
            return 2;
        } else if (i13 == 61) {
            byte[] bArr2 = f100449d;
            byte b10 = bArr2[i10];
            byte b11 = bArr2[i11];
            byte b12 = bArr2[i12];
            iArr[1] = ((b10 << 2) | (b11 >> 4)) & 255;
            iArr[2] = ((b11 << 4) | (b12 >> 2)) & 255;
            return 1;
        } else {
            byte[] bArr3 = f100449d;
            byte b13 = bArr3[i10];
            byte b14 = bArr3[i11];
            byte b15 = bArr3[i12];
            byte b16 = bArr3[i13];
            iArr[0] = ((b13 << 2) | (b14 >> 4)) & 255;
            iArr[1] = ((b14 << 4) | (b15 >> 2)) & 255;
            iArr[2] = ((b15 << 6) | b16) & 255;
            return 0;
        }
    }

    private int c() throws IOException {
        while (true) {
            int read = this.f100450a.read();
            if (read != 9 && read != 32) {
                return read;
            }
        }
    }

    private int e() throws IOException {
        while (true) {
            int read = this.f100450a.read();
            if (read != 9 && read != 10 && read != 13 && read != 32) {
                return read;
            }
        }
    }

    public int available() throws IOException {
        return 0;
    }

    public void close() throws IOException {
        this.f100450a.close();
    }

    public int read() throws IOException {
        if (this.f100452c > 2) {
            int e10 = e();
            if (e10 < 0) {
                return -1;
            }
            this.f100452c = a(e10, c(), c(), c(), this.f100451b);
        }
        int[] iArr = this.f100451b;
        int i10 = this.f100452c;
        this.f100452c = i10 + 1;
        return iArr[i10];
    }
}

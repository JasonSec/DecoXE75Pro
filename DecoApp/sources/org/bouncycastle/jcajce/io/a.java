package org.bouncycastle.jcajce.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import org.bouncycastle.crypto.io.InvalidCipherTextIOException;

public class a extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private final Cipher f22289a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f22290b = new byte[512];

    /* renamed from: c  reason: collision with root package name */
    private boolean f22291c = false;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f22292d;

    /* renamed from: e  reason: collision with root package name */
    private int f22293e;

    /* renamed from: f  reason: collision with root package name */
    private int f22294f;

    public a(InputStream inputStream, Cipher cipher) {
        super(inputStream);
        this.f22289a = cipher;
    }

    private byte[] a() throws InvalidCipherTextIOException {
        try {
            if (this.f22291c) {
                return null;
            }
            this.f22291c = true;
            return this.f22289a.doFinal();
        } catch (GeneralSecurityException e10) {
            throw new InvalidCipherTextIOException("Error finalising cipher", e10);
        }
    }

    private int c() throws IOException {
        if (this.f22291c) {
            return -1;
        }
        this.f22294f = 0;
        this.f22293e = 0;
        while (true) {
            int i10 = this.f22293e;
            if (i10 != 0) {
                return i10;
            }
            int read = this.in.read(this.f22290b);
            if (read == -1) {
                byte[] a10 = a();
                this.f22292d = a10;
                if (a10 == null || a10.length == 0) {
                    return -1;
                }
                int length = a10.length;
                this.f22293e = length;
                return length;
            }
            byte[] update = this.f22289a.update(this.f22290b, 0, read);
            this.f22292d = update;
            if (update != null) {
                this.f22293e = update.length;
            }
        }
    }

    public int available() throws IOException {
        return this.f22293e - this.f22294f;
    }

    public void close() throws IOException {
        try {
            this.in.close();
            this.f22294f = 0;
            this.f22293e = 0;
        } finally {
            if (!this.f22291c) {
                a();
            }
        }
    }

    public void mark(int i10) {
    }

    public boolean markSupported() {
        return false;
    }

    public int read() throws IOException {
        if (this.f22294f >= this.f22293e && c() < 0) {
            return -1;
        }
        byte[] bArr = this.f22292d;
        int i10 = this.f22294f;
        this.f22294f = i10 + 1;
        return bArr[i10] & 255;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f22294f >= this.f22293e && c() < 0) {
            return -1;
        }
        int min = Math.min(i11, available());
        System.arraycopy(this.f22292d, this.f22294f, bArr, i10, min);
        this.f22294f += min;
        return min;
    }

    public void reset() throws IOException {
    }

    public long skip(long j10) throws IOException {
        if (j10 <= 0) {
            return 0;
        }
        int min = (int) Math.min(j10, (long) available());
        this.f22294f += min;
        return (long) min;
    }
}

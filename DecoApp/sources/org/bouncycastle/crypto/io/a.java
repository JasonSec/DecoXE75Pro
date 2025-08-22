package org.bouncycastle.crypto.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.g0;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k0;

public class a extends FilterInputStream {

    /* renamed from: m  reason: collision with root package name */
    private static final int f50465m = 2048;

    /* renamed from: a  reason: collision with root package name */
    private g0 f50466a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50467b;

    /* renamed from: c  reason: collision with root package name */
    private h f50468c;

    /* renamed from: d  reason: collision with root package name */
    private k0 f50469d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.crypto.modes.a f50470e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50471f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50472g;

    /* renamed from: h  reason: collision with root package name */
    private int f50473h;

    /* renamed from: i  reason: collision with root package name */
    private int f50474i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f50475j;

    /* renamed from: k  reason: collision with root package name */
    private long f50476k;

    /* renamed from: l  reason: collision with root package name */
    private int f50477l;

    public a(InputStream inputStream, h hVar) {
        this(inputStream, hVar, 2048);
    }

    public a(InputStream inputStream, h hVar, int i10) {
        super(inputStream);
        this.f50468c = hVar;
        this.f50467b = new byte[i10];
        this.f50466a = hVar instanceof g0 ? (g0) hVar : null;
    }

    public a(InputStream inputStream, k0 k0Var) {
        this(inputStream, k0Var, 2048);
    }

    public a(InputStream inputStream, k0 k0Var, int i10) {
        super(inputStream);
        this.f50469d = k0Var;
        this.f50467b = new byte[i10];
        this.f50466a = k0Var instanceof g0 ? (g0) k0Var : null;
    }

    public a(InputStream inputStream, org.bouncycastle.crypto.modes.a aVar) {
        this(inputStream, aVar, 2048);
    }

    public a(InputStream inputStream, org.bouncycastle.crypto.modes.a aVar, int i10) {
        super(inputStream);
        this.f50470e = aVar;
        this.f50467b = new byte[i10];
        this.f50466a = aVar instanceof g0 ? (g0) aVar : null;
    }

    private void a(int i10, boolean z10) {
        if (z10) {
            h hVar = this.f50468c;
            if (hVar != null) {
                i10 = hVar.c(i10);
            } else {
                org.bouncycastle.crypto.modes.a aVar = this.f50470e;
                if (aVar != null) {
                    i10 = aVar.e(i10);
                }
            }
        } else {
            h hVar2 = this.f50468c;
            if (hVar2 != null) {
                i10 = hVar2.e(i10);
            } else {
                org.bouncycastle.crypto.modes.a aVar2 = this.f50470e;
                if (aVar2 != null) {
                    i10 = aVar2.d(i10);
                }
            }
        }
        byte[] bArr = this.f50471f;
        if (bArr == null || bArr.length < i10) {
            this.f50471f = new byte[i10];
        }
    }

    private void c() throws IOException {
        int doFinal;
        try {
            this.f50475j = true;
            a(0, true);
            h hVar = this.f50468c;
            if (hVar != null) {
                doFinal = hVar.a(this.f50471f, 0);
            } else {
                org.bouncycastle.crypto.modes.a aVar = this.f50470e;
                if (aVar != null) {
                    doFinal = aVar.doFinal(this.f50471f, 0);
                } else {
                    this.f50474i = 0;
                    return;
                }
            }
            this.f50474i = doFinal;
        } catch (InvalidCipherTextException e10) {
            throw new InvalidCipherTextIOException("Error finalising cipher", e10);
        } catch (Exception e11) {
            throw new IOException("Error finalising cipher " + e11);
        }
    }

    private int e() throws IOException {
        if (this.f50475j) {
            return -1;
        }
        this.f50473h = 0;
        this.f50474i = 0;
        while (true) {
            int i10 = this.f50474i;
            if (i10 != 0) {
                return i10;
            }
            int read = this.in.read(this.f50467b);
            if (read == -1) {
                c();
                int i11 = this.f50474i;
                if (i11 == 0) {
                    return -1;
                }
                return i11;
            }
            try {
                a(read, false);
                h hVar = this.f50468c;
                if (hVar != null) {
                    read = hVar.h(this.f50467b, 0, read, this.f50471f, 0);
                } else {
                    org.bouncycastle.crypto.modes.a aVar = this.f50470e;
                    if (aVar != null) {
                        read = aVar.c(this.f50467b, 0, read, this.f50471f, 0);
                    } else {
                        this.f50469d.c(this.f50467b, 0, read, this.f50471f, 0);
                    }
                }
                this.f50474i = read;
            } catch (Exception e10) {
                throw new CipherIOException("Error processing stream ", e10);
            }
        }
    }

    public int available() throws IOException {
        return this.f50474i - this.f50473h;
    }

    public void close() throws IOException {
        try {
            this.in.close();
            this.f50473h = 0;
            this.f50474i = 0;
            this.f50477l = 0;
            this.f50476k = 0;
            byte[] bArr = this.f50472g;
            if (bArr != null) {
                org.bouncycastle.util.a.d0(bArr, (byte) 0);
                this.f50472g = null;
            }
            byte[] bArr2 = this.f50471f;
            if (bArr2 != null) {
                org.bouncycastle.util.a.d0(bArr2, (byte) 0);
                this.f50471f = null;
            }
            org.bouncycastle.util.a.d0(this.f50467b, (byte) 0);
        } finally {
            if (!this.f50475j) {
                c();
            }
        }
    }

    public void mark(int i10) {
        this.in.mark(i10);
        g0 g0Var = this.f50466a;
        if (g0Var != null) {
            this.f50476k = g0Var.getPosition();
        }
        byte[] bArr = this.f50471f;
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.f50472g = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        this.f50477l = this.f50473h;
    }

    public boolean markSupported() {
        if (this.f50466a != null) {
            return this.in.markSupported();
        }
        return false;
    }

    public int read() throws IOException {
        if (this.f50473h >= this.f50474i && e() < 0) {
            return -1;
        }
        byte[] bArr = this.f50471f;
        int i10 = this.f50473h;
        this.f50473h = i10 + 1;
        return bArr[i10] & 255;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f50473h >= this.f50474i && e() < 0) {
            return -1;
        }
        int min = Math.min(i11, available());
        System.arraycopy(this.f50471f, this.f50473h, bArr, i10, min);
        this.f50473h += min;
        return min;
    }

    public void reset() throws IOException {
        if (this.f50466a != null) {
            this.in.reset();
            this.f50466a.seekTo(this.f50476k);
            byte[] bArr = this.f50472g;
            if (bArr != null) {
                this.f50471f = bArr;
            }
            this.f50473h = this.f50477l;
            return;
        }
        throw new IOException("cipher must implement SkippingCipher to be used with reset()");
    }

    public long skip(long j10) throws IOException {
        if (j10 <= 0) {
            return 0;
        }
        if (this.f50466a != null) {
            long available = (long) available();
            if (j10 <= available) {
                this.f50473h = (int) (((long) this.f50473h) + j10);
                return j10;
            }
            this.f50473h = this.f50474i;
            long skip = this.in.skip(j10 - available);
            if (skip == this.f50466a.skip(skip)) {
                return skip + available;
            }
            throw new IOException("Unable to skip cipher " + skip + " bytes.");
        }
        int min = (int) Math.min(j10, (long) available());
        this.f50473h += min;
        return (long) min;
    }
}

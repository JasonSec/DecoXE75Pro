package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

class i3 extends l3 {

    /* renamed from: c  reason: collision with root package name */
    private int f96426c;

    /* renamed from: d  reason: collision with root package name */
    private int f96427d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f96428e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f96429f = true;

    i3(InputStream inputStream, int i10) throws IOException {
        super(inputStream, i10);
        this.f96426c = inputStream.read();
        int read = inputStream.read();
        this.f96427d = read;
        if (read >= 0) {
            e();
            return;
        }
        throw new EOFException();
    }

    private boolean e() {
        if (!this.f96428e && this.f96429f && this.f96426c == 0 && this.f96427d == 0) {
            this.f96428e = true;
            c(true);
        }
        return this.f96428e;
    }

    /* access modifiers changed from: package-private */
    public void g(boolean z10) {
        this.f96429f = z10;
        e();
    }

    public int read() throws IOException {
        if (e()) {
            return -1;
        }
        int read = this.f96512a.read();
        if (read >= 0) {
            int i10 = this.f96426c;
            this.f96426c = this.f96427d;
            this.f96427d = read;
            return i10;
        }
        throw new EOFException();
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f96429f || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.f96428e) {
            return -1;
        }
        int read = this.f96512a.read(bArr, i10 + 2, i11 - 2);
        if (read >= 0) {
            bArr[i10] = (byte) this.f96426c;
            bArr[i10 + 1] = (byte) this.f96427d;
            this.f96426c = this.f96512a.read();
            int read2 = this.f96512a.read();
            this.f96427d = read2;
            if (read2 >= 0) {
                return read + 2;
            }
            throw new EOFException();
        }
        throw new EOFException();
    }
}

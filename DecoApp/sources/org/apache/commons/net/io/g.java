package org.apache.commons.net.io;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class g extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    private boolean f95052a = false;

    public g(OutputStream outputStream) {
        super(outputStream);
    }

    private void a(int i10) throws IOException {
        if (i10 != 10) {
            if (i10 != 13) {
                if (this.f95052a) {
                    this.out.write(13);
                    this.f95052a = false;
                }
                this.out.write(i10);
                return;
            }
            this.f95052a = true;
        } else if (this.f95052a) {
            this.out.write(f.f95050d);
            this.f95052a = false;
        } else {
            this.f95052a = false;
            this.out.write(10);
        }
    }

    public synchronized void close() throws IOException {
        if (f.f95048b) {
            super.close();
            return;
        }
        if (this.f95052a) {
            this.out.write(13);
        }
        super.close();
    }

    public synchronized void write(int i10) throws IOException {
        if (f.f95048b) {
            this.out.write(i10);
        } else {
            a(i10);
        }
    }

    public synchronized void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public synchronized void write(byte[] bArr, int i10, int i11) throws IOException {
        if (f.f95048b) {
            this.out.write(bArr, i10, i11);
            return;
        }
        while (true) {
            int i12 = i11 - 1;
            if (i11 > 0) {
                int i13 = i10 + 1;
                a(bArr[i10]);
                i10 = i13;
                i11 = i12;
            } else {
                return;
            }
        }
    }
}

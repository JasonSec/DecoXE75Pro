package org.apache.commons.net.io;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class k extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    private boolean f95059a = false;

    public k(OutputStream outputStream) {
        super(outputStream);
    }

    public synchronized void write(int i10) throws IOException {
        if (i10 != 10) {
            if (i10 == 13) {
                this.f95059a = true;
                this.out.write(13);
                return;
            }
        } else if (!this.f95059a) {
            this.out.write(13);
        }
        this.f95059a = false;
        this.out.write(i10);
    }

    public synchronized void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public synchronized void write(byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = i11 - 1;
            if (i11 > 0) {
                int i13 = i10 + 1;
                write((int) bArr[i10]);
                i10 = i13;
                i11 = i12;
            }
        }
    }
}

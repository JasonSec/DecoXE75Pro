package org.bouncycastle.crypto.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.a0;

public class e extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    protected a0 f50485a;

    public e(InputStream inputStream, a0 a0Var) {
        super(inputStream);
        this.f50485a = a0Var;
    }

    public a0 a() {
        return this.f50485a;
    }

    public int read() throws IOException {
        int read = this.in.read();
        if (read >= 0) {
            this.f50485a.update((byte) read);
        }
        return read;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int read = this.in.read(bArr, i10, i11);
        if (read >= 0) {
            this.f50485a.update(bArr, i10, read);
        }
        return read;
    }
}

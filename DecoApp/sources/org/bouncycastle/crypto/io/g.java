package org.bouncycastle.crypto.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.e0;

public class g extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    protected e0 f50487a;

    public g(InputStream inputStream, e0 e0Var) {
        super(inputStream);
        this.f50487a = e0Var;
    }

    public e0 a() {
        return this.f50487a;
    }

    public int read() throws IOException {
        int read = this.in.read();
        if (read >= 0) {
            this.f50487a.update((byte) read);
        }
        return read;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int read = this.in.read(bArr, i10, i11);
        if (read > 0) {
            this.f50487a.update(bArr, i10, read);
        }
        return read;
    }
}

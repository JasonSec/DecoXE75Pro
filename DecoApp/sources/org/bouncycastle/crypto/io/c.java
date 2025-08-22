package org.bouncycastle.crypto.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.s;

public class c extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    protected s f50483a;

    public c(InputStream inputStream, s sVar) {
        super(inputStream);
        this.f50483a = sVar;
    }

    public s a() {
        return this.f50483a;
    }

    public int read() throws IOException {
        int read = this.in.read();
        if (read >= 0) {
            this.f50483a.update((byte) read);
        }
        return read;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int read = this.in.read(bArr, i10, i11);
        if (read > 0) {
            this.f50483a.update(bArr, i10, read);
        }
        return read;
    }
}

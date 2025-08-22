package org.bouncycastle.crypto.io;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.e0;

public class h extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    protected e0 f50488a;

    public h(e0 e0Var) {
        this.f50488a = e0Var;
    }

    public e0 a() {
        return this.f50488a;
    }

    public void write(int i10) throws IOException {
        this.f50488a.update((byte) i10);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f50488a.update(bArr, i10, i11);
    }
}

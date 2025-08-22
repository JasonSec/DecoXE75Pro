package org.bouncycastle.crypto.io;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.a0;

public class f extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    protected a0 f50486a;

    public f(a0 a0Var) {
        this.f50486a = a0Var;
    }

    public byte[] a() {
        byte[] bArr = new byte[this.f50486a.c()];
        this.f50486a.doFinal(bArr, 0);
        return bArr;
    }

    public void write(int i10) throws IOException {
        this.f50486a.update((byte) i10);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f50486a.update(bArr, i10, i11);
    }
}

package org.bouncycastle.crypto.io;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.s;

public class d extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    protected s f50484a;

    public d(s sVar) {
        this.f50484a = sVar;
    }

    public byte[] a() {
        byte[] bArr = new byte[this.f50484a.e()];
        this.f50484a.doFinal(bArr, 0);
        return bArr;
    }

    public void write(int i10) throws IOException {
        this.f50484a.update((byte) i10);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f50484a.update(bArr, i10, i11);
    }
}

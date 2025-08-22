package org.bouncycastle.operator.bc;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.e0;

public class t extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private e0 f101046a;

    t(e0 e0Var) {
        this.f101046a = e0Var;
    }

    /* access modifiers changed from: package-private */
    public byte[] a() throws CryptoException {
        return this.f101046a.c();
    }

    /* access modifiers changed from: package-private */
    public boolean c(byte[] bArr) {
        return this.f101046a.b(bArr);
    }

    public void write(int i10) throws IOException {
        this.f101046a.update((byte) i10);
    }

    public void write(byte[] bArr) throws IOException {
        this.f101046a.update(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f101046a.update(bArr, i10, i11);
    }
}

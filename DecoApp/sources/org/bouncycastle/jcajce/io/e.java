package org.bouncycastle.jcajce.io;

import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Mac;

class e extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private Mac f22299a;

    e(Mac mac) {
        this.f22299a = mac;
    }

    public void write(int i10) throws IOException {
        this.f22299a.update((byte) i10);
    }

    public void write(byte[] bArr) throws IOException {
        this.f22299a.update(bArr);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f22299a.update(bArr, i10, i11);
    }
}

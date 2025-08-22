package org.bouncycastle.jcajce.io;

import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Mac;

public final class d extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private Mac f22298a;

    public d(Mac mac) {
        this.f22298a = mac;
    }

    public byte[] a() {
        return this.f22298a.doFinal();
    }

    public void write(int i10) throws IOException {
        this.f22298a.update((byte) i10);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f22298a.update(bArr, i10, i11);
    }
}

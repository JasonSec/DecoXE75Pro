package org.bouncycastle.jcajce.io;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

class c extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private MessageDigest f22297a;

    c(MessageDigest messageDigest) {
        this.f22297a = messageDigest;
    }

    public void write(int i10) throws IOException {
        this.f22297a.update((byte) i10);
    }

    public void write(byte[] bArr) throws IOException {
        this.f22297a.update(bArr);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f22297a.update(bArr, i10, i11);
    }
}

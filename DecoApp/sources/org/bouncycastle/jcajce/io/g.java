package org.bouncycastle.jcajce.io;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

class g extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private Signature f22300a;

    g(Signature signature) {
        this.f22300a = signature;
    }

    public void write(int i10) throws IOException {
        try {
            this.f22300a.update((byte) i10);
        } catch (SignatureException e10) {
            throw new IOException(e10.getMessage());
        }
    }

    public void write(byte[] bArr) throws IOException {
        try {
            this.f22300a.update(bArr);
        } catch (SignatureException e10) {
            throw new IOException(e10.getMessage());
        }
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        try {
            this.f22300a.update(bArr, i10, i11);
        } catch (SignatureException e10) {
            throw new IOException(e10.getMessage());
        }
    }
}

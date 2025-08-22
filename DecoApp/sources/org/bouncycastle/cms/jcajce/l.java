package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Cipher;

class l extends OutputStream {

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f22004b = new byte[1];

    /* renamed from: a  reason: collision with root package name */
    private Cipher f22005a;

    l(Cipher cipher) {
        this.f22005a = cipher;
    }

    public void write(int i10) throws IOException {
        byte[] bArr = f22004b;
        bArr[0] = (byte) i10;
        this.f22005a.updateAAD(bArr, 0, 1);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f22005a.updateAAD(bArr, i10, i11);
    }
}

package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import org.bouncycastle.crypto.k;
import zo.f;

public class i implements f {

    /* renamed from: a  reason: collision with root package name */
    private f f101468a;

    /* renamed from: b  reason: collision with root package name */
    private g f101469b;

    public void a(boolean z10, k kVar) {
        if (z10) {
            this.f101468a = (f) kVar;
        } else {
            this.f101469b = (g) kVar;
        }
    }

    public byte[] b(byte[] bArr) {
        try {
            return c.c(this.f101468a, bArr).getEncoded();
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode signature: " + e10.getMessage());
        }
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        try {
            g gVar = this.f101469b;
            return c.f(gVar, h.a(bArr2, gVar.g()), bArr);
        } catch (IOException e10) {
            throw new IllegalStateException("unable to decode signature: " + e10.getMessage());
        }
    }
}

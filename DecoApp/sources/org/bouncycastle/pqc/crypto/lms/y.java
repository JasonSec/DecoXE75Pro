package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import org.bouncycastle.crypto.k;
import zo.f;

public class y implements f {

    /* renamed from: a  reason: collision with root package name */
    private u f101518a;

    /* renamed from: b  reason: collision with root package name */
    private v f101519b;

    public void a(boolean z10, k kVar) {
        if (z10) {
            this.f101518a = (u) kVar;
        } else {
            this.f101519b = (v) kVar;
        }
    }

    public byte[] b(byte[] bArr) {
        try {
            return m.c(this.f101518a, bArr).getEncoded();
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode signature: " + e10.getMessage());
        }
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        try {
            return m.e(this.f101519b, w.a(bArr2), bArr);
        } catch (IOException e10) {
            throw new IllegalStateException("unable to decode signature: " + e10.getMessage());
        }
    }
}

package org.bouncycastle.cert.dane;

import java.io.OutputStream;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.o;

public class j implements o {

    /* renamed from: a  reason: collision with root package name */
    private final o f97943a;

    /* renamed from: b  reason: collision with root package name */
    private final int f97944b;

    public j(o oVar) {
        this(oVar, 28);
    }

    public j(o oVar, int i10) {
        this.f97943a = oVar;
        this.f97944b = i10;
    }

    public b a() {
        return this.f97943a.a();
    }

    public byte[] c() {
        int i10 = this.f97944b;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f97943a.c(), 0, bArr, 0, i10);
        return bArr;
    }

    public OutputStream getOutputStream() {
        return this.f97943a.getOutputStream();
    }
}

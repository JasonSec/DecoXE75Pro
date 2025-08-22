package org.bouncycastle.operator;

import dp.a;
import java.io.OutputStream;
import org.bouncycastle.asn1.x509.b;

public class e implements f {

    /* renamed from: a  reason: collision with root package name */
    private final f f101055a;

    /* renamed from: b  reason: collision with root package name */
    private final OutputStream f101056b;

    public e(f fVar) {
        this.f101055a = fVar;
        this.f101056b = new a(fVar.getOutputStream());
    }

    public e(f fVar, int i10) {
        this.f101055a = fVar;
        this.f101056b = new a(fVar.getOutputStream(), i10);
    }

    public b a() {
        return this.f101055a.a();
    }

    public OutputStream getOutputStream() {
        return this.f101056b;
    }

    public byte[] getSignature() {
        return this.f101055a.getSignature();
    }
}

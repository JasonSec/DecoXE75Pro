package org.bouncycastle.pkcs;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.pkcs.j;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.operator.d0;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private u f101244a;

    public l(u uVar) {
        this.f101244a = uVar;
    }

    public l(byte[] bArr) {
        this(u.K(bArr));
    }

    public k a(d0 d0Var) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            OutputStream b10 = d0Var.b(byteArrayOutputStream);
            b10.write(this.f101244a.getEncoded());
            b10.close();
            return new k(new j(d0Var.a(), byteArrayOutputStream.toByteArray()));
        } catch (IOException unused) {
            throw new IllegalStateException("cannot encode privateKeyInfo");
        }
    }
}

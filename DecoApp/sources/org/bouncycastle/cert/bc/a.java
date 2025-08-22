package org.bouncycastle.cert.bc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.x509.b1;
import org.bouncycastle.asn1.x509.i;
import org.bouncycastle.cert.f;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.util.r;
import org.bouncycastle.operator.o;

public class a extends f {

    private static class b implements o {

        /* renamed from: a  reason: collision with root package name */
        private ByteArrayOutputStream f97808a;

        private b() {
            this.f97808a = new ByteArrayOutputStream();
        }

        public org.bouncycastle.asn1.x509.b a() {
            return new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.oiw.b.f96700i);
        }

        public byte[] c() {
            byte[] byteArray = this.f97808a.toByteArray();
            this.f97808a.reset();
            c0 c0Var = new c0();
            c0Var.update(byteArray, 0, byteArray.length);
            byte[] bArr = new byte[c0Var.e()];
            c0Var.doFinal(bArr, 0);
            return bArr;
        }

        public OutputStream getOutputStream() {
            return this.f97808a;
        }
    }

    public a() {
        super(new b());
    }

    public a(o oVar) {
        super(oVar);
    }

    public i h(c cVar) throws IOException {
        return super.b(r.a(cVar));
    }

    public b1 i(c cVar) throws IOException {
        return super.e(r.a(cVar));
    }
}

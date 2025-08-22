package org.bouncycastle.cms;

import java.io.IOException;
import org.bouncycastle.asn1.cms.v0;
import org.bouncycastle.asn1.j;

public class c0 {

    private static class a extends d2 {
        protected a(d2 d2Var) {
            super(d2Var);
        }

        public byte[] j() throws IOException {
            return this.f21860l.G(j.f96488b);
        }
    }

    private static class b extends d2 {
        protected b(d2 d2Var, org.bouncycastle.asn1.x509.b bVar) {
            super(d2Var, B(d2Var.f21857i, bVar));
        }

        private static v0 B(v0 v0Var, org.bouncycastle.asn1.x509.b bVar) {
            return new v0(v0Var.T(), v0Var.K(), v0Var.J(), bVar, v0Var.Q(), v0Var.V());
        }
    }

    public static d2 a(d2 d2Var) {
        return new a(d2Var);
    }

    public static d2 b(d2 d2Var, org.bouncycastle.asn1.x509.b bVar) {
        return new b(d2Var, bVar);
    }
}

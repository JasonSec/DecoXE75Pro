package org.bouncycastle.cert.crmf.bc;

import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.util.c;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.q;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final y f97828a;

    /* renamed from: b  reason: collision with root package name */
    private final int f97829b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public d f97830c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f97831d;

    /* renamed from: org.bouncycastle.cert.crmf.bc.a$a  reason: collision with other inner class name */
    private class C0613a implements d0 {

        /* renamed from: a  reason: collision with root package name */
        private n1 f97832a;

        /* renamed from: b  reason: collision with root package name */
        private b f97833b;

        /* renamed from: c  reason: collision with root package name */
        private Object f97834c = d.a(true, this.f97832a, this.f97833b);

        C0613a(y yVar, int i10, SecureRandom secureRandom) throws CRMFException {
            SecureRandom g10 = n.g(secureRandom);
            this.f97832a = new n1(a.this.f97830c.b(yVar, g10).a());
            this.f97833b = a.this.f97830c.c(yVar, this.f97832a, g10);
            d unused = a.this.f97830c;
        }

        public b a() {
            return this.f97833b;
        }

        public OutputStream b(OutputStream outputStream) {
            return c.d(outputStream, this.f97834c);
        }

        public q getKey() {
            return new q(this.f97833b, this.f97832a.a());
        }
    }

    public a(y yVar) {
        this(yVar, -1);
    }

    public a(y yVar, int i10) {
        this.f97830c = new d();
        this.f97828a = yVar;
        this.f97829b = i10;
    }

    public d0 b() throws CRMFException {
        return new C0613a(this.f97828a, this.f97829b, this.f97831d);
    }

    public a c(SecureRandom secureRandom) {
        this.f97831d = secureRandom;
        return this;
    }
}

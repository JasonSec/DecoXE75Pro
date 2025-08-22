package org.bouncycastle.cms.bc;

import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.operator.a0;
import org.bouncycastle.operator.b0;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.f0;
import org.bouncycastle.operator.k;
import org.bouncycastle.operator.q;

public class a {

    /* renamed from: e  reason: collision with root package name */
    private static final f0 f21756e = k.f101138a;

    /* renamed from: a  reason: collision with root package name */
    private final y f21757a;

    /* renamed from: b  reason: collision with root package name */
    private final int f21758b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public p f21759c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f21760d;

    /* renamed from: org.bouncycastle.cms.bc.a$a  reason: collision with other inner class name */
    private static class C0248a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private org.bouncycastle.crypto.modes.a f21761a;

        public C0248a(org.bouncycastle.crypto.modes.a aVar) {
            this.f21761a = aVar;
        }

        public void write(int i10) throws IOException {
            this.f21761a.h((byte) i10);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f21761a.i(bArr, i10, i11);
        }
    }

    private class b extends c implements b0 {

        /* renamed from: e  reason: collision with root package name */
        private org.bouncycastle.crypto.modes.a f21762e = e();

        /* renamed from: f  reason: collision with root package name */
        private a0 f21763f;

        b(y yVar, int i10, SecureRandom secureRandom) throws CMSException {
            super(yVar, i10, secureRandom);
        }

        private org.bouncycastle.crypto.modes.a e() {
            Object obj = this.f21767c;
            if (obj instanceof org.bouncycastle.crypto.modes.a) {
                return (org.bouncycastle.crypto.modes.a) obj;
            }
            throw new IllegalArgumentException("Unable to create Authenticated Output Encryptor without Authenticaed Data cipher!");
        }

        public OutputStream b(OutputStream outputStream) {
            a0 a0Var = new a0(outputStream, this.f21762e.getMac().length);
            this.f21763f = a0Var;
            return org.bouncycastle.crypto.util.c.d(a0Var, this.f21767c);
        }

        public OutputStream c() {
            return new C0248a(this.f21762e);
        }

        public byte[] d() {
            return this.f21763f.a();
        }
    }

    private class c implements d0 {

        /* renamed from: a  reason: collision with root package name */
        private n1 f21765a;

        /* renamed from: b  reason: collision with root package name */
        private org.bouncycastle.asn1.x509.b f21766b;

        /* renamed from: c  reason: collision with root package name */
        protected Object f21767c;

        c(y yVar, int i10, SecureRandom secureRandom) throws CMSException {
            secureRandom = secureRandom == null ? new SecureRandom() : secureRandom;
            this.f21765a = new n1(a.this.f21759c.b(yVar, i10, secureRandom).a());
            org.bouncycastle.asn1.x509.b e10 = a.this.f21759c.e(yVar, this.f21765a, secureRandom);
            this.f21766b = e10;
            this.f21767c = p.a(true, this.f21765a, e10);
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f21766b;
        }

        public OutputStream b(OutputStream outputStream) {
            return org.bouncycastle.crypto.util.c.d(outputStream, this.f21767c);
        }

        public q getKey() {
            return new q(this.f21766b, this.f21765a.a());
        }
    }

    public a(y yVar) {
        this(yVar, f21756e.a(yVar));
    }

    public a(y yVar, int i10) {
        int i11;
        this.f21759c = new p();
        this.f21757a = yVar;
        int a10 = f21756e.a(yVar);
        if (yVar.T(s.B5)) {
            i11 = 168;
            if (!(i10 == 168 || i10 == a10)) {
                throw new IllegalArgumentException("incorrect keySize for encryptionOID passed to builder.");
            }
        } else if (yVar.T(org.bouncycastle.asn1.oiw.b.f96696e)) {
            i11 = 56;
            if (!(i10 == 56 || i10 == a10)) {
                throw new IllegalArgumentException("incorrect keySize for encryptionOID passed to builder.");
            }
        } else if (a10 <= 0 || a10 == i10) {
            this.f21758b = i10;
            return;
        } else {
            throw new IllegalArgumentException("incorrect keySize for encryptionOID passed to builder.");
        }
        this.f21758b = i11;
    }

    public d0 b() throws CMSException {
        return this.f21759c.g(this.f21757a) ? new b(this.f21757a, this.f21758b, this.f21760d) : new c(this.f21757a, this.f21758b, this.f21760d);
    }

    public a c(SecureRandom secureRandom) {
        this.f21760d = secureRandom;
        return this;
    }
}

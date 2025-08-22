package org.bouncycastle.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Provider;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;

public class d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public OperatorHelper f101098a = new OperatorHelper(new c());

    class a implements p {

        /* renamed from: org.bouncycastle.operator.jcajce.d$a$a  reason: collision with other inner class name */
        class C0682a implements o {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ org.bouncycastle.asn1.x509.b f101100a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b f101101b;

            C0682a(org.bouncycastle.asn1.x509.b bVar, b bVar2) {
                this.f101100a = bVar;
                this.f101101b = bVar2;
            }

            public org.bouncycastle.asn1.x509.b a() {
                return this.f101100a;
            }

            public byte[] c() {
                return this.f101101b.a();
            }

            public OutputStream getOutputStream() {
                return this.f101101b;
            }
        }

        a() {
        }

        public o a(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
            try {
                return new C0682a(bVar, new b(d.this.f101098a.f(bVar)));
            } catch (GeneralSecurityException e10) {
                throw new OperatorCreationException("exception on setup: " + e10, e10);
            }
        }
    }

    private class b extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private MessageDigest f101103a;

        b(MessageDigest messageDigest) {
            this.f101103a = messageDigest;
        }

        /* access modifiers changed from: package-private */
        public byte[] a() {
            return this.f101103a.digest();
        }

        public void write(int i10) throws IOException {
            this.f101103a.update((byte) i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f101103a.update(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f101103a.update(bArr, i10, i11);
        }
    }

    public p b() throws OperatorCreationException {
        return new a();
    }

    public d c(org.bouncycastle.jcajce.util.d dVar) {
        this.f101098a = new OperatorHelper(dVar);
        return this;
    }

    public d d(String str) {
        this.f101098a = new OperatorHelper(new g(str));
        return this;
    }

    public d e(Provider provider) {
        this.f101098a = new OperatorHelper(new i(provider));
        return this;
    }
}

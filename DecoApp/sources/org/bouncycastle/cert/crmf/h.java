package org.bouncycastle.cert.crmf;

import dp.c;
import gn.m;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.Strings;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private m f97860a;

    /* renamed from: b  reason: collision with root package name */
    private g f97861b;

    public h(m mVar) {
        this.f97860a = mVar;
    }

    public h(m mVar, g gVar) {
        this.f97860a = mVar;
        this.f97861b = gVar;
    }

    private byte[] a(q qVar) throws CRMFException {
        if (this.f97860a.W() == null) {
            try {
                byte[] e10 = c.e(qVar.a(this.f97860a.T(), this.f97860a.V(), this.f97860a.K().Z()).b(new ByteArrayInputStream(this.f97860a.L().Z())));
                g gVar = this.f97861b;
                return gVar != null ? gVar.b(e10) : e10;
            } catch (IOException e11) {
                throw new CRMFException("Cannot parse decrypted data: " + e11.getMessage(), e11);
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public b b() {
        return this.f97860a.S();
    }

    public X509CertificateHolder c(q qVar) throws CRMFException {
        return new X509CertificateHolder(o.K(a(qVar)));
    }

    public char[] d(q qVar) throws CRMFException {
        return Strings.d(a(qVar)).toCharArray();
    }

    public u e(q qVar) throws CRMFException {
        return u.K(a(qVar));
    }
}

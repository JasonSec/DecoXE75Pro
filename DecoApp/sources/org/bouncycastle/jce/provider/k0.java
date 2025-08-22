package org.bouncycastle.jce.provider;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.c0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.y;
import org.bouncycastle.openssl.i;
import org.bouncycastle.x509.util.StreamParsingException;
import org.bouncycastle.x509.v;

public class k0 extends v {

    /* renamed from: d  reason: collision with root package name */
    private static final n f99723d = new n(i.f100900f);

    /* renamed from: a  reason: collision with root package name */
    private h0 f99724a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f99725b = 0;

    /* renamed from: c  reason: collision with root package name */
    private InputStream f99726c = null;

    private Certificate d() throws CertificateParsingException {
        if (this.f99724a == null) {
            return null;
        }
        while (this.f99725b < this.f99724a.size()) {
            h0 h0Var = this.f99724a;
            int i10 = this.f99725b;
            this.f99725b = i10 + 1;
            h b02 = h0Var.b0(i10);
            if (b02 instanceof f0) {
                return new X509CertificateObject(o.K(b02));
            }
        }
        return null;
    }

    private Certificate e(InputStream inputStream) throws IOException, CertificateParsingException {
        f0 f0Var = (f0) new s(inputStream).r();
        if (f0Var.size() <= 1 || !(f0Var.c0(0) instanceof y) || !f0Var.c0(0).equals(org.bouncycastle.asn1.pkcs.s.T5)) {
            return new X509CertificateObject(o.K(f0Var));
        }
        this.f99724a = new c0(f0.b0((n0) f0Var.c0(1), true)).K();
        return d();
    }

    private Certificate f(InputStream inputStream) throws IOException, CertificateParsingException {
        f0 b10 = f99723d.b(inputStream);
        if (b10 != null) {
            return new X509CertificateObject(o.K(b10));
        }
        return null;
    }

    public void a(InputStream inputStream) {
        this.f99726c = inputStream;
        this.f99724a = null;
        this.f99725b = 0;
        if (!inputStream.markSupported()) {
            this.f99726c = new BufferedInputStream(this.f99726c);
        }
    }

    public Object b() throws StreamParsingException {
        try {
            h0 h0Var = this.f99724a;
            if (h0Var == null) {
                this.f99726c.mark(10);
                int read = this.f99726c.read();
                if (read == -1) {
                    return null;
                }
                if (read != 48) {
                    this.f99726c.reset();
                    return f(this.f99726c);
                }
                this.f99726c.reset();
                return e(this.f99726c);
            } else if (this.f99725b != h0Var.size()) {
                return d();
            } else {
                this.f99724a = null;
                this.f99725b = 0;
                return null;
            }
        } catch (Exception e10) {
            throw new StreamParsingException(e10.toString(), e10);
        }
    }

    public Collection c() throws StreamParsingException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            Certificate certificate = (Certificate) b();
            if (certificate == null) {
                return arrayList;
            }
            arrayList.add(certificate);
        }
    }
}

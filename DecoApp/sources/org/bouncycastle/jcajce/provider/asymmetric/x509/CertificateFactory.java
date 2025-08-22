package org.bouncycastle.jcajce.provider.asymmetric.x509;

import dp.c;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactorySpi;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.c0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.openssl.i;

public class CertificateFactory extends CertificateFactorySpi {

    /* renamed from: h  reason: collision with root package name */
    private static final b f99080h = new b(i.f100900f);

    /* renamed from: i  reason: collision with root package name */
    private static final b f99081i = new b("CRL");

    /* renamed from: j  reason: collision with root package name */
    private static final b f99082j = new b(i.f100904j);

    /* renamed from: a  reason: collision with root package name */
    private final d f99083a = new b();

    /* renamed from: b  reason: collision with root package name */
    private h0 f99084b = null;

    /* renamed from: c  reason: collision with root package name */
    private int f99085c = 0;

    /* renamed from: d  reason: collision with root package name */
    private InputStream f99086d = null;

    /* renamed from: e  reason: collision with root package name */
    private h0 f99087e = null;

    /* renamed from: f  reason: collision with root package name */
    private int f99088f = 0;

    /* renamed from: g  reason: collision with root package name */
    private InputStream f99089g = null;

    private class ExCertificateException extends CertificateException {
        private Throwable cause;

        public ExCertificateException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        public ExCertificateException(Throwable th2) {
            this.cause = th2;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    private CRL b(InputStream inputStream, boolean z10) throws CRLException {
        InputStream inputStream2 = this.f99089g;
        if (inputStream2 == null || inputStream2 != inputStream) {
            this.f99089g = inputStream;
            this.f99087e = null;
            this.f99088f = 0;
        }
        try {
            h0 h0Var = this.f99087e;
            if (h0Var == null) {
                if (!inputStream.markSupported()) {
                    inputStream = new ByteArrayInputStream(c.e(inputStream));
                }
                inputStream.mark(1);
                int read = inputStream.read();
                if (read == -1) {
                    return null;
                }
                inputStream.reset();
                return read != 48 ? j(inputStream, z10) : h(new s(inputStream, true));
            } else if (this.f99088f != h0Var.size()) {
                return d();
            } else {
                this.f99087e = null;
                this.f99088f = 0;
                return null;
            }
        } catch (CRLException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new CRLException(e11.toString());
        }
    }

    private Certificate c(InputStream inputStream, boolean z10) throws CertificateException {
        InputStream inputStream2 = this.f99086d;
        if (inputStream2 == null || inputStream2 != inputStream) {
            this.f99086d = inputStream;
            this.f99084b = null;
            this.f99085c = 0;
        }
        try {
            h0 h0Var = this.f99084b;
            if (h0Var == null) {
                if (!inputStream.markSupported()) {
                    inputStream = new ByteArrayInputStream(c.e(inputStream));
                }
                inputStream.mark(1);
                int read = inputStream.read();
                if (read == -1) {
                    return null;
                }
                inputStream.reset();
                return read != 48 ? k(inputStream, z10) : i(new s(inputStream));
            } else if (this.f99085c != h0Var.size()) {
                return f();
            } else {
                this.f99084b = null;
                this.f99085c = 0;
                return null;
            }
        } catch (Exception e10) {
            throw new ExCertificateException("parsing issue: " + e10.getMessage(), e10);
        }
    }

    private CRL d() throws CRLException {
        h0 h0Var = this.f99087e;
        if (h0Var == null || this.f99088f >= h0Var.size()) {
            return null;
        }
        h0 h0Var2 = this.f99087e;
        int i10 = this.f99088f;
        this.f99088f = i10 + 1;
        return a(p.J(h0Var2.b0(i10)));
    }

    private CRL e(f0 f0Var) throws CRLException {
        if (f0Var == null) {
            return null;
        }
        if (f0Var.size() <= 1 || !(f0Var.c0(0) instanceof y) || !f0Var.c0(0).equals(org.bouncycastle.asn1.pkcs.s.T5)) {
            return a(p.J(f0Var));
        }
        this.f99087e = c0.S(f0.b0((n0) f0Var.c0(1), true)).J();
        return d();
    }

    private Certificate f() throws CertificateParsingException {
        if (this.f99084b == null) {
            return null;
        }
        while (this.f99085c < this.f99084b.size()) {
            h0 h0Var = this.f99084b;
            int i10 = this.f99085c;
            this.f99085c = i10 + 1;
            h b02 = h0Var.b0(i10);
            if (b02 instanceof f0) {
                return new X509CertificateObject(this.f99083a, o.K(b02));
            }
        }
        return null;
    }

    private Certificate g(f0 f0Var) throws CertificateParsingException {
        if (f0Var == null) {
            return null;
        }
        if (f0Var.size() <= 1 || !(f0Var.c0(0) instanceof y) || !f0Var.c0(0).equals(org.bouncycastle.asn1.pkcs.s.T5)) {
            return new X509CertificateObject(this.f99083a, o.K(f0Var));
        }
        this.f99084b = c0.S(f0.b0((n0) f0Var.c0(1), true)).K();
        return f();
    }

    private CRL h(s sVar) throws IOException, CRLException {
        return e(f0.a0(sVar.r()));
    }

    private Certificate i(s sVar) throws IOException, CertificateParsingException {
        return g(f0.a0(sVar.r()));
    }

    private CRL j(InputStream inputStream, boolean z10) throws IOException, CRLException {
        return e(f99081i.c(inputStream, z10));
    }

    private Certificate k(InputStream inputStream, boolean z10) throws IOException, CertificateParsingException {
        return g(f99080h.c(inputStream, z10));
    }

    /* access modifiers changed from: protected */
    public CRL a(p pVar) throws CRLException {
        return new X509CRLObject(this.f99083a, pVar);
    }

    public CRL engineGenerateCRL(InputStream inputStream) throws CRLException {
        return b(inputStream, true);
    }

    public Collection engineGenerateCRLs(InputStream inputStream) throws CRLException {
        ArrayList arrayList = new ArrayList();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        while (true) {
            CRL b10 = b(bufferedInputStream, arrayList.isEmpty());
            if (b10 == null) {
                return arrayList;
            }
            arrayList.add(b10);
        }
    }

    public CertPath engineGenerateCertPath(InputStream inputStream) throws CertificateException {
        return engineGenerateCertPath(inputStream, "PkiPath");
    }

    public CertPath engineGenerateCertPath(InputStream inputStream, String str) throws CertificateException {
        return new PKIXCertPath(inputStream, str);
    }

    public CertPath engineGenerateCertPath(List list) throws CertificateException {
        for (Object next : list) {
            if (next != null && !(next instanceof X509Certificate)) {
                throw new CertificateException("list contains non X509Certificate object while creating CertPath\n" + next.toString());
            }
        }
        return new PKIXCertPath(list);
    }

    public Certificate engineGenerateCertificate(InputStream inputStream) throws CertificateException {
        return c(inputStream, true);
    }

    public Collection engineGenerateCertificates(InputStream inputStream) throws CertificateException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ArrayList arrayList = new ArrayList();
        while (true) {
            Certificate c10 = c(bufferedInputStream, arrayList.isEmpty());
            if (c10 == null) {
                return arrayList;
            }
            arrayList.add(c10);
        }
    }

    public Iterator engineGetCertPathEncodings() {
        return PKIXCertPath.certPathEncodings.iterator();
    }
}

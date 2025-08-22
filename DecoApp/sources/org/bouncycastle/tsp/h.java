package org.bouncycastle.tsp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.ess.c;
import org.bouncycastle.asn1.ess.d;
import org.bouncycastle.asn1.ess.g;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.tsp.j;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.h0;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.a2;
import org.bouncycastle.cms.d2;
import org.bouncycastle.cms.f2;
import org.bouncycastle.cms.l0;
import org.bouncycastle.cms.r0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;

public class h {

    /* renamed from: a  reason: collision with root package name */
    l0 f102342a;

    /* renamed from: b  reason: collision with root package name */
    d2 f102343b;

    /* renamed from: c  reason: collision with root package name */
    j f102344c;

    /* renamed from: d  reason: collision with root package name */
    a f102345d;

    private class a {

        /* renamed from: a  reason: collision with root package name */
        private c f102346a;

        /* renamed from: b  reason: collision with root package name */
        private d f102347b;

        a(c cVar) {
            this.f102346a = cVar;
            this.f102347b = null;
        }

        a(d dVar) {
            this.f102347b = dVar;
            this.f102346a = null;
        }

        public byte[] a() {
            c cVar = this.f102346a;
            return cVar != null ? cVar.J() : this.f102347b.J();
        }

        public b b() {
            return this.f102346a != null ? new b(org.bouncycastle.asn1.oiw.b.f96700i) : this.f102347b.K();
        }

        public h0 c() {
            c cVar = this.f102346a;
            return cVar != null ? cVar.L() : this.f102347b.Q();
        }
    }

    public h(n nVar) throws TSPException, IOException {
        this(h(nVar));
    }

    public h(l0 l0Var) throws TSPException, IOException {
        a aVar;
        this.f102342a = l0Var;
        if (l0Var.i().equals(s.B6.d0())) {
            Collection<d2> c10 = this.f102342a.k().c();
            if (c10.size() == 1) {
                this.f102343b = c10.iterator().next();
                try {
                    r0 h10 = this.f102342a.h();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    h10.b(byteArrayOutputStream);
                    this.f102344c = new j(j.Q(c0.V(byteArrayOutputStream.toByteArray())));
                    org.bouncycastle.asn1.cms.a d10 = this.f102343b.o().d(s.f96797b7);
                    if (d10 != null) {
                        aVar = new a(c.K(g.K(d10.K().b0(0)).J()[0]));
                    } else {
                        org.bouncycastle.asn1.cms.a d11 = this.f102343b.o().d(s.f96800c7);
                        if (d11 != null) {
                            aVar = new a(d.L(org.bouncycastle.asn1.ess.h.K(d11.K().b0(0)).J()[0]));
                        } else {
                            throw new TSPValidationException("no signing certificate attribute found, time stamp invalid.");
                        }
                    }
                    this.f102345d = aVar;
                } catch (CMSException e10) {
                    throw new TSPException(e10.getMessage(), e10.getUnderlyingException());
                }
            } else {
                throw new IllegalArgumentException("Time-stamp token signed by " + c10.size() + " signers, but it must contain just the TSA signature.");
            }
        } else {
            throw new TSPValidationException("ContentInfo object not for a time stamp.");
        }
    }

    private static l0 h(n nVar) throws TSPException {
        try {
            return new l0(nVar);
        } catch (CMSException e10) {
            throw new TSPException("TSP parsing error: " + e10.getMessage(), e10.getCause());
        }
    }

    public org.bouncycastle.util.s<X509AttributeCertificateHolder> a() {
        return this.f102342a.b();
    }

    public org.bouncycastle.util.s<X509CRLHolder> b() {
        return this.f102342a.c();
    }

    public org.bouncycastle.util.s<X509CertificateHolder> c() {
        return this.f102342a.d();
    }

    public byte[] d() throws IOException {
        return this.f102342a.f(org.bouncycastle.asn1.j.f96488b);
    }

    public byte[] e(String str) throws IOException {
        return this.f102342a.f(str);
    }

    public a2 f() {
        return this.f102343b.m();
    }

    public org.bouncycastle.asn1.cms.b g() {
        return this.f102343b.o();
    }

    public j i() {
        return this.f102344c;
    }

    public org.bouncycastle.asn1.cms.b j() {
        return this.f102343b.r();
    }

    public boolean k(f2 f2Var) throws TSPException {
        try {
            return this.f102343b.w(f2Var);
        } catch (CMSException e10) {
            if (e10.getUnderlyingException() != null) {
                throw new TSPException(e10.getMessage(), e10.getUnderlyingException());
            }
            throw new TSPException("CMS exception: " + e10, e10);
        }
    }

    public l0 l() {
        return this.f102342a;
    }

    public void m(f2 f2Var) throws TSPException, TSPValidationException {
        if (f2Var.d()) {
            try {
                X509CertificateHolder a10 = f2Var.a();
                o c10 = f2Var.c(this.f102345d.b());
                OutputStream outputStream = c10.getOutputStream();
                outputStream.write(a10.getEncoded());
                outputStream.close();
                if (org.bouncycastle.util.a.I(this.f102345d.a(), c10.c())) {
                    if (this.f102345d.c() != null) {
                        y yVar = new y(a10.toASN1Structure());
                        if (this.f102345d.c().S().T(yVar.L())) {
                            b0[] S = this.f102345d.c().L().S();
                            boolean z10 = false;
                            int i10 = 0;
                            while (true) {
                                if (i10 != S.length) {
                                    if (S[i10].n() == 4 && org.bouncycastle.asn1.x500.d.L(S[i10].Q()).equals(org.bouncycastle.asn1.x500.d.L(yVar.K()))) {
                                        z10 = true;
                                        break;
                                    }
                                    i10++;
                                } else {
                                    break;
                                }
                            }
                            if (!z10) {
                                throw new TSPValidationException("certificate name does not match certID for signature. ");
                            }
                        } else {
                            throw new TSPValidationException("certificate serial number does not match certID for signature.");
                        }
                    }
                    c.e(a10);
                    if (!a10.isValidOn(this.f102344c.d())) {
                        throw new TSPValidationException("certificate not valid when time stamp created.");
                    } else if (!this.f102343b.w(f2Var)) {
                        throw new TSPValidationException("signature not created by certificate.");
                    }
                } else {
                    throw new TSPValidationException("certificate hash does not match certID hash.");
                }
            } catch (CMSException e10) {
                if (e10.getUnderlyingException() != null) {
                    throw new TSPException(e10.getMessage(), e10.getUnderlyingException());
                }
                throw new TSPException("CMS exception: " + e10, e10);
            } catch (IOException e11) {
                throw new TSPException("problem processing certificate: " + e11, e11);
            } catch (OperatorCreationException e12) {
                throw new TSPException("unable to create digest: " + e12.getMessage(), e12);
            }
        } else {
            throw new IllegalArgumentException("verifier provider needs an associated certificate");
        }
    }
}

package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.util.a;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.m;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.util.Strings;

class d extends X509CRLEntry {

    /* renamed from: a  reason: collision with root package name */
    private d1.b f99104a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.x500.d f99105b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f99106c;

    /* renamed from: d  reason: collision with root package name */
    private volatile int f99107d;

    protected d(d1.b bVar) {
        this.f99104a = bVar;
        this.f99105b = null;
    }

    protected d(d1.b bVar, boolean z10, org.bouncycastle.asn1.x500.d dVar) {
        this.f99104a = bVar;
        this.f99105b = f(z10, dVar);
    }

    private y c(org.bouncycastle.asn1.y yVar) {
        z J = this.f99104a.J();
        if (J != null) {
            return J.L(yVar);
        }
        return null;
    }

    private Set e(boolean z10) {
        z J = this.f99104a.J();
        if (J == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Enumeration a02 = J.a0();
        while (a02.hasMoreElements()) {
            org.bouncycastle.asn1.y yVar = (org.bouncycastle.asn1.y) a02.nextElement();
            if (z10 == J.L(yVar).V()) {
                hashSet.add(yVar.d0());
            }
        }
        return hashSet;
    }

    private org.bouncycastle.asn1.x500.d f(boolean z10, org.bouncycastle.asn1.x500.d dVar) {
        if (!z10) {
            return null;
        }
        y c10 = c(y.f97639q);
        if (c10 == null) {
            return dVar;
        }
        try {
            b0[] S = c0.L(c10.T()).S();
            for (int i10 = 0; i10 < S.length; i10++) {
                if (S[i10].n() == 4) {
                    return org.bouncycastle.asn1.x500.d.L(S[i10].Q());
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return super.equals(this);
        }
        d dVar = (d) obj;
        if (!this.f99106c || !dVar.f99106c || this.f99107d == dVar.f99107d) {
            return this.f99104a.equals(dVar.f99104a);
        }
        return false;
    }

    public X500Principal getCertificateIssuer() {
        if (this.f99105b == null) {
            return null;
        }
        try {
            return new X500Principal(this.f99105b.getEncoded());
        } catch (IOException unused) {
            return null;
        }
    }

    public Set getCriticalExtensionOIDs() {
        return e(true);
    }

    public byte[] getEncoded() throws CRLException {
        try {
            return this.f99104a.G(j.f96487a);
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    public byte[] getExtensionValue(String str) {
        y c10 = c(new org.bouncycastle.asn1.y(str));
        if (c10 == null) {
            return null;
        }
        try {
            return c10.Q().getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("Exception encoding: " + e10.toString());
        }
    }

    public Set getNonCriticalExtensionOIDs() {
        return e(false);
    }

    public Date getRevocationDate() {
        return this.f99104a.L().J();
    }

    public BigInteger getSerialNumber() {
        return this.f99104a.Q().c0();
    }

    public boolean hasExtensions() {
        return this.f99104a.J() != null;
    }

    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        return criticalExtensionOIDs != null && !criticalExtensionOIDs.isEmpty();
    }

    public int hashCode() {
        if (!this.f99106c) {
            this.f99107d = super.hashCode();
            this.f99106c = true;
        }
        return this.f99107d;
    }

    public String toString() {
        Object L;
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append("      userCertificate: ");
        stringBuffer.append(getSerialNumber());
        stringBuffer.append(e10);
        stringBuffer.append("       revocationDate: ");
        stringBuffer.append(getRevocationDate());
        stringBuffer.append(e10);
        stringBuffer.append("       certificateIssuer: ");
        stringBuffer.append(getCertificateIssuer());
        stringBuffer.append(e10);
        z J = this.f99104a.J();
        if (J != null) {
            Enumeration a02 = J.a0();
            if (a02.hasMoreElements()) {
                String str = "   crlEntryExtensions:";
                loop0:
                while (true) {
                    stringBuffer.append(str);
                    while (true) {
                        stringBuffer.append(e10);
                        while (true) {
                            if (!a02.hasMoreElements()) {
                                break loop0;
                            }
                            org.bouncycastle.asn1.y yVar = (org.bouncycastle.asn1.y) a02.nextElement();
                            y L2 = J.L(yVar);
                            if (L2.Q() != null) {
                                s sVar = new s(L2.Q().b0());
                                stringBuffer.append("                       critical(");
                                stringBuffer.append(L2.V());
                                stringBuffer.append(") ");
                                try {
                                    if (yVar.T(y.f97634l)) {
                                        L = m.J(k.Z(sVar.r()));
                                    } else if (yVar.T(y.f97639q)) {
                                        stringBuffer.append("Certificate issuer: ");
                                        L = c0.L(sVar.r());
                                    } else {
                                        stringBuffer.append(yVar.d0());
                                        stringBuffer.append(" value = ");
                                        stringBuffer.append(a.c(sVar.r()));
                                        stringBuffer.append(e10);
                                    }
                                    stringBuffer.append(L);
                                    stringBuffer.append(e10);
                                } catch (Exception unused) {
                                    stringBuffer.append(yVar.d0());
                                    stringBuffer.append(" value = ");
                                    str = "*****";
                                }
                            }
                        }
                    }
                }
            }
        }
        return stringBuffer.toString();
    }
}

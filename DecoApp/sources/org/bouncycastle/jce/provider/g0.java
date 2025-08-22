package org.bouncycastle.jce.provider;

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
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.m;
import org.bouncycastle.asn1.x509.t1;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.util.Strings;

public class g0 extends X509CRLEntry {

    /* renamed from: a  reason: collision with root package name */
    private d1.b f99701a;

    /* renamed from: b  reason: collision with root package name */
    private d f99702b;

    /* renamed from: c  reason: collision with root package name */
    private int f99703c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f99704d;

    public g0(d1.b bVar) {
        this.f99701a = bVar;
        this.f99702b = null;
    }

    public g0(d1.b bVar, boolean z10, d dVar) {
        this.f99701a = bVar;
        this.f99702b = f(z10, dVar);
    }

    private y c(org.bouncycastle.asn1.y yVar) {
        z J = this.f99701a.J();
        if (J != null) {
            return J.L(yVar);
        }
        return null;
    }

    private Set e(boolean z10) {
        z J = this.f99701a.J();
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

    private d f(boolean z10, d dVar) {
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
                    return d.L(S[i10].Q());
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
        return obj instanceof g0 ? this.f99701a.equals(((g0) obj).f99701a) : super.equals(this);
    }

    public X500Principal getCertificateIssuer() {
        if (this.f99702b == null) {
            return null;
        }
        try {
            return new X500Principal(this.f99702b.getEncoded());
        } catch (IOException unused) {
            return null;
        }
    }

    public Set getCriticalExtensionOIDs() {
        return e(true);
    }

    public byte[] getEncoded() throws CRLException {
        try {
            return this.f99701a.G(j.f96487a);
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
            throw new RuntimeException("error encoding " + e10.toString());
        }
    }

    public Set getNonCriticalExtensionOIDs() {
        return e(false);
    }

    public Date getRevocationDate() {
        return this.f99701a.L().J();
    }

    public BigInteger getSerialNumber() {
        return this.f99701a.Q().c0();
    }

    public boolean hasExtensions() {
        return this.f99701a.J() != null;
    }

    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        return criticalExtensionOIDs != null && !criticalExtensionOIDs.isEmpty();
    }

    public int hashCode() {
        if (!this.f99704d) {
            this.f99703c = super.hashCode();
            this.f99704d = true;
        }
        return this.f99703c;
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
        z J = this.f99701a.J();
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
                                    if (yVar.T(t1.f97524k)) {
                                        L = m.J(k.Z(sVar.r()));
                                    } else if (yVar.T(t1.f97529p)) {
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

package org.bouncycastle.x509;

import fp.b;
import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.util.a;
import org.bouncycastle.util.q;

public class m extends X509CRLSelector implements q {

    /* renamed from: a  reason: collision with root package name */
    private boolean f102522a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f102523b = false;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f102524c = null;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f102525d = null;

    /* renamed from: e  reason: collision with root package name */
    private boolean f102526e = false;

    /* renamed from: f  reason: collision with root package name */
    private l f102527f;

    public static m b(X509CRLSelector x509CRLSelector) {
        if (x509CRLSelector != null) {
            m mVar = new m();
            mVar.setCertificateChecking(x509CRLSelector.getCertificateChecking());
            mVar.setDateAndTime(x509CRLSelector.getDateAndTime());
            try {
                mVar.setIssuerNames(x509CRLSelector.getIssuerNames());
                mVar.setIssuers(x509CRLSelector.getIssuers());
                mVar.setMaxCRLNumber(x509CRLSelector.getMaxCRL());
                mVar.setMinCRLNumber(x509CRLSelector.getMinCRL());
                return mVar;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        } else {
            throw new IllegalArgumentException("cannot create from null selector");
        }
    }

    public l a() {
        return this.f102527f;
    }

    public Object clone() {
        m b10 = b(this);
        b10.f102522a = this.f102522a;
        b10.f102523b = this.f102523b;
        b10.f102524c = this.f102524c;
        b10.f102527f = this.f102527f;
        b10.f102526e = this.f102526e;
        b10.f102525d = a.p(this.f102525d);
        return b10;
    }

    public byte[] d() {
        return a.p(this.f102525d);
    }

    public BigInteger e() {
        return this.f102524c;
    }

    public boolean f() {
        return this.f102523b;
    }

    public boolean g() {
        return this.f102522a;
    }

    public boolean h() {
        return this.f102526e;
    }

    public boolean h8(Object obj) {
        if (!(obj instanceof X509CRL)) {
            return false;
        }
        X509CRL x509crl = (X509CRL) obj;
        try {
            byte[] extensionValue = x509crl.getExtensionValue(y.f97637o.d0());
            t Z = extensionValue != null ? t.Z(b.a(extensionValue)) : null;
            if (g() && Z == null) {
                return false;
            }
            if (f() && Z != null) {
                return false;
            }
            if (Z != null && this.f102524c != null && Z.b0().compareTo(this.f102524c) == 1) {
                return false;
            }
            if (this.f102526e) {
                byte[] extensionValue2 = x509crl.getExtensionValue(y.f97638p.d0());
                byte[] bArr = this.f102525d;
                if (bArr == null) {
                    if (extensionValue2 != null) {
                        return false;
                    }
                } else if (!a.g(extensionValue2, bArr)) {
                    return false;
                }
            }
            return super.match(x509crl);
        } catch (Exception unused) {
            return false;
        }
    }

    public void i(l lVar) {
        this.f102527f = lVar;
    }

    public void j(boolean z10) {
        this.f102523b = z10;
    }

    public void k(boolean z10) {
        this.f102522a = z10;
    }

    public void l(byte[] bArr) {
        this.f102525d = a.p(bArr);
    }

    public boolean match(CRL crl) {
        return h8(crl);
    }

    public void n(boolean z10) {
        this.f102526e = z10;
    }

    public void o(BigInteger bigInteger) {
        this.f102524c = bigInteger;
    }
}

package org.bouncycastle.cert.selector;

import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.g1;
import org.bouncycastle.asn1.x509.h1;
import org.bouncycastle.asn1.x509.i1;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.a;
import org.bouncycastle.util.q;

public class b implements q {

    /* renamed from: a  reason: collision with root package name */
    private final a f98063a;

    /* renamed from: b  reason: collision with root package name */
    private final org.bouncycastle.cert.b f98064b;

    /* renamed from: c  reason: collision with root package name */
    private final BigInteger f98065c;

    /* renamed from: d  reason: collision with root package name */
    private final Date f98066d;

    /* renamed from: e  reason: collision with root package name */
    private final X509AttributeCertificateHolder f98067e;

    /* renamed from: f  reason: collision with root package name */
    private final Collection f98068f;

    /* renamed from: g  reason: collision with root package name */
    private final Collection f98069g;

    b(a aVar, org.bouncycastle.cert.b bVar, BigInteger bigInteger, Date date, X509AttributeCertificateHolder x509AttributeCertificateHolder, Collection collection, Collection collection2) {
        this.f98063a = aVar;
        this.f98064b = bVar;
        this.f98065c = bigInteger;
        this.f98066d = date;
        this.f98067e = x509AttributeCertificateHolder;
        this.f98068f = collection;
        this.f98069g = collection2;
    }

    public X509AttributeCertificateHolder a() {
        return this.f98067e;
    }

    public Date b() {
        if (this.f98066d != null) {
            return new Date(this.f98066d.getTime());
        }
        return null;
    }

    public Object clone() {
        return new b(this.f98063a, this.f98064b, this.f98065c, this.f98066d, this.f98067e, this.f98068f, this.f98069g);
    }

    public a d() {
        return this.f98063a;
    }

    public org.bouncycastle.cert.b e() {
        return this.f98064b;
    }

    public BigInteger f() {
        return this.f98065c;
    }

    public Collection g() {
        return this.f98069g;
    }

    public Collection h() {
        return this.f98068f;
    }

    public boolean h8(Object obj) {
        y extension;
        if (!(obj instanceof X509AttributeCertificateHolder)) {
            return false;
        }
        X509AttributeCertificateHolder x509AttributeCertificateHolder = (X509AttributeCertificateHolder) obj;
        X509AttributeCertificateHolder x509AttributeCertificateHolder2 = this.f98067e;
        if (x509AttributeCertificateHolder2 != null && !x509AttributeCertificateHolder2.equals(x509AttributeCertificateHolder)) {
            return false;
        }
        if (this.f98065c != null && !x509AttributeCertificateHolder.getSerialNumber().equals(this.f98065c)) {
            return false;
        }
        if (this.f98063a != null && !x509AttributeCertificateHolder.getHolder().equals(this.f98063a)) {
            return false;
        }
        if (this.f98064b != null && !x509AttributeCertificateHolder.getIssuer().equals(this.f98064b)) {
            return false;
        }
        Date date = this.f98066d;
        if (date != null && !x509AttributeCertificateHolder.isValidOn(date)) {
            return false;
        }
        if ((!this.f98068f.isEmpty() || !this.f98069g.isEmpty()) && (extension = x509AttributeCertificateHolder.getExtension(y.H)) != null) {
            try {
                i1[] K = h1.J(extension.T()).K();
                if (!this.f98068f.isEmpty()) {
                    boolean z10 = false;
                    for (i1 K2 : K) {
                        g1[] K3 = K2.K();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= K3.length) {
                                break;
                            } else if (this.f98068f.contains(b0.K(K3[i10].L()))) {
                                z10 = true;
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                    if (!z10) {
                        return false;
                    }
                }
                if (!this.f98069g.isEmpty()) {
                    boolean z11 = false;
                    for (i1 K4 : K) {
                        g1[] K5 = K4.K();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= K5.length) {
                                break;
                            } else if (this.f98069g.contains(b0.K(K5[i11].K()))) {
                                z11 = true;
                                break;
                            } else {
                                i11++;
                            }
                        }
                    }
                    if (!z11) {
                        return false;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return true;
    }
}

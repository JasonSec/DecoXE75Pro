package org.bouncycastle.cert.selector;

import java.math.BigInteger;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.a;
import org.bouncycastle.util.q;

public class d implements q {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f98077a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.x500.d f98078b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f98079c;

    public d(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger) {
        this(dVar, bigInteger, (byte[]) null);
    }

    public d(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger, byte[] bArr) {
        this.f98078b = dVar;
        this.f98079c = bigInteger;
        this.f98077a = bArr;
    }

    public d(byte[] bArr) {
        this((org.bouncycastle.asn1.x500.d) null, (BigInteger) null, bArr);
    }

    private boolean a(Object obj, Object obj2) {
        return obj != null ? obj.equals(obj2) : obj2 == null;
    }

    public org.bouncycastle.asn1.x500.d b() {
        return this.f98078b;
    }

    public Object clone() {
        return new d(this.f98078b, this.f98079c, this.f98077a);
    }

    public BigInteger d() {
        return this.f98079c;
    }

    public byte[] e() {
        return a.p(this.f98077a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return a.g(this.f98077a, dVar.f98077a) && a(this.f98079c, dVar.f98079c) && a(this.f98078b, dVar.f98078b);
    }

    public boolean h8(Object obj) {
        if (obj instanceof X509CertificateHolder) {
            X509CertificateHolder x509CertificateHolder = (X509CertificateHolder) obj;
            if (d() != null) {
                y yVar = new y(x509CertificateHolder.toASN1Structure());
                return yVar.K().equals(this.f98078b) && yVar.L().f0(this.f98079c);
            } else if (this.f98077a != null) {
                org.bouncycastle.asn1.x509.y extension = x509CertificateHolder.getExtension(org.bouncycastle.asn1.x509.y.f97627e);
                if (extension == null) {
                    return a.g(this.f98077a, a.a(x509CertificateHolder.getSubjectPublicKeyInfo()));
                }
                return a.g(this.f98077a, z.Z(extension.T()).b0());
            }
        } else if (obj instanceof byte[]) {
            return a.g(this.f98077a, (byte[]) obj);
        }
        return false;
    }

    public int hashCode() {
        int s02 = a.s0(this.f98077a);
        BigInteger bigInteger = this.f98079c;
        if (bigInteger != null) {
            s02 ^= bigInteger.hashCode();
        }
        org.bouncycastle.asn1.x500.d dVar = this.f98078b;
        return dVar != null ? s02 ^ dVar.hashCode() : s02;
    }
}

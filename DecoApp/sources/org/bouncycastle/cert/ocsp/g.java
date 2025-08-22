package org.bouncycastle.cert.ocsp;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Exception;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.ocsp.a;
import org.bouncycastle.asn1.ocsp.e;
import org.bouncycastle.asn1.ocsp.k;
import org.bouncycastle.asn1.s;
import org.bouncycastle.cert.CertIOException;

public class g {

    /* renamed from: b  reason: collision with root package name */
    public static final int f97990b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f97991c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97992d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f97993e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97994f = 5;

    /* renamed from: g  reason: collision with root package name */
    public static final int f97995g = 6;

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.ocsp.g f97996a;

    public g(InputStream inputStream) throws IOException {
        this(new s(inputStream));
    }

    public g(org.bouncycastle.asn1.ocsp.g gVar) {
        this.f97996a = gVar;
    }

    private g(s sVar) throws IOException {
        try {
            org.bouncycastle.asn1.ocsp.g J = org.bouncycastle.asn1.ocsp.g.J(sVar.r());
            this.f97996a = J;
            if (J == null) {
                throw new CertIOException("malformed response: no response data found");
            }
        } catch (IllegalArgumentException e10) {
            throw new CertIOException("malformed response: " + e10.getMessage(), e10);
        } catch (ClassCastException e11) {
            throw new CertIOException("malformed response: " + e11.getMessage(), e11);
        } catch (ASN1Exception e12) {
            throw new CertIOException("malformed response: " + e12.getMessage(), e12);
        }
    }

    public g(byte[] bArr) throws IOException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    public byte[] a() throws IOException {
        return this.f97996a.getEncoded();
    }

    public Object b() throws OCSPException {
        k L = this.f97996a.L();
        if (L == null) {
            return null;
        }
        if (!L.Q().T(e.f96640b)) {
            return L.L();
        }
        try {
            return new a(a.K(c0.V(L.L().b0())));
        } catch (Exception e10) {
            throw new OCSPException("problem decoding object: " + e10, e10);
        }
    }

    public int c() {
        return this.f97996a.Q().K();
    }

    public org.bouncycastle.asn1.ocsp.g d() {
        return this.f97996a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return this.f97996a.equals(((g) obj).f97996a);
    }

    public int hashCode() {
        return this.f97996a.hashCode();
    }
}

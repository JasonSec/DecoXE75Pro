package org.bouncycastle.x509;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.f;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.util.a;

public class y implements l {

    /* renamed from: a  reason: collision with root package name */
    private f f102558a;

    /* renamed from: b  reason: collision with root package name */
    private Date f102559b;

    /* renamed from: c  reason: collision with root package name */
    private Date f102560c;

    public y(InputStream inputStream) throws IOException {
        this(e(inputStream));
    }

    y(f fVar) throws IOException {
        this.f102558a = fVar;
        try {
            this.f102560c = fVar.J().J().K().c0();
            this.f102559b = fVar.J().J().L().c0();
        } catch (ParseException unused) {
            throw new IOException("invalid data structure in certificate!");
        }
    }

    public y(byte[] bArr) throws IOException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    private Set c(boolean z10) {
        z L = this.f102558a.J().L();
        if (L == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Enumeration a02 = L.a0();
        while (a02.hasMoreElements()) {
            org.bouncycastle.asn1.y yVar = (org.bouncycastle.asn1.y) a02.nextElement();
            if (L.L(yVar).V() == z10) {
                hashSet.add(yVar.d0());
            }
        }
        return hashSet;
    }

    private static f e(InputStream inputStream) throws IOException {
        try {
            return f.K(new s(inputStream).r());
        } catch (IOException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IOException("exception decoding certificate structure: " + e11.toString());
        }
    }

    public a a() {
        return new a((f0) this.f102558a.J().Q().o());
    }

    public j[] b(String str) {
        f0 K = this.f102558a.J().K();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != K.size(); i10++) {
            j jVar = new j(K.c0(i10));
            if (jVar.J().equals(str)) {
                arrayList.add(jVar);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (j[]) arrayList.toArray(new j[arrayList.size()]);
    }

    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
        checkValidity(new Date());
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        if (date.after(getNotAfter())) {
            throw new CertificateExpiredException("certificate expired on " + getNotAfter());
        } else if (date.before(getNotBefore())) {
            throw new CertificateNotYetValidException("certificate not valid till " + getNotBefore());
        }
    }

    public j[] d() {
        f0 K = this.f102558a.J().K();
        j[] jVarArr = new j[K.size()];
        for (int i10 = 0; i10 != K.size(); i10++) {
            jVarArr[i10] = new j(K.c0(i10));
        }
        return jVarArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        try {
            return a.g(getEncoded(), ((l) obj).getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    public b g() {
        return new b(this.f102558a.J().V());
    }

    public Set getCriticalExtensionOIDs() {
        return c(true);
    }

    public byte[] getEncoded() throws IOException {
        return this.f102558a.getEncoded();
    }

    public byte[] getExtensionValue(String str) {
        org.bouncycastle.asn1.x509.y L;
        z L2 = this.f102558a.J().L();
        if (L2 == null || (L = L2.L(new org.bouncycastle.asn1.y(str))) == null) {
            return null;
        }
        try {
            return L.Q().G(j.f96487a);
        } catch (Exception e10) {
            throw new RuntimeException("error encoding " + e10.toString());
        }
    }

    public boolean[] getIssuerUniqueID() {
        d W = this.f102558a.J().W();
        if (W == null) {
            return null;
        }
        byte[] Z = W.Z();
        int length = (Z.length * 8) - W.i();
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 != length; i10++) {
            zArr[i10] = (Z[i10 / 8] & (128 >>> (i10 % 8))) != 0;
        }
        return zArr;
    }

    public Set getNonCriticalExtensionOIDs() {
        return c(false);
    }

    public Date getNotAfter() {
        return this.f102560c;
    }

    public Date getNotBefore() {
        return this.f102559b;
    }

    public BigInteger getSerialNumber() {
        return this.f102558a.J().X().c0();
    }

    public byte[] getSignature() {
        return this.f102558a.Q().d0();
    }

    public int getVersion() {
        return this.f102558a.J().Z().i0() + 1;
    }

    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        return criticalExtensionOIDs != null && !criticalExtensionOIDs.isEmpty();
    }

    public int hashCode() {
        try {
            return a.s0(getEncoded());
        } catch (IOException unused) {
            return 0;
        }
    }

    public final void verify(PublicKey publicKey, String str) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        if (this.f102558a.L().equals(this.f102558a.J().Y())) {
            Signature instance = Signature.getInstance(this.f102558a.L().J().d0(), str);
            instance.initVerify(publicKey);
            try {
                instance.update(this.f102558a.J().getEncoded());
                if (!instance.verify(getSignature())) {
                    throw new InvalidKeyException("Public key presented not for certificate signature");
                }
            } catch (IOException unused) {
                throw new SignatureException("Exception encoding certificate info object");
            }
        } else {
            throw new CertificateException("Signature algorithm in certificate info not same as outer certificate");
        }
    }
}

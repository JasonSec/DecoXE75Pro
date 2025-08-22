package org.bouncycastle.cert;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.asn1.x509.e;
import org.bouncycastle.asn1.x509.f;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.h;
import org.bouncycastle.util.g;

public class X509AttributeCertificateHolder implements g, Serializable {
    private static e[] EMPTY_ARRAY = new e[0];
    private static final long serialVersionUID = 20170722001L;
    private transient f attrCert;
    private transient z extensions;

    public X509AttributeCertificateHolder(f fVar) {
        init(fVar);
    }

    public X509AttributeCertificateHolder(byte[] bArr) throws IOException {
        this(parseBytes(bArr));
    }

    private void init(f fVar) {
        this.attrCert = fVar;
        this.extensions = fVar.J().L();
    }

    private static f parseBytes(byte[] bArr) throws IOException {
        try {
            return f.K(c.q(bArr));
        } catch (ClassCastException e10) {
            throw new CertIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(f.K(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509AttributeCertificateHolder)) {
            return false;
        }
        return this.attrCert.equals(((X509AttributeCertificateHolder) obj).attrCert);
    }

    public e[] getAttributes() {
        f0 K = this.attrCert.J().K();
        e[] eVarArr = new e[K.size()];
        for (int i10 = 0; i10 != K.size(); i10++) {
            eVarArr[i10] = e.Q(K.c0(i10));
        }
        return eVarArr;
    }

    public e[] getAttributes(y yVar) {
        f0 K = this.attrCert.J().K();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != K.size(); i10++) {
            e Q = e.Q(K.c0(i10));
            if (Q.J().T(yVar)) {
                arrayList.add(Q);
            }
        }
        return arrayList.size() == 0 ? EMPTY_ARRAY : (e[]) arrayList.toArray(new e[arrayList.size()]);
    }

    public Set getCriticalExtensionOIDs() {
        return c.m(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.attrCert.getEncoded();
    }

    public org.bouncycastle.asn1.x509.y getExtension(y yVar) {
        z zVar = this.extensions;
        if (zVar != null) {
            return zVar.L(yVar);
        }
        return null;
    }

    public List getExtensionOIDs() {
        return c.n(this.extensions);
    }

    public z getExtensions() {
        return this.extensions;
    }

    public a getHolder() {
        return new a((f0) this.attrCert.J().Q().o());
    }

    public b getIssuer() {
        return new b(this.attrCert.J().V());
    }

    public boolean[] getIssuerUniqueID() {
        return c.b(this.attrCert.J().W());
    }

    public Set getNonCriticalExtensionOIDs() {
        return c.o(this.extensions);
    }

    public Date getNotAfter() {
        return c.r(this.attrCert.J().J().K());
    }

    public Date getNotBefore() {
        return c.r(this.attrCert.J().J().L());
    }

    public BigInteger getSerialNumber() {
        return this.attrCert.J().X().c0();
    }

    public byte[] getSignature() {
        return this.attrCert.Q().d0();
    }

    public b getSignatureAlgorithm() {
        return this.attrCert.L();
    }

    public int getVersion() {
        return this.attrCert.J().Z().i0() + 1;
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.attrCert.hashCode();
    }

    public boolean isSignatureValid(h hVar) throws CertException {
        org.bouncycastle.asn1.x509.g J = this.attrCert.J();
        if (c.p(J.Y(), this.attrCert.L())) {
            try {
                org.bouncycastle.operator.g a10 = hVar.a(J.Y());
                OutputStream outputStream = a10.getOutputStream();
                J.E(outputStream, j.f96487a);
                outputStream.close();
                return a10.verify(getSignature());
            } catch (Exception e10) {
                throw new CertException("unable to process signature: " + e10.getMessage(), e10);
            }
        } else {
            throw new CertException("signature invalid - algorithm identifier mismatch");
        }
    }

    public boolean isValidOn(Date date) {
        d J = this.attrCert.J().J();
        return !date.before(c.r(J.L())) && !date.after(c.r(J.K()));
    }

    public f toASN1Structure() {
        return this.attrCert;
    }
}

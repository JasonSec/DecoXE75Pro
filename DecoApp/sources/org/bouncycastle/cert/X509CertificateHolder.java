package org.bouncycastle.cert;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.e1;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.operator.h;
import org.bouncycastle.util.g;

public class X509CertificateHolder implements g, Serializable {
    private static final long serialVersionUID = 20170722001L;
    private transient z extensions;
    private transient o x509Certificate;

    public X509CertificateHolder(o oVar) {
        init(oVar);
    }

    public X509CertificateHolder(byte[] bArr) throws IOException {
        this(parseBytes(bArr));
    }

    private void init(o oVar) {
        this.x509Certificate = oVar;
        this.extensions = oVar.Z().K();
    }

    private static o parseBytes(byte[] bArr) throws IOException {
        try {
            return o.K(c.q(bArr));
        } catch (ClassCastException e10) {
            throw new CertIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(o.K(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509CertificateHolder)) {
            return false;
        }
        return this.x509Certificate.equals(((X509CertificateHolder) obj).x509Certificate);
    }

    public Set getCriticalExtensionOIDs() {
        return c.m(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.x509Certificate.getEncoded();
    }

    public y getExtension(org.bouncycastle.asn1.y yVar) {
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

    public d getIssuer() {
        return d.L(this.x509Certificate.Q());
    }

    public Set getNonCriticalExtensionOIDs() {
        return c.o(this.extensions);
    }

    public Date getNotAfter() {
        return this.x509Certificate.J().J();
    }

    public Date getNotBefore() {
        return this.x509Certificate.W().J();
    }

    public BigInteger getSerialNumber() {
        return this.x509Certificate.S().c0();
    }

    public byte[] getSignature() {
        return this.x509Certificate.T().d0();
    }

    public b getSignatureAlgorithm() {
        return this.x509Certificate.V();
    }

    public d getSubject() {
        return d.L(this.x509Certificate.X());
    }

    public c1 getSubjectPublicKeyInfo() {
        return this.x509Certificate.Y();
    }

    public int getVersion() {
        return this.x509Certificate.b0();
    }

    public int getVersionNumber() {
        return this.x509Certificate.b0();
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.x509Certificate.hashCode();
    }

    public boolean isSignatureValid(h hVar) throws CertException {
        e1 Z = this.x509Certificate.Z();
        if (c.p(Z.W(), this.x509Certificate.V())) {
            try {
                org.bouncycastle.operator.g a10 = hVar.a(Z.W());
                OutputStream outputStream = a10.getOutputStream();
                Z.E(outputStream, j.f96487a);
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
        return !date.before(this.x509Certificate.W().J()) && !date.after(this.x509Certificate.J().J());
    }

    public o toASN1Structure() {
        return this.x509Certificate;
    }
}

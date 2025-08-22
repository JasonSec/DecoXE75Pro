package org.bouncycastle.cert;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.operator.h;
import org.bouncycastle.util.g;

public class X509CRLHolder implements g, Serializable {
    private static final long serialVersionUID = 20170722001L;
    private transient z extensions;
    private transient boolean isIndirect;
    private transient c0 issuerName;
    private transient p x509CRL;

    public X509CRLHolder(InputStream inputStream) throws IOException {
        this(parseStream(inputStream));
    }

    public X509CRLHolder(p pVar) {
        init(pVar);
    }

    public X509CRLHolder(byte[] bArr) throws IOException {
        this(parseStream(new ByteArrayInputStream(bArr)));
    }

    private void init(p pVar) {
        this.x509CRL = pVar;
        z J = pVar.X().J();
        this.extensions = J;
        this.isIndirect = isIndirectCRL(J);
        this.issuerName = new c0(new b0(pVar.L()));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
        r2 = r2.L(org.bouncycastle.asn1.x509.y.f97638p);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isIndirectCRL(org.bouncycastle.asn1.x509.z r2) {
        /*
            r0 = 0
            if (r2 != 0) goto L_0x0004
            return r0
        L_0x0004:
            org.bouncycastle.asn1.y r1 = org.bouncycastle.asn1.x509.y.f97638p
            org.bouncycastle.asn1.x509.y r2 = r2.L(r1)
            if (r2 == 0) goto L_0x001b
            org.bouncycastle.asn1.h r2 = r2.T()
            org.bouncycastle.asn1.x509.i0 r2 = org.bouncycastle.asn1.x509.i0.Q(r2)
            boolean r2 = r2.V()
            if (r2 == 0) goto L_0x001b
            r0 = 1
        L_0x001b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.X509CRLHolder.isIndirectCRL(org.bouncycastle.asn1.x509.z):boolean");
    }

    private static p parseStream(InputStream inputStream) throws IOException {
        try {
            org.bouncycastle.asn1.c0 r10 = new s(inputStream, true).r();
            if (r10 != null) {
                return p.J(r10);
            }
            throw new IOException("no content found");
        } catch (ClassCastException e10) {
            throw new CertIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(p.J(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509CRLHolder)) {
            return false;
        }
        return this.x509CRL.equals(((X509CRLHolder) obj).x509CRL);
    }

    public Set getCriticalExtensionOIDs() {
        return c.m(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.x509CRL.getEncoded();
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
        return d.L(this.x509CRL.L());
    }

    public Date getNextUpdate() {
        j1 Q = this.x509CRL.Q();
        if (Q != null) {
            return Q.J();
        }
        return null;
    }

    public Set getNonCriticalExtensionOIDs() {
        return c.o(this.extensions);
    }

    public d getRevokedCertificate(BigInteger bigInteger) {
        y L;
        c0 c0Var = this.issuerName;
        Enumeration S = this.x509CRL.S();
        while (S.hasMoreElements()) {
            d1.b bVar = (d1.b) S.nextElement();
            if (bVar.Q().f0(bigInteger)) {
                return new d(bVar, this.isIndirect, c0Var);
            }
            if (this.isIndirect && bVar.S() && (L = bVar.J().L(y.f97639q)) != null) {
                c0Var = c0.L(L.T());
            }
        }
        return null;
    }

    public Collection getRevokedCertificates() {
        ArrayList arrayList = new ArrayList(this.x509CRL.T().length);
        c0 c0Var = this.issuerName;
        Enumeration S = this.x509CRL.S();
        while (S.hasMoreElements()) {
            d dVar = new d((d1.b) S.nextElement(), this.isIndirect, c0Var);
            arrayList.add(dVar);
            c0Var = dVar.a();
        }
        return arrayList;
    }

    public Date getThisUpdate() {
        return this.x509CRL.Y().J();
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.x509CRL.hashCode();
    }

    public boolean isSignatureValid(h hVar) throws CertException {
        d1 X = this.x509CRL.X();
        if (c.p(X.W(), this.x509CRL.W())) {
            try {
                org.bouncycastle.operator.g a10 = hVar.a(X.W());
                OutputStream outputStream = a10.getOutputStream();
                X.E(outputStream, j.f96487a);
                outputStream.close();
                return a10.verify(this.x509CRL.V().d0());
            } catch (Exception e10) {
                throw new CertException("unable to process signature: " + e10.getMessage(), e10);
            }
        } else {
            throw new CertException("signature invalid - algorithm identifier mismatch");
        }
    }

    public p toASN1Structure() {
        return this.x509CRL;
    }
}

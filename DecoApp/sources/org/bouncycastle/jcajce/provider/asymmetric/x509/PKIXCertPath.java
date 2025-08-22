package org.bouncycastle.jcajce.provider.asymmetric.x509;

import ep.f;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchProviderException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.pkcs.g;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.openssl.i;

public class PKIXCertPath extends CertPath {
    static final List certPathEncodings;
    private List certificates;
    private final d helper;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add(i.f100904j);
        certPathEncodings = Collections.unmodifiableList(arrayList);
    }

    PKIXCertPath(InputStream inputStream, String str) throws CertificateException {
        super("X.509");
        b bVar = new b();
        this.helper = bVar;
        try {
            if (!str.equalsIgnoreCase("PkiPath")) {
                if (!str.equalsIgnoreCase(i.f100904j)) {
                    if (!str.equalsIgnoreCase("PEM")) {
                        throw new CertificateException("unsupported encoding: " + str);
                    }
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                this.certificates = new ArrayList();
                CertificateFactory l10 = bVar.l("X.509");
                while (true) {
                    Certificate generateCertificate = l10.generateCertificate(bufferedInputStream);
                    if (generateCertificate == null) {
                        break;
                    }
                    this.certificates.add(generateCertificate);
                }
            } else {
                c0 r10 = new s(inputStream).r();
                if (r10 instanceof f0) {
                    Enumeration d02 = ((f0) r10).d0();
                    this.certificates = new ArrayList();
                    CertificateFactory l11 = bVar.l("X.509");
                    while (d02.hasMoreElements()) {
                        this.certificates.add(0, l11.generateCertificate(new ByteArrayInputStream(((h) d02.nextElement()).o().G(j.f96487a))));
                    }
                } else {
                    throw new CertificateException("input stream does not contain a ASN1 SEQUENCE while reading PkiPath encoded data to load CertPath");
                }
            }
            this.certificates = sortCerts(this.certificates);
        } catch (IOException e10) {
            throw new CertificateException("IOException throw while decoding CertPath:\n" + e10.toString());
        } catch (NoSuchProviderException e11) {
            throw new CertificateException("BouncyCastle provider not found while trying to get a CertificateFactory:\n" + e11.toString());
        }
    }

    PKIXCertPath(List list) {
        super("X.509");
        this.helper = new b();
        this.certificates = sortCerts(new ArrayList(list));
    }

    private List sortCerts(List list) {
        boolean z10;
        boolean z11;
        if (list.size() < 2) {
            return list;
        }
        X500Principal issuerX500Principal = ((X509Certificate) list.get(0)).getIssuerX500Principal();
        int i10 = 1;
        while (true) {
            if (i10 != list.size()) {
                if (!issuerX500Principal.equals(((X509Certificate) list.get(i10)).getSubjectX500Principal())) {
                    z10 = false;
                    break;
                }
                issuerX500Principal = ((X509Certificate) list.get(i10)).getIssuerX500Principal();
                i10++;
            } else {
                z10 = true;
                break;
            }
        }
        if (z10) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list);
        for (int i11 = 0; i11 < list.size(); i11++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i11);
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            int i12 = 0;
            while (true) {
                if (i12 == list.size()) {
                    z11 = false;
                    break;
                } else if (((X509Certificate) list.get(i12)).getIssuerX500Principal().equals(subjectX500Principal)) {
                    z11 = true;
                    break;
                } else {
                    i12++;
                }
            }
            if (!z11) {
                arrayList.add(x509Certificate);
                list.remove(i11);
            }
        }
        if (arrayList.size() > 1) {
            return arrayList2;
        }
        for (int i13 = 0; i13 != arrayList.size(); i13++) {
            X500Principal issuerX500Principal2 = ((X509Certificate) arrayList.get(i13)).getIssuerX500Principal();
            int i14 = 0;
            while (true) {
                if (i14 >= list.size()) {
                    break;
                }
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i14);
                if (issuerX500Principal2.equals(x509Certificate2.getSubjectX500Principal())) {
                    arrayList.add(x509Certificate2);
                    list.remove(i14);
                    break;
                }
                i14++;
            }
        }
        return list.size() > 0 ? arrayList2 : arrayList;
    }

    private c0 toASN1Object(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new s(x509Certificate.getEncoded()).r();
        } catch (Exception e10) {
            throw new CertificateEncodingException("Exception while encoding certificate: " + e10.toString());
        }
    }

    private byte[] toDEREncoded(h hVar) throws CertificateEncodingException {
        try {
            return hVar.o().G(j.f96487a);
        } catch (IOException e10) {
            throw new CertificateEncodingException("Exception thrown: " + e10);
        }
    }

    public List getCertificates() {
        return Collections.unmodifiableList(new ArrayList(this.certificates));
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        Iterator encodings = getEncodings();
        if (!encodings.hasNext()) {
            return null;
        }
        Object next = encodings.next();
        if (next instanceof String) {
            return getEncoded((String) next);
        }
        return null;
    }

    public byte[] getEncoded(String str) throws CertificateEncodingException {
        if (str.equalsIgnoreCase("PkiPath")) {
            org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i();
            List list = this.certificates;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                iVar.a(toASN1Object((X509Certificate) listIterator.previous()));
            }
            return toDEREncoded(new j2(iVar));
        }
        int i10 = 0;
        if (str.equalsIgnoreCase(i.f100904j)) {
            g gVar = new g(org.bouncycastle.asn1.pkcs.s.S5, (h) null);
            org.bouncycastle.asn1.i iVar2 = new org.bouncycastle.asn1.i();
            while (i10 != this.certificates.size()) {
                iVar2.a(toASN1Object((X509Certificate) this.certificates.get(i10)));
                i10++;
            }
            return toDEREncoded(new g(org.bouncycastle.asn1.pkcs.s.T5, new org.bouncycastle.asn1.pkcs.c0(new t(1), new l2(), gVar, new l2(iVar2), (h0) null, new l2())));
        } else if (str.equalsIgnoreCase("PEM")) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            f fVar = new f(new OutputStreamWriter(byteArrayOutputStream));
            while (i10 != this.certificates.size()) {
                try {
                    fVar.e(new ep.b(i.f100900f, ((X509Certificate) this.certificates.get(i10)).getEncoded()));
                    i10++;
                } catch (Exception unused) {
                    throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
                }
            }
            fVar.close();
            return byteArrayOutputStream.toByteArray();
        } else {
            throw new CertificateEncodingException("unsupported encoding: " + str);
        }
    }

    public Iterator getEncodings() {
        return certPathEncodings.iterator();
    }
}

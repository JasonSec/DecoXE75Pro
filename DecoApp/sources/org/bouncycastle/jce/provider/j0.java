package org.bouncycastle.jce.provider;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.q;
import org.bouncycastle.x509.p;
import org.bouncycastle.x509.util.StreamParsingException;
import org.bouncycastle.x509.v;

public class j0 extends v {

    /* renamed from: a  reason: collision with root package name */
    private InputStream f99721a = null;

    private p d(InputStream inputStream) throws IOException, CertificateParsingException {
        return new p(q.K((f0) new s(inputStream).r()));
    }

    public void a(InputStream inputStream) {
        this.f99721a = inputStream;
        if (!inputStream.markSupported()) {
            this.f99721a = new BufferedInputStream(this.f99721a);
        }
    }

    public Object b() throws StreamParsingException {
        try {
            this.f99721a.mark(10);
            if (this.f99721a.read() == -1) {
                return null;
            }
            this.f99721a.reset();
            return d(this.f99721a);
        } catch (Exception e10) {
            throw new StreamParsingException(e10.toString(), e10);
        }
    }

    public Collection c() throws StreamParsingException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            p pVar = (p) b();
            if (pVar == null) {
                return arrayList;
            }
            arrayList.add(pVar);
        }
    }
}

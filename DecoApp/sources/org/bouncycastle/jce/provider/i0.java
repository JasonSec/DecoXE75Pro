package org.bouncycastle.jce.provider;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.c0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.y;
import org.bouncycastle.x509.util.StreamParsingException;
import org.bouncycastle.x509.v;

public class i0 extends v {

    /* renamed from: d  reason: collision with root package name */
    private static final n f99714d = new n("CRL");

    /* renamed from: a  reason: collision with root package name */
    private h0 f99715a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f99716b = 0;

    /* renamed from: c  reason: collision with root package name */
    private InputStream f99717c = null;

    private CRL d() throws CRLException {
        h0 h0Var = this.f99715a;
        if (h0Var == null || this.f99716b >= h0Var.size()) {
            return null;
        }
        h0 h0Var2 = this.f99715a;
        int i10 = this.f99716b;
        this.f99716b = i10 + 1;
        return new h0(p.J(h0Var2.b0(i10)));
    }

    private CRL e(InputStream inputStream) throws IOException, CRLException {
        f0 f0Var = (f0) new s(inputStream).r();
        if (f0Var.size() <= 1 || !(f0Var.c0(0) instanceof y) || !f0Var.c0(0).equals(org.bouncycastle.asn1.pkcs.s.T5)) {
            return new h0(p.J(f0Var));
        }
        this.f99715a = new c0(f0.b0((n0) f0Var.c0(1), true)).J();
        return d();
    }

    private CRL f(InputStream inputStream) throws IOException, CRLException {
        f0 b10 = f99714d.b(inputStream);
        if (b10 != null) {
            return new h0(p.J(b10));
        }
        return null;
    }

    public void a(InputStream inputStream) {
        this.f99717c = inputStream;
        this.f99715a = null;
        this.f99716b = 0;
        if (!inputStream.markSupported()) {
            this.f99717c = new BufferedInputStream(this.f99717c);
        }
    }

    public Object b() throws StreamParsingException {
        try {
            h0 h0Var = this.f99715a;
            if (h0Var == null) {
                this.f99717c.mark(10);
                int read = this.f99717c.read();
                if (read == -1) {
                    return null;
                }
                if (read != 48) {
                    this.f99717c.reset();
                    return f(this.f99717c);
                }
                this.f99717c.reset();
                return e(this.f99717c);
            } else if (this.f99716b != h0Var.size()) {
                return d();
            } else {
                this.f99715a = null;
                this.f99716b = 0;
                return null;
            }
        } catch (Exception e10) {
            throw new StreamParsingException(e10.toString(), e10);
        }
    }

    public Collection c() throws StreamParsingException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            CRL crl = (CRL) b();
            if (crl == null) {
                return arrayList;
            }
            arrayList.add(crl);
        }
    }
}

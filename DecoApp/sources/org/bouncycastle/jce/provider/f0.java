package org.bouncycastle.jce.provider;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.c0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.openssl.i;
import org.bouncycastle.x509.l;
import org.bouncycastle.x509.util.StreamParsingException;
import org.bouncycastle.x509.v;
import org.bouncycastle.x509.y;

public class f0 extends v {

    /* renamed from: d  reason: collision with root package name */
    private static final n f99696d = new n(i.f100906l);

    /* renamed from: a  reason: collision with root package name */
    private h0 f99697a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f99698b = 0;

    /* renamed from: c  reason: collision with root package name */
    private InputStream f99699c = null;

    private l d() throws IOException {
        if (this.f99697a == null) {
            return null;
        }
        while (this.f99698b < this.f99697a.size()) {
            h0 h0Var = this.f99697a;
            int i10 = this.f99698b;
            this.f99698b = i10 + 1;
            h b02 = h0Var.b0(i10);
            if (b02 instanceof n0) {
                n0 n0Var = (n0) b02;
                if (n0Var.n() == 2) {
                    return new y(org.bouncycastle.asn1.f0.b0(n0Var, false).getEncoded());
                }
            }
        }
        return null;
    }

    private l e(InputStream inputStream) throws IOException {
        org.bouncycastle.asn1.f0 a02 = org.bouncycastle.asn1.f0.a0(new s(inputStream).r());
        if (a02.size() <= 1 || !(a02.c0(0) instanceof org.bouncycastle.asn1.y) || !a02.c0(0).equals(org.bouncycastle.asn1.pkcs.s.T5)) {
            return new y(a02.getEncoded());
        }
        this.f99697a = new c0(org.bouncycastle.asn1.f0.b0((n0) a02.c0(1), true)).K();
        return d();
    }

    private l f(InputStream inputStream) throws IOException {
        org.bouncycastle.asn1.f0 b10 = f99696d.b(inputStream);
        if (b10 != null) {
            return new y(b10.getEncoded());
        }
        return null;
    }

    public void a(InputStream inputStream) {
        this.f99699c = inputStream;
        this.f99697a = null;
        this.f99698b = 0;
        if (!inputStream.markSupported()) {
            this.f99699c = new BufferedInputStream(this.f99699c);
        }
    }

    public Object b() throws StreamParsingException {
        try {
            h0 h0Var = this.f99697a;
            if (h0Var == null) {
                this.f99699c.mark(10);
                int read = this.f99699c.read();
                if (read == -1) {
                    return null;
                }
                if (read != 48) {
                    this.f99699c.reset();
                    return f(this.f99699c);
                }
                this.f99699c.reset();
                return e(this.f99699c);
            } else if (this.f99698b != h0Var.size()) {
                return d();
            } else {
                this.f99697a = null;
                this.f99698b = 0;
                return null;
            }
        } catch (Exception e10) {
            throw new StreamParsingException(e10.toString(), e10);
        }
    }

    public Collection c() throws StreamParsingException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            l lVar = (l) b();
            if (lVar == null) {
                return arrayList;
            }
            arrayList.add(lVar);
        }
    }
}

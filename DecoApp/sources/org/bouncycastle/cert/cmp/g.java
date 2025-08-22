package org.bouncycastle.cert.cmp;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.bouncycastle.asn1.cmp.o;
import org.bouncycastle.asn1.cmp.s;
import org.bouncycastle.asn1.cmp.v;
import org.bouncycastle.asn1.cmp.w;
import org.bouncycastle.asn1.cmp.x;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.f;
import org.bouncycastle.operator.y;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private x f97820a;

    /* renamed from: b  reason: collision with root package name */
    private s f97821b;

    /* renamed from: c  reason: collision with root package name */
    private List f97822c;

    /* renamed from: d  reason: collision with root package name */
    private List f97823d;

    public g(int i10, b0 b0Var, b0 b0Var2) {
        this.f97822c = new ArrayList();
        this.f97823d = new ArrayList();
        this.f97820a = new x(i10, b0Var, b0Var2);
    }

    public g(b0 b0Var, b0 b0Var2) {
        this(2, b0Var, b0Var2);
    }

    private byte[] e(y yVar, w wVar, s sVar) throws IOException {
        i iVar = new i();
        iVar.a(wVar);
        iVar.a(sVar);
        OutputStream outputStream = yVar.getOutputStream();
        outputStream.write(new j2(iVar).G(j.f96487a));
        outputStream.close();
        return yVar.getMac();
    }

    private byte[] f(f fVar, w wVar, s sVar) throws IOException {
        i iVar = new i();
        iVar.a(wVar);
        iVar.a(sVar);
        OutputStream outputStream = fVar.getOutputStream();
        outputStream.write(new j2(iVar).G(j.f96487a));
        outputStream.close();
        return fVar.getSignature();
    }

    private void g(b bVar) {
        this.f97820a.j(bVar);
        if (!this.f97822c.isEmpty()) {
            this.f97820a.h((o[]) this.f97822c.toArray(new o[this.f97822c.size()]));
        }
    }

    private f h(w wVar, u1 u1Var) {
        if (this.f97823d.isEmpty()) {
            return new f(new org.bouncycastle.asn1.cmp.y(wVar, this.f97821b, u1Var));
        }
        int size = this.f97823d.size();
        org.bouncycastle.asn1.cmp.b[] bVarArr = new org.bouncycastle.asn1.cmp.b[size];
        for (int i10 = 0; i10 != size; i10++) {
            bVarArr[i10] = new org.bouncycastle.asn1.cmp.b(((X509CertificateHolder) this.f97823d.get(i10)).toASN1Structure());
        }
        return new f(new org.bouncycastle.asn1.cmp.y(wVar, this.f97821b, u1Var, bVarArr));
    }

    public g a(X509CertificateHolder x509CertificateHolder) {
        this.f97823d.add(x509CertificateHolder);
        return this;
    }

    public g b(o oVar) {
        this.f97822c.add(oVar);
        return this;
    }

    public f c(f fVar) throws CMPException {
        if (this.f97821b != null) {
            g(fVar.a());
            w b10 = this.f97820a.b();
            try {
                return h(b10, new u1(f(fVar, b10, this.f97821b)));
            } catch (IOException e10) {
                throw new CMPException("unable to encode signature input: " + e10.getMessage(), e10);
            }
        } else {
            throw new IllegalStateException("body must be set before building");
        }
    }

    public f d(y yVar) throws CMPException {
        if (this.f97821b != null) {
            g(yVar.a());
            w b10 = this.f97820a.b();
            try {
                return h(b10, new u1(e(yVar, b10, this.f97821b)));
            } catch (IOException e10) {
                throw new CMPException("unable to encode MAC input: " + e10.getMessage(), e10);
            }
        } else {
            throw new IllegalStateException("body must be set before building");
        }
    }

    public g i(s sVar) {
        this.f97821b = sVar;
        return this;
    }

    public g j(v vVar) {
        this.f97820a.e(vVar);
        return this;
    }

    public g k(Date date) {
        this.f97820a.i(new org.bouncycastle.asn1.o(date));
        return this;
    }

    public g l(byte[] bArr) {
        this.f97820a.l(bArr);
        return this;
    }

    public g m(byte[] bArr) {
        this.f97820a.n(bArr);
        return this;
    }

    public g n(byte[] bArr) {
        this.f97820a.p(bArr);
        return this;
    }

    public g o(byte[] bArr) {
        this.f97820a.r(bArr);
        return this;
    }

    public g p(byte[] bArr) {
        this.f97820a.t(bArr);
        return this;
    }
}

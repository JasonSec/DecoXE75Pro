package org.bouncycastle.cert.cmp;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.cmp.b;
import org.bouncycastle.asn1.cmp.c;
import org.bouncycastle.asn1.cmp.r;
import org.bouncycastle.asn1.cmp.s;
import org.bouncycastle.asn1.cmp.w;
import org.bouncycastle.asn1.cmp.y;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.crmf.k;
import org.bouncycastle.operator.g;
import org.bouncycastle.operator.h;
import org.bouncycastle.util.a;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private y f97819a;

    f(y yVar) {
        if (yVar.Q().T() != null) {
            this.f97819a = yVar;
            return;
        }
        throw new IllegalArgumentException("PKIMessage not protected");
    }

    public f(e eVar) {
        if (eVar.c()) {
            this.f97819a = eVar.e();
            return;
        }
        throw new IllegalArgumentException("PKIMessage not protected");
    }

    private boolean h(byte[] bArr, g gVar) throws IOException {
        i iVar = new i();
        iVar.a(this.f97819a.Q());
        iVar.a(this.f97819a.K());
        OutputStream outputStream = gVar.getOutputStream();
        outputStream.write(new j2(iVar).G(j.f96487a));
        outputStream.close();
        return gVar.verify(bArr);
    }

    public s a() {
        return this.f97819a.K();
    }

    public X509CertificateHolder[] b() {
        b[] L = this.f97819a.L();
        if (L == null) {
            return new X509CertificateHolder[0];
        }
        X509CertificateHolder[] x509CertificateHolderArr = new X509CertificateHolder[L.length];
        for (int i10 = 0; i10 != L.length; i10++) {
            x509CertificateHolderArr[i10] = new X509CertificateHolder(L[i10].S());
        }
        return x509CertificateHolderArr;
    }

    public w c() {
        return this.f97819a.Q();
    }

    public boolean d() {
        return this.f97819a.Q().T().J().T(c.f95676a);
    }

    public y e() {
        return this.f97819a;
    }

    public boolean f(k kVar, char[] cArr) throws CMPException {
        if (c.f95676a.T(this.f97819a.Q().T().J())) {
            try {
                kVar.f(r.J(this.f97819a.Q().T().Q()));
                org.bouncycastle.operator.y b10 = kVar.b(cArr);
                OutputStream outputStream = b10.getOutputStream();
                i iVar = new i();
                iVar.a(this.f97819a.Q());
                iVar.a(this.f97819a.K());
                outputStream.write(new j2(iVar).G(j.f96487a));
                outputStream.close();
                return a.g(b10.getMac(), this.f97819a.T().Z());
            } catch (Exception e10) {
                throw new CMPException("unable to verify MAC: " + e10.getMessage(), e10);
            }
        } else {
            throw new CMPException("protection algorithm not mac based");
        }
    }

    public boolean g(h hVar) throws CMPException {
        try {
            return h(this.f97819a.T().Z(), hVar.a(this.f97819a.Q().T()));
        } catch (Exception e10) {
            throw new CMPException("unable to verify signature: " + e10.getMessage(), e10);
        }
    }
}

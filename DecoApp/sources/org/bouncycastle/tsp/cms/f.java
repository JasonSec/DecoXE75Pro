package org.bouncycastle.tsp.cms;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.cms.a1;
import org.bouncycastle.asn1.cms.x0;
import org.bouncycastle.asn1.cms.z0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.tsp.TSPException;
import org.bouncycastle.tsp.h;
import org.bouncycastle.util.a;

class f {

    /* renamed from: a  reason: collision with root package name */
    private final x0[] f102304a;

    /* renamed from: b  reason: collision with root package name */
    private final e f102305b;

    f(a1 a1Var) throws IOException {
        this.f102305b = new e(a1Var.e());
        this.f102304a = a1Var.f().Q().Q();
    }

    f(z0 z0Var) {
        this.f102305b = new e(z0Var.S());
        this.f102304a = z0Var.T().Q().Q();
    }

    private void b(h hVar, byte[] bArr) throws ImprintDigestInvalidException {
        if (!a.g(bArr, hVar.i().h())) {
            throw new ImprintDigestInvalidException("hash calculated is different from MessageImprintDigest found in TimeStampToken", hVar);
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] a(o oVar) throws CMSException {
        x0[] x0VarArr = this.f102304a;
        x0 x0Var = x0VarArr[x0VarArr.length - 1];
        OutputStream outputStream = oVar.getOutputStream();
        try {
            outputStream.write(x0Var.G(j.f96487a));
            outputStream.close();
            return oVar.c();
        } catch (IOException e10) {
            throw new CMSException("exception calculating hash: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public String c() {
        return this.f102305b.b();
    }

    /* access modifiers changed from: package-private */
    public String d() {
        return this.f102305b.c();
    }

    /* access modifiers changed from: package-private */
    public o e(p pVar) throws OperatorCreationException {
        try {
            o a10 = pVar.a(new b(g(this.f102304a[0]).i().g()));
            j(a10);
            return a10;
        } catch (CMSException e10) {
            throw new OperatorCreationException("unable to extract algorithm ID: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.asn1.cms.b f() {
        return new org.bouncycastle.asn1.cms.b(this.f102305b.d());
    }

    /* access modifiers changed from: package-private */
    public h g(x0 x0Var) throws CMSException {
        try {
            return new h(x0Var.Q());
        } catch (IOException e10) {
            throw new CMSException("unable to parse token data: " + e10.getMessage(), e10);
        } catch (TSPException e11) {
            if (e11.getCause() instanceof CMSException) {
                throw ((CMSException) e11.getCause());
            }
            throw new CMSException("token data invalid: " + e11.getMessage(), e11);
        } catch (IllegalArgumentException e12) {
            throw new CMSException("token data invalid: " + e12.getMessage(), e12);
        }
    }

    /* access modifiers changed from: package-private */
    public h[] h() throws CMSException {
        h[] hVarArr = new h[this.f102304a.length];
        int i10 = 0;
        while (true) {
            x0[] x0VarArr = this.f102304a;
            if (i10 >= x0VarArr.length) {
                return hVarArr;
            }
            hVarArr[i10] = g(x0VarArr[i10]);
            i10++;
        }
    }

    /* access modifiers changed from: package-private */
    public x0[] i() {
        return this.f102304a;
    }

    /* access modifiers changed from: package-private */
    public void j(o oVar) throws CMSException {
        this.f102305b.e(oVar);
    }

    /* access modifiers changed from: package-private */
    public void k(p pVar, byte[] bArr) throws ImprintDigestInvalidException, CMSException {
        int i10 = 0;
        while (true) {
            x0[] x0VarArr = this.f102304a;
            if (i10 < x0VarArr.length) {
                try {
                    h g10 = g(x0VarArr[i10]);
                    if (i10 > 0) {
                        o a10 = pVar.a(g10.i().f());
                        a10.getOutputStream().write(this.f102304a[i10 - 1].G(j.f96487a));
                        bArr = a10.c();
                    }
                    b(g10, bArr);
                    i10++;
                } catch (IOException e10) {
                    throw new CMSException("exception calculating hash: " + e10.getMessage(), e10);
                } catch (OperatorCreationException e11) {
                    throw new CMSException("cannot create digest: " + e11.getMessage(), e11);
                }
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void l(p pVar, byte[] bArr, h hVar) throws ImprintDigestInvalidException, CMSException {
        try {
            byte[] d10 = hVar.d();
            int i10 = 0;
            while (true) {
                x0[] x0VarArr = this.f102304a;
                if (i10 < x0VarArr.length) {
                    try {
                        h g10 = g(x0VarArr[i10]);
                        if (i10 > 0) {
                            o a10 = pVar.a(g10.i().f());
                            a10.getOutputStream().write(this.f102304a[i10 - 1].G(j.f96487a));
                            bArr = a10.c();
                        }
                        b(g10, bArr);
                        if (!a.g(g10.d(), d10)) {
                            i10++;
                        } else {
                            return;
                        }
                    } catch (IOException e10) {
                        throw new CMSException("exception calculating hash: " + e10.getMessage(), e10);
                    } catch (OperatorCreationException e11) {
                        throw new CMSException("cannot create digest: " + e11.getMessage(), e11);
                    }
                } else {
                    throw new ImprintDigestInvalidException("passed in token not associated with timestamps present", hVar);
                }
            }
        } catch (IOException e12) {
            throw new CMSException("exception encoding timeStampToken: " + e12.getMessage(), e12);
        }
    }
}

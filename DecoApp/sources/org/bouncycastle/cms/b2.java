package org.bouncycastle.cms;

import dp.e;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.cms.u0;
import org.bouncycastle.asn1.cms.v0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.f;
import org.bouncycastle.operator.o;
import org.bouncycastle.util.a;

public class b2 {

    /* renamed from: a  reason: collision with root package name */
    private final u0 f21747a;

    /* renamed from: b  reason: collision with root package name */
    private final d f21748b;

    /* renamed from: c  reason: collision with root package name */
    private final d f21749c;

    /* renamed from: d  reason: collision with root package name */
    private final f f21750d;

    /* renamed from: e  reason: collision with root package name */
    private final o f21751e;

    /* renamed from: f  reason: collision with root package name */
    private final b f21752f;

    /* renamed from: g  reason: collision with root package name */
    private final k0 f21753g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f21754h = null;

    /* renamed from: i  reason: collision with root package name */
    private X509CertificateHolder f21755i;

    b2(u0 u0Var, f fVar, b bVar, k0 k0Var) {
        this.f21747a = u0Var;
        this.f21750d = fVar;
        this.f21752f = bVar;
        this.f21751e = null;
        this.f21748b = null;
        this.f21749c = null;
        this.f21753g = k0Var;
    }

    b2(u0 u0Var, f fVar, o oVar, k0 k0Var, d dVar, d dVar2) {
        this.f21747a = u0Var;
        this.f21750d = fVar;
        this.f21752f = oVar.a();
        this.f21751e = oVar;
        this.f21748b = dVar;
        this.f21749c = dVar2;
        this.f21753g = k0Var;
    }

    public b2(b2 b2Var, d dVar, d dVar2) {
        this.f21747a = b2Var.f21747a;
        this.f21750d = b2Var.f21750d;
        this.f21752f = b2Var.f21752f;
        this.f21751e = b2Var.f21751e;
        this.f21753g = b2Var.f21753g;
        this.f21748b = dVar;
        this.f21749c = dVar2;
    }

    private h0 c(org.bouncycastle.asn1.cms.b bVar) {
        if (bVar != null) {
            return new l2(bVar.h());
        }
        return null;
    }

    private Map d(y yVar, b bVar, b bVar2, byte[] bArr) {
        HashMap hashMap = new HashMap();
        if (yVar != null) {
            hashMap.put(d.f21842a, yVar);
        }
        hashMap.put(d.f21845d, bVar);
        hashMap.put(d.f21847f, bVar2);
        hashMap.put(d.f21843b, a.p(bArr));
        return hashMap;
    }

    public v0 a(y yVar) throws CMSException {
        h0 h0Var;
        b bVar;
        h0 h0Var2;
        try {
            b a10 = this.f21753g.a(this.f21750d.a());
            if (this.f21748b != null) {
                bVar = this.f21751e.a();
                this.f21754h = this.f21751e.c();
                h0 c10 = c(this.f21748b.a(Collections.unmodifiableMap(d(yVar, this.f21751e.a(), a10, this.f21754h))));
                OutputStream outputStream = this.f21750d.getOutputStream();
                outputStream.write(c10.G(j.f96487a));
                outputStream.close();
                h0Var = c10;
            } else {
                bVar = this.f21752f;
                o oVar = this.f21751e;
                if (oVar != null) {
                    this.f21754h = oVar.c();
                } else {
                    this.f21754h = null;
                }
                h0Var = null;
            }
            byte[] signature = this.f21750d.getSignature();
            if (this.f21749c != null) {
                Map d10 = d(yVar, bVar, a10, this.f21754h);
                d10.put(d.f21844c, a.p(signature));
                h0Var2 = c(this.f21749c.a(Collections.unmodifiableMap(d10)));
            } else {
                h0Var2 = null;
            }
            return new v0(this.f21747a, (this.f21748b != null || !jn.a.f92163e.T(a10.J())) ? bVar : new b(d.f96608n), h0Var, a10, (z) new f2(signature), h0Var2);
        } catch (IOException e10) {
            throw new CMSException("encoding error.", e10);
        }
    }

    public X509CertificateHolder b() {
        return this.f21755i;
    }

    public byte[] e() {
        byte[] bArr = this.f21754h;
        if (bArr != null) {
            return a.p(bArr);
        }
        return null;
    }

    public OutputStream f() {
        o oVar = this.f21751e;
        return oVar != null ? this.f21748b == null ? new e(this.f21751e.getOutputStream(), this.f21750d.getOutputStream()) : oVar.getOutputStream() : this.f21750d.getOutputStream();
    }

    public b g() {
        return this.f21752f;
    }

    public int h() {
        return this.f21747a.L() ? 3 : 1;
    }

    public u0 i() {
        return this.f21747a;
    }

    public d j() {
        return this.f21748b;
    }

    public d k() {
        return this.f21749c;
    }

    public boolean l() {
        return this.f21755i != null;
    }

    /* access modifiers changed from: package-private */
    public void m(X509CertificateHolder x509CertificateHolder) {
        this.f21755i = x509CertificateHolder;
    }
}

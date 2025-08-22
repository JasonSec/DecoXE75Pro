package org.bouncycastle.cert.path.validations;

import java.io.IOException;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.CertException;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.e;
import org.bouncycastle.cert.path.CertPathValidationException;
import org.bouncycastle.cert.path.c;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.util.m;

public class f implements c {

    /* renamed from: a  reason: collision with root package name */
    private e f98043a;

    /* renamed from: b  reason: collision with root package name */
    private d f98044b;

    /* renamed from: c  reason: collision with root package name */
    private c1 f98045c;

    /* renamed from: d  reason: collision with root package name */
    private b f98046d;

    public f(e eVar) {
        this.f98043a = eVar;
    }

    private boolean a(h hVar) {
        return hVar == null || (hVar instanceof u);
    }

    public m copy() {
        f fVar = new f(this.f98043a);
        fVar.f98046d = this.f98046d;
        fVar.f98044b = this.f98044b;
        fVar.f98045c = this.f98045c;
        return fVar;
    }

    public void d(org.bouncycastle.cert.path.d dVar, X509CertificateHolder x509CertificateHolder) throws CertPathValidationException {
        d dVar2 = this.f98044b;
        if (dVar2 == null || dVar2.equals(x509CertificateHolder.getIssuer())) {
            c1 c1Var = this.f98045c;
            if (c1Var != null) {
                try {
                    if (!x509CertificateHolder.isSignatureValid(this.f98043a.a(c1Var.J().equals(this.f98046d) ? this.f98045c : new c1(this.f98046d, (h) this.f98045c.V())))) {
                        throw new CertPathValidationException("Certificate signature not for public key in parent");
                    }
                } catch (OperatorCreationException e10) {
                    throw new CertPathValidationException("Unable to create verifier: " + e10.getMessage(), e10);
                } catch (CertException e11) {
                    throw new CertPathValidationException("Unable to validate signature: " + e11.getMessage(), e11);
                } catch (IOException e12) {
                    throw new CertPathValidationException("Unable to build public key: " + e12.getMessage(), e12);
                }
            }
            this.f98044b = x509CertificateHolder.getSubject();
            c1 subjectPublicKeyInfo = x509CertificateHolder.getSubjectPublicKeyInfo();
            this.f98045c = subjectPublicKeyInfo;
            b bVar = this.f98046d;
            b J = subjectPublicKeyInfo.J();
            if (bVar != null) {
                if (!J.J().T(this.f98046d.J()) || !a(this.f98045c.J().Q())) {
                    J = this.f98045c.J();
                } else {
                    return;
                }
            }
            this.f98046d = J;
            return;
        }
        throw new CertPathValidationException("Certificate issue does not match parent");
    }

    public void i(m mVar) {
        f fVar = (f) mVar;
        this.f98043a = fVar.f98043a;
        this.f98046d = fVar.f98046d;
        this.f98044b = fVar.f98044b;
        this.f98045c = fVar.f98045c;
    }
}

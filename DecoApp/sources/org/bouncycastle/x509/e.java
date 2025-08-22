package org.bouncycastle.x509;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXParameters;
import java.security.cert.X509CertSelector;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.util.q;

public class e extends f {

    /* renamed from: m  reason: collision with root package name */
    private int f102489m = 5;

    /* renamed from: n  reason: collision with root package name */
    private Set f102490n = Collections.EMPTY_SET;

    public e(Set set, q qVar) throws InvalidAlgorithmParameterException {
        super(set);
        w(qVar);
    }

    public static f g(PKIXParameters pKIXParameters) {
        try {
            e eVar = new e(pKIXParameters.getTrustAnchors(), o.a((X509CertSelector) pKIXParameters.getTargetCertConstraints()));
            eVar.t(pKIXParameters);
            return eVar;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public Set A() {
        return Collections.unmodifiableSet(this.f102490n);
    }

    public int B() {
        return this.f102489m;
    }

    public void C(Set set) {
        if (set == null) {
            Set set2 = Collections.EMPTY_SET;
        } else {
            this.f102490n = new HashSet(set);
        }
    }

    public void D(int i10) {
        if (i10 >= -1) {
            this.f102489m = i10;
            return;
        }
        throw new InvalidParameterException("The maximum path length parameter can not be less than -1.");
    }

    public Object clone() {
        try {
            e eVar = new e(getTrustAnchors(), k());
            eVar.t(this);
            return eVar;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void t(PKIXParameters pKIXParameters) {
        super.t(pKIXParameters);
        if (pKIXParameters instanceof e) {
            e eVar = (e) pKIXParameters;
            this.f102489m = eVar.f102489m;
            this.f102490n = new HashSet(eVar.f102490n);
        }
        if (pKIXParameters instanceof PKIXBuilderParameters) {
            this.f102489m = ((PKIXBuilderParameters) pKIXParameters).getMaxPathLength();
        }
    }
}

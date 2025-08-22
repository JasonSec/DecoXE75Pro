package org.bouncycastle.cms.jcajce;

import java.security.cert.X509CertSelector;
import org.bouncycastle.cert.selector.jcajce.b;
import org.bouncycastle.cms.a2;
import org.bouncycastle.cms.h1;

public class k extends b {
    public X509CertSelector c(h1 h1Var) {
        return a(h1Var.b(), h1Var.d(), h1Var.e());
    }

    public X509CertSelector d(a2 a2Var) {
        return a(a2Var.a(), a2Var.b(), a2Var.d());
    }
}

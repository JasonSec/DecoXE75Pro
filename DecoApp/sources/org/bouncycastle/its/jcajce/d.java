package org.bouncycastle.its.jcajce;

import java.security.Provider;
import org.bouncycastle.its.a;
import org.bouncycastle.oer.its.d2;
import org.bouncycastle.operator.OperatorCreationException;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.operator.jcajce.d f16412a = new org.bouncycastle.operator.jcajce.d();

    public org.bouncycastle.its.d a(a aVar, d2.a aVar2) throws OperatorCreationException {
        return new org.bouncycastle.its.d(aVar, this.f16412a.b(), aVar2);
    }

    public d b(String str) {
        this.f16412a.d(str);
        return this;
    }

    public d c(Provider provider) {
        this.f16412a.e(provider);
        return this;
    }
}

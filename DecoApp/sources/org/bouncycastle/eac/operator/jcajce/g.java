package org.bouncycastle.eac.operator.jcajce;

import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;

class g extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Provider f98095b;

    g(Provider provider) {
        this.f98095b = provider;
    }

    /* access modifiers changed from: protected */
    public Signature a(String str) throws NoSuchAlgorithmException {
        return Signature.getInstance(str, this.f98095b);
    }
}

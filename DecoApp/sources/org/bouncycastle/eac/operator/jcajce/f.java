package org.bouncycastle.eac.operator.jcajce;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;

class f extends b {

    /* renamed from: b  reason: collision with root package name */
    private final String f98094b;

    f(String str) {
        this.f98094b = str;
    }

    /* access modifiers changed from: protected */
    public Signature a(String str) throws NoSuchProviderException, NoSuchAlgorithmException {
        return Signature.getInstance(str, this.f98094b);
    }
}

package org.bouncycastle.eac.jcajce;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;

class e implements b {

    /* renamed from: a  reason: collision with root package name */
    private final Provider f87265a;

    e(Provider provider) {
        this.f87265a = provider;
    }

    public KeyFactory b(String str) throws NoSuchAlgorithmException {
        return KeyFactory.getInstance(str, this.f87265a);
    }
}

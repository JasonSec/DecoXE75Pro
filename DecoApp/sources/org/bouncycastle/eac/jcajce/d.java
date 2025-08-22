package org.bouncycastle.eac.jcajce;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f87264a;

    d(String str) {
        this.f87264a = str;
    }

    public KeyFactory b(String str) throws NoSuchProviderException, NoSuchAlgorithmException {
        return KeyFactory.getInstance(str, this.f87264a);
    }
}

package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import org.bouncycastle.jcajce.util.d;

public abstract class b extends AlgorithmParameterGeneratorSpi {

    /* renamed from: a  reason: collision with root package name */
    private final d f99071a = new org.bouncycastle.jcajce.util.b();

    /* access modifiers changed from: protected */
    public final AlgorithmParameters a(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        return this.f99071a.v(str);
    }
}

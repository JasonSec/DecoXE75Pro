package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;

public abstract class a extends AlgorithmParameterGeneratorSpi {

    /* renamed from: a  reason: collision with root package name */
    private final d f99334a = new b();

    /* renamed from: b  reason: collision with root package name */
    protected SecureRandom f99335b;

    /* renamed from: c  reason: collision with root package name */
    protected int f99336c = 1024;

    /* access modifiers changed from: protected */
    public final AlgorithmParameters a(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        return this.f99334a.v(str);
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, SecureRandom secureRandom) {
        this.f99336c = i10;
        this.f99335b = secureRandom;
    }
}

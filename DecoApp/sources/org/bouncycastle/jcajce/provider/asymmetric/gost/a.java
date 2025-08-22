package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.generators.w;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.b1;
import org.bouncycastle.jcajce.provider.asymmetric.util.b;
import org.bouncycastle.jce.spec.p;

public class a extends b {

    /* renamed from: b  reason: collision with root package name */
    protected SecureRandom f98998b;

    /* renamed from: c  reason: collision with root package name */
    protected int f98999c = 1024;

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGenerateParameters() {
        w wVar = new w();
        SecureRandom secureRandom = this.f98998b;
        if (secureRandom != null) {
            wVar.b(this.f98999c, 2, secureRandom);
        } else {
            wVar.b(this.f98999c, 2, n.f());
        }
        b1 a10 = wVar.a();
        try {
            AlgorithmParameters a11 = a("GOST3410");
            a11.init(new org.bouncycastle.jce.spec.n(new p(a10.b(), a10.c(), a10.a())));
            return a11;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, SecureRandom secureRandom) {
        this.f98999c = i10;
        this.f98998b = secureRandom;
    }

    /* access modifiers changed from: protected */
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for GOST3410 parameter generation.");
    }
}

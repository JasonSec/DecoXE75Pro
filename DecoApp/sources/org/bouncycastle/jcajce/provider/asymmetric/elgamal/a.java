package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.generators.t;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.v0;
import org.bouncycastle.jcajce.provider.asymmetric.util.b;

public class a extends b {

    /* renamed from: b  reason: collision with root package name */
    protected SecureRandom f98977b;

    /* renamed from: c  reason: collision with root package name */
    protected int f98978c = 1024;

    /* renamed from: d  reason: collision with root package name */
    private int f98979d = 0;

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGenerateParameters() {
        t tVar = new t();
        SecureRandom secureRandom = this.f98977b;
        if (secureRandom != null) {
            tVar.b(this.f98978c, 20, secureRandom);
        } else {
            tVar.b(this.f98978c, 20, n.f());
        }
        v0 a10 = tVar.a();
        try {
            AlgorithmParameters a11 = a("ElGamal");
            a11.init(new DHParameterSpec(a10.c(), a10.a(), this.f98979d));
            return a11;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, SecureRandom secureRandom) {
        this.f98978c = i10;
        this.f98977b = secureRandom;
    }

    /* access modifiers changed from: protected */
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof DHGenParameterSpec) {
            DHGenParameterSpec dHGenParameterSpec = (DHGenParameterSpec) algorithmParameterSpec;
            this.f98978c = dHGenParameterSpec.getPrimeSize();
            this.f98979d = dHGenParameterSpec.getExponentSize();
            this.f98977b = secureRandom;
            return;
        }
        throw new InvalidAlgorithmParameterException("DH parameter generator requires a DHGenParameterSpec for initialisation");
    }
}

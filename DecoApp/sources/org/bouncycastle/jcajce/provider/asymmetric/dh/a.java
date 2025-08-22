package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.generators.k;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.jcajce.provider.asymmetric.util.b;
import org.bouncycastle.jcajce.provider.asymmetric.util.n;

public class a extends b {

    /* renamed from: b  reason: collision with root package name */
    protected SecureRandom f98806b;

    /* renamed from: c  reason: collision with root package name */
    protected int f98807c = 2048;

    /* renamed from: d  reason: collision with root package name */
    private int f98808d = 0;

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGenerateParameters() {
        k kVar = new k();
        kVar.b(this.f98807c, n.a(this.f98807c), org.bouncycastle.crypto.n.g(this.f98806b));
        q a10 = kVar.a();
        try {
            AlgorithmParameters a11 = a("DH");
            a11.init(new DHParameterSpec(a10.f(), a10.b(), this.f98808d));
            return a11;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, SecureRandom secureRandom) {
        this.f98807c = i10;
        this.f98806b = secureRandom;
    }

    /* access modifiers changed from: protected */
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof DHGenParameterSpec) {
            DHGenParameterSpec dHGenParameterSpec = (DHGenParameterSpec) algorithmParameterSpec;
            this.f98807c = dHGenParameterSpec.getPrimeSize();
            this.f98808d = dHGenParameterSpec.getExponentSize();
            this.f98806b = secureRandom;
            return;
        }
        throw new InvalidAlgorithmParameterException("DH parameter generator requires a DHGenParameterSpec for initialisation");
    }
}

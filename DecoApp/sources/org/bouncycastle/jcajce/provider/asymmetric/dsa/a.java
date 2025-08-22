package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.generators.n;
import org.bouncycastle.crypto.params.y;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.jcajce.provider.asymmetric.util.b;

public class a extends b {

    /* renamed from: b  reason: collision with root package name */
    protected SecureRandom f98841b;

    /* renamed from: c  reason: collision with root package name */
    protected int f98842c = 2048;

    /* renamed from: d  reason: collision with root package name */
    protected y f98843d;

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGenerateParameters() {
        n nVar = this.f98842c <= 1024 ? new n() : new n(new e0());
        if (this.f98841b == null) {
            this.f98841b = org.bouncycastle.crypto.n.f();
        }
        int a10 = org.bouncycastle.jcajce.provider.asymmetric.util.n.a(this.f98842c);
        int i10 = this.f98842c;
        if (i10 == 1024) {
            y yVar = new y(1024, 160, a10, this.f98841b);
            this.f98843d = yVar;
            nVar.l(yVar);
        } else if (i10 > 1024) {
            y yVar2 = new y(i10, 256, a10, this.f98841b);
            this.f98843d = yVar2;
            nVar.l(yVar2);
        } else {
            nVar.k(i10, a10, this.f98841b);
        }
        z d10 = nVar.d();
        try {
            AlgorithmParameters a11 = a("DSA");
            a11.init(new DSAParameterSpec(d10.b(), d10.c(), d10.a()));
            return a11;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, SecureRandom secureRandom) {
        if (i10 < 512 || i10 > 3072) {
            throw new InvalidParameterException("strength must be from 512 - 3072");
        } else if (i10 <= 1024 && i10 % 64 != 0) {
            throw new InvalidParameterException("strength must be a multiple of 64 below 1024 bits.");
        } else if (i10 <= 1024 || i10 % 1024 == 0) {
            this.f98842c = i10;
            this.f98841b = secureRandom;
        } else {
            throw new InvalidParameterException("strength must be a multiple of 1024 above 1024 bits.");
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DSA parameter generation.");
    }
}

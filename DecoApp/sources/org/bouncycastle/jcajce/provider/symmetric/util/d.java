package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.y;

public class d extends KeyGeneratorSpi {

    /* renamed from: a  reason: collision with root package name */
    protected String f99356a;

    /* renamed from: b  reason: collision with root package name */
    protected int f99357b;

    /* renamed from: c  reason: collision with root package name */
    protected int f99358c;

    /* renamed from: d  reason: collision with root package name */
    protected j f99359d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f99360e = true;

    protected d(String str, int i10, j jVar) {
        this.f99356a = str;
        this.f99358c = i10;
        this.f99357b = i10;
        this.f99359d = jVar;
    }

    /* access modifiers changed from: protected */
    public SecretKey engineGenerateKey() {
        if (this.f99360e) {
            this.f99359d.b(new y(n.f(), this.f99358c));
            this.f99360e = false;
        }
        return new SecretKeySpec(this.f99359d.a(), this.f99356a);
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, SecureRandom secureRandom) {
        if (secureRandom == null) {
            try {
                secureRandom = n.f();
            } catch (IllegalArgumentException e10) {
                throw new InvalidParameterException(e10.getMessage());
            }
        }
        this.f99359d.b(new y(secureRandom, i10));
        this.f99360e = false;
    }

    /* access modifiers changed from: protected */
    public void engineInit(SecureRandom secureRandom) {
        if (secureRandom != null) {
            this.f99359d.b(new y(secureRandom, this.f99358c));
            this.f99360e = false;
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("Not Implemented");
    }
}

package org.bouncycastle.pqc.jcajce.provider.util;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.ShortBufferException;
import org.bouncycastle.crypto.n;

public abstract class b extends c {

    /* renamed from: d  reason: collision with root package name */
    protected AlgorithmParameterSpec f102180d;

    public final int a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException, BadPaddingException {
        if (bArr2.length >= i(i11)) {
            byte[] d10 = d(bArr, i10, i11);
            System.arraycopy(d10, 0, bArr2, i12, d10.length);
            return d10.length;
        }
        throw new ShortBufferException("Output buffer too short.");
    }

    public abstract byte[] d(byte[] bArr, int i10, int i11) throws BadPaddingException;

    public final int e() {
        return 0;
    }

    public final byte[] f() {
        return null;
    }

    public final int i(int i10) {
        return this.f102183a == 1 ? s(i10) : r(i10);
    }

    public final AlgorithmParameterSpec j() {
        return this.f102180d;
    }

    public final void k(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f102183a = 2;
        t(key, algorithmParameterSpec);
    }

    public final void l(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f102183a = 1;
        u(key, algorithmParameterSpec, secureRandom);
    }

    /* access modifiers changed from: protected */
    public final void m(String str) {
    }

    /* access modifiers changed from: protected */
    public final void n(String str) {
    }

    public final int o(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException {
        if (bArr2.length >= i(i11)) {
            byte[] q10 = q(bArr, i10, i11);
            System.arraycopy(q10, 0, bArr2, i12, q10.length);
            return q10.length;
        }
        throw new ShortBufferException("output");
    }

    public abstract byte[] q(byte[] bArr, int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract int r(int i10);

    /* access modifiers changed from: protected */
    public abstract int s(int i10);

    /* access modifiers changed from: protected */
    public abstract void t(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException;

    /* access modifiers changed from: protected */
    public abstract void u(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

    public final void v(Key key) throws InvalidKeyException {
        try {
            k(key, (AlgorithmParameterSpec) null);
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("This cipher needs algorithm parameters for initialization (cannot be null).");
        }
    }

    public final void w(Key key) throws InvalidKeyException {
        try {
            l(key, (AlgorithmParameterSpec) null, n.f());
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("This cipher needs algorithm parameters for initialization (cannot be null).");
        }
    }

    public final void x(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            l(key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("This cipher needs algorithm parameters for initialization (cannot be null).");
        }
    }

    public final void y(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        l(key, algorithmParameterSpec, n.f());
    }
}

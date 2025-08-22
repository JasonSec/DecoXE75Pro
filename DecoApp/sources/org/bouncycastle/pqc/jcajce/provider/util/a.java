package org.bouncycastle.pqc.jcajce.provider.util;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import org.bouncycastle.crypto.n;

public abstract class a extends c {

    /* renamed from: d  reason: collision with root package name */
    protected AlgorithmParameterSpec f102176d;

    /* renamed from: e  reason: collision with root package name */
    protected ByteArrayOutputStream f102177e = new ByteArrayOutputStream();

    /* renamed from: f  reason: collision with root package name */
    protected int f102178f;

    /* renamed from: g  reason: collision with root package name */
    protected int f102179g;

    public final int a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        if (bArr2.length >= i(i11)) {
            byte[] d10 = d(bArr, i10, i11);
            System.arraycopy(d10, 0, bArr2, i12, d10.length);
            return d10.length;
        }
        throw new ShortBufferException("Output buffer too short.");
    }

    public final byte[] d(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        r(i11);
        q(bArr, i10, i11);
        byte[] byteArray = this.f102177e.toByteArray();
        this.f102177e.reset();
        int i12 = this.f102183a;
        if (i12 == 1) {
            return z(byteArray);
        }
        if (i12 != 2) {
            return null;
        }
        return y(byteArray);
    }

    public final int e() {
        return this.f102183a == 1 ? this.f102178f : this.f102179g;
    }

    public final byte[] f() {
        return null;
    }

    public final int i(int i10) {
        if (i10 + this.f102177e.size() > e()) {
            return 0;
        }
        return this.f102183a == 1 ? this.f102179g : this.f102178f;
    }

    public final AlgorithmParameterSpec j() {
        return this.f102176d;
    }

    public final void k(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f102183a = 2;
        s(key, algorithmParameterSpec);
    }

    public final void l(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f102183a = 1;
        t(key, algorithmParameterSpec, secureRandom);
    }

    /* access modifiers changed from: protected */
    public final void m(String str) {
    }

    /* access modifiers changed from: protected */
    public final void n(String str) {
    }

    public final int o(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        q(bArr, i10, i11);
        return 0;
    }

    public final byte[] q(byte[] bArr, int i10, int i11) {
        if (i11 != 0) {
            this.f102177e.write(bArr, i10, i11);
        }
        return new byte[0];
    }

    /* access modifiers changed from: protected */
    public void r(int i10) throws IllegalBlockSizeException {
        int size = i10 + this.f102177e.size();
        int i11 = this.f102183a;
        if (i11 == 1) {
            if (size > this.f102178f) {
                throw new IllegalBlockSizeException("The length of the plaintext (" + size + " bytes) is not supported by the cipher (max. " + this.f102178f + " bytes).");
            }
        } else if (i11 == 2 && size != this.f102179g) {
            throw new IllegalBlockSizeException("Illegal ciphertext length (expected " + this.f102179g + " bytes, was " + size + " bytes).");
        }
    }

    /* access modifiers changed from: protected */
    public abstract void s(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException;

    /* access modifiers changed from: protected */
    public abstract void t(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

    public final void u(Key key) throws InvalidKeyException {
        try {
            k(key, (AlgorithmParameterSpec) null);
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("This cipher needs algorithm parameters for initialization (cannot be null).");
        }
    }

    public final void v(Key key) throws InvalidKeyException {
        try {
            l(key, (AlgorithmParameterSpec) null, n.f());
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("This cipher needs algorithm parameters for initialization (cannot be null).");
        }
    }

    public final void w(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            l(key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("This cipher needs algorithm parameters for initialization (cannot be null).");
        }
    }

    public final void x(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        l(key, algorithmParameterSpec, n.f());
    }

    /* access modifiers changed from: protected */
    public abstract byte[] y(byte[] bArr) throws IllegalBlockSizeException, BadPaddingException;

    /* access modifiers changed from: protected */
    public abstract byte[] z(byte[] bArr) throws IllegalBlockSizeException, BadPaddingException;
}

package org.bouncycastle.pqc.jcajce.provider.newhope;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.ShortBufferException;
import org.bouncycastle.crypto.q;
import org.bouncycastle.pqc.crypto.newhope.c;
import org.bouncycastle.pqc.crypto.newhope.d;
import org.bouncycastle.pqc.crypto.newhope.h;

public class a extends org.bouncycastle.jcajce.provider.asymmetric.util.a {

    /* renamed from: i  reason: collision with root package name */
    private c f102141i;

    /* renamed from: j  reason: collision with root package name */
    private BCNHPublicKey f102142j;

    /* renamed from: k  reason: collision with root package name */
    private d f102143k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f102144l;

    public a() {
        super("NH", (q) null);
    }

    /* access modifiers changed from: protected */
    public byte[] a() {
        return engineGenerateSecret();
    }

    /* access modifiers changed from: protected */
    public Key engineDoPhase(Key key, boolean z10) throws InvalidKeyException, IllegalStateException {
        if (z10) {
            BCNHPublicKey bCNHPublicKey = (BCNHPublicKey) key;
            this.f102142j = bCNHPublicKey;
            d dVar = this.f102143k;
            if (dVar != null) {
                zo.c a10 = dVar.a((org.bouncycastle.crypto.params.c) bCNHPublicKey.getKeyParams());
                this.f102144l = a10.b();
                return new BCNHPublicKey((h) a10.a());
            }
            this.f102144l = this.f102141i.a(bCNHPublicKey.getKeyParams());
            return null;
        }
        throw new IllegalStateException("NewHope can only be between two parties.");
    }

    /* access modifiers changed from: protected */
    public int engineGenerateSecret(byte[] bArr, int i10) throws IllegalStateException, ShortBufferException {
        byte[] bArr2 = this.f102144l;
        System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        org.bouncycastle.util.a.d0(this.f102144l, (byte) 0);
        return this.f102144l.length;
    }

    /* access modifiers changed from: protected */
    public byte[] engineGenerateSecret() throws IllegalStateException {
        byte[] p10 = org.bouncycastle.util.a.p(this.f102144l);
        org.bouncycastle.util.a.d0(this.f102144l, (byte) 0);
        return p10;
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        if (key != null) {
            c cVar = new c();
            this.f102141i = cVar;
            cVar.b(((BCNHPrivateKey) key).getKeyParams());
            return;
        }
        this.f102143k = new d(secureRandom);
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("NewHope does not require parameters");
    }
}

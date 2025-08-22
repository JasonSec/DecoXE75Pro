package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.pqc.crypto.mceliece.d;
import org.bouncycastle.pqc.crypto.mceliece.j;
import org.bouncycastle.pqc.jcajce.provider.util.b;

public class e extends b implements s, z1 {

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.crypto.s f102129e;

    /* renamed from: f  reason: collision with root package name */
    private j f102130f;

    /* renamed from: g  reason: collision with root package name */
    private ByteArrayOutputStream f102131g = new ByteArrayOutputStream();

    public static class a extends e {
        public a() {
            super(f.c(), new j());
        }
    }

    protected e(org.bouncycastle.crypto.s sVar, j jVar) {
        this.f102129e = sVar;
        this.f102130f = jVar;
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws BadPaddingException {
        q(bArr, i10, i11);
        byte[] byteArray = this.f102131g.toByteArray();
        this.f102131g.reset();
        int i12 = this.f102183a;
        if (i12 == 1) {
            return this.f102130f.b(byteArray);
        }
        if (i12 == 2) {
            try {
                return this.f102130f.c(byteArray);
            } catch (InvalidCipherTextException e10) {
                throw new BadPaddingException(e10.getMessage());
            }
        } else {
            throw new IllegalStateException("unknown mode in doFinal");
        }
    }

    public int g(Key key) throws InvalidKeyException {
        return this.f102130f.d((d) (key instanceof PublicKey ? c.b((PublicKey) key) : c.a((PrivateKey) key)));
    }

    public String h() {
        return "McElieceFujisakiCipher";
    }

    public byte[] q(byte[] bArr, int i10, int i11) {
        this.f102131g.write(bArr, i10, i11);
        return new byte[0];
    }

    /* access modifiers changed from: protected */
    public int r(int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int s(int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public void t(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        c a10 = c.a((PrivateKey) key);
        this.f102129e.reset();
        this.f102130f.a(false, a10);
    }

    /* access modifiers changed from: protected */
    public void u(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        w1 w1Var = new w1(c.b((PublicKey) key), secureRandom);
        this.f102129e.reset();
        this.f102130f.a(true, w1Var);
    }
}

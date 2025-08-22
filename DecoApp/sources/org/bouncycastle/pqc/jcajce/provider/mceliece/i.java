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
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.pqc.crypto.mceliece.n;

public class i extends org.bouncycastle.pqc.jcajce.provider.util.b implements s, z1 {

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.crypto.s f102134e;

    /* renamed from: f  reason: collision with root package name */
    private n f102135f;

    /* renamed from: g  reason: collision with root package name */
    private ByteArrayOutputStream f102136g;

    public static class a extends i {
        public a() {
            super(f.d(), new n());
        }
    }

    public static class b extends i {
        public b() {
            super(f.e(), new n());
        }
    }

    public static class c extends i {
        public c() {
            super(f.f(), new n());
        }
    }

    public static class d extends i {
        public d() {
            super(f.k(), new n());
        }
    }

    public static class e extends i {
        public e() {
            super(f.c(), new n());
        }
    }

    public i() {
        this.f102136g = new ByteArrayOutputStream();
        this.f102136g = new ByteArrayOutputStream();
    }

    protected i(org.bouncycastle.crypto.s sVar, n nVar) {
        this.f102136g = new ByteArrayOutputStream();
        this.f102134e = sVar;
        this.f102135f = nVar;
        this.f102136g = new ByteArrayOutputStream();
    }

    private byte[] A(byte[] bArr) throws BadPaddingException {
        int length = bArr.length - 1;
        while (length >= 0 && bArr[length] == 0) {
            length--;
        }
        if (bArr[length] == 1) {
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return bArr2;
        }
        throw new BadPaddingException("invalid ciphertext");
    }

    private byte[] z() {
        this.f102136g.write(1);
        byte[] byteArray = this.f102136g.toByteArray();
        this.f102136g.reset();
        return byteArray;
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws BadPaddingException {
        q(bArr, i10, i11);
        int i12 = this.f102183a;
        if (i12 == 1) {
            return this.f102135f.b(z());
        }
        if (i12 == 2) {
            try {
                byte[] byteArray = this.f102136g.toByteArray();
                this.f102136g.reset();
                return A(this.f102135f.c(byteArray));
            } catch (InvalidCipherTextException e10) {
                throw new BadPaddingException(e10.getMessage());
            }
        } else {
            throw new IllegalStateException("unknown mode in doFinal");
        }
    }

    public int g(Key key) throws InvalidKeyException {
        org.bouncycastle.crypto.params.c a10;
        if (key instanceof PublicKey) {
            a10 = c.b((PublicKey) key);
        } else if (key instanceof PrivateKey) {
            a10 = c.a((PrivateKey) key);
        } else {
            throw new InvalidKeyException();
        }
        return this.f102135f.d((org.bouncycastle.pqc.crypto.mceliece.d) a10);
    }

    public String h() {
        return "McElieceKobaraImaiCipher";
    }

    public byte[] q(byte[] bArr, int i10, int i11) {
        this.f102136g.write(bArr, i10, i11);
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
        this.f102136g.reset();
        org.bouncycastle.crypto.params.c a10 = c.a((PrivateKey) key);
        this.f102134e.reset();
        this.f102135f.a(false, a10);
    }

    /* access modifiers changed from: protected */
    public void u(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f102136g.reset();
        w1 w1Var = new w1(c.b((PublicKey) key), secureRandom);
        this.f102134e.reset();
        this.f102135f.a(true, w1Var);
    }
}

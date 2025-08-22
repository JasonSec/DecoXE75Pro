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
import org.bouncycastle.pqc.crypto.mceliece.p;

public class k extends org.bouncycastle.pqc.jcajce.provider.util.b implements s, z1 {

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.crypto.s f102138e;

    /* renamed from: f  reason: collision with root package name */
    private p f102139f;

    /* renamed from: g  reason: collision with root package name */
    private ByteArrayOutputStream f102140g = new ByteArrayOutputStream();

    public static class a extends k {
        public a() {
            super(f.d(), new p());
        }
    }

    public static class b extends k {
        public b() {
            super(f.e(), new p());
        }
    }

    public static class c extends k {
        public c() {
            super(f.f(), new p());
        }
    }

    public static class d extends k {
        public d() {
            super(f.k(), new p());
        }
    }

    public static class e extends k {
        public e() {
            super(f.c(), new p());
        }
    }

    protected k(org.bouncycastle.crypto.s sVar, p pVar) {
        this.f102138e = sVar;
        this.f102139f = pVar;
        this.f102140g = new ByteArrayOutputStream();
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws BadPaddingException {
        q(bArr, i10, i11);
        byte[] byteArray = this.f102140g.toByteArray();
        this.f102140g.reset();
        int i12 = this.f102183a;
        if (i12 == 1) {
            return this.f102139f.b(byteArray);
        }
        if (i12 != 2) {
            return null;
        }
        try {
            return this.f102139f.c(byteArray);
        } catch (InvalidCipherTextException e10) {
            throw new BadPaddingException(e10.getMessage());
        }
    }

    public int g(Key key) throws InvalidKeyException {
        return this.f102139f.f((org.bouncycastle.pqc.crypto.mceliece.d) (key instanceof PublicKey ? c.b((PublicKey) key) : c.a((PrivateKey) key)));
    }

    public String h() {
        return "McEliecePointchevalCipher";
    }

    public byte[] q(byte[] bArr, int i10, int i11) {
        this.f102140g.write(bArr, i10, i11);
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
        org.bouncycastle.crypto.params.c a10 = c.a((PrivateKey) key);
        this.f102138e.reset();
        this.f102139f.a(false, a10);
    }

    /* access modifiers changed from: protected */
    public void u(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        w1 w1Var = new w1(c.b((PublicKey) key), secureRandom);
        this.f102138e.reset();
        this.f102139f.a(true, w1Var);
    }
}

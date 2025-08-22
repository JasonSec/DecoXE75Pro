package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.pqc.crypto.mceliece.i;
import org.bouncycastle.pqc.crypto.mceliece.m;

public class j extends org.bouncycastle.pqc.jcajce.provider.util.a implements s, z1 {

    /* renamed from: h  reason: collision with root package name */
    private i f102137h;

    public static class a extends j {
        public a() {
            super(new i());
        }
    }

    public j(i iVar) {
        this.f102137h = iVar;
    }

    public int g(Key key) throws InvalidKeyException {
        return this.f102137h.f((m) (key instanceof PublicKey ? h.b((PublicKey) key) : h.a((PrivateKey) key)));
    }

    public String h() {
        return "McEliecePKCS";
    }

    /* access modifiers changed from: protected */
    public void s(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f102137h.a(false, h.a((PrivateKey) key));
        i iVar = this.f102137h;
        this.f102178f = iVar.f101556e;
        this.f102179g = iVar.f101557f;
    }

    /* access modifiers changed from: protected */
    public void t(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f102137h.a(true, new w1(h.b((PublicKey) key), secureRandom));
        i iVar = this.f102137h;
        this.f102178f = iVar.f101556e;
        this.f102179g = iVar.f101557f;
    }

    /* access modifiers changed from: protected */
    public byte[] y(byte[] bArr) throws IllegalBlockSizeException, BadPaddingException {
        try {
            return this.f102137h.c(bArr);
        } catch (Exception e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public byte[] z(byte[] bArr) throws IllegalBlockSizeException, BadPaddingException {
        try {
            return this.f102137h.b(bArr);
        } catch (Exception e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        }
    }
}

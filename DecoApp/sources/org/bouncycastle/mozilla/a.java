package org.bouncycastle.mozilla;

import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.util.g;
import sn.b;

public class a implements g {

    /* renamed from: a  reason: collision with root package name */
    protected final b f100510a;

    protected a(b bVar) {
        this.f100510a = bVar;
    }

    public a(byte[] bArr) {
        this.f100510a = b.J(bArr);
    }

    public String a() {
        return this.f100510a.K().J().getString();
    }

    public PublicKey b(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
        c1 Q = this.f100510a.K().Q();
        try {
            return KeyFactory.getInstance(Q.J().J().d0(), str).generatePublic(new X509EncodedKeySpec(new u1((h) Q).d0()));
        } catch (Exception unused) {
            throw new InvalidKeyException("error encoding public key");
        }
    }

    public sn.a c() {
        return this.f100510a.K();
    }

    public c1 d() {
        return this.f100510a.K().Q();
    }

    public boolean e(org.bouncycastle.operator.h hVar) throws OperatorCreationException, IOException {
        org.bouncycastle.operator.g a10 = hVar.a(this.f100510a.Q());
        OutputStream outputStream = a10.getOutputStream();
        this.f100510a.K().E(outputStream, j.f96487a);
        outputStream.close();
        return a10.verify(this.f100510a.L().d0());
    }

    public c0 f() {
        return this.f100510a.o();
    }

    public b g() {
        return this.f100510a;
    }

    public byte[] getEncoded() throws IOException {
        return g().getEncoded();
    }

    public boolean h() throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
        return i((String) null);
    }

    public boolean i(String str) throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
        String d02 = this.f100510a.Q().J().d0();
        Signature instance = str == null ? Signature.getInstance(d02) : Signature.getInstance(d02, str);
        instance.initVerify(b(str));
        try {
            instance.update(this.f100510a.K().getEncoded());
            return instance.verify(this.f100510a.L().Z());
        } catch (Exception unused) {
            throw new InvalidKeyException("error encoding public key");
        }
    }
}

package com.jcraft.jsch.jce;

import com.jcraft.jsch.JSchException;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import javax.crypto.KeyAgreement;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class DH implements com.jcraft.jsch.DH {
    BigInteger K;
    byte[] K_array;

    /* renamed from: e  reason: collision with root package name */
    BigInteger f27612e;
    byte[] e_array;

    /* renamed from: f  reason: collision with root package name */
    BigInteger f27613f;

    /* renamed from: g  reason: collision with root package name */
    BigInteger f27614g;
    private KeyAgreement myKeyAgree;
    private KeyPairGenerator myKpairGen;

    /* renamed from: p  reason: collision with root package name */
    BigInteger f27615p;

    private void checkRange(BigInteger bigInteger) throws Exception {
        BigInteger bigInteger2 = BigInteger.ONE;
        BigInteger subtract = this.f27615p.subtract(bigInteger2);
        if (bigInteger2.compareTo(bigInteger) >= 0 || bigInteger.compareTo(subtract) >= 0) {
            throw new JSchException("invalid DH value");
        }
    }

    public void checkRange() throws Exception {
    }

    public byte[] getE() throws Exception {
        if (this.f27612e == null) {
            this.myKpairGen.initialize(new DHParameterSpec(this.f27615p, this.f27614g));
            KeyPair generateKeyPair = this.myKpairGen.generateKeyPair();
            this.myKeyAgree.init(generateKeyPair.getPrivate());
            BigInteger y10 = ((DHPublicKey) generateKeyPair.getPublic()).getY();
            this.f27612e = y10;
            this.e_array = y10.toByteArray();
        }
        return this.e_array;
    }

    public byte[] getK() throws Exception {
        if (this.K == null) {
            this.myKeyAgree.doPhase(KeyFactory.getInstance("DH").generatePublic(new DHPublicKeySpec(this.f27613f, this.f27615p, this.f27614g)), true);
            byte[] generateSecret = this.myKeyAgree.generateSecret();
            BigInteger bigInteger = new BigInteger(1, generateSecret);
            this.K = bigInteger;
            bigInteger.toByteArray();
            this.K_array = generateSecret;
        }
        return this.K_array;
    }

    public void init() throws Exception {
        this.myKpairGen = KeyPairGenerator.getInstance("DH");
        this.myKeyAgree = KeyAgreement.getInstance("DH");
    }

    /* access modifiers changed from: package-private */
    public void setF(BigInteger bigInteger) {
        this.f27613f = bigInteger;
    }

    public void setF(byte[] bArr) {
        setF(new BigInteger(1, bArr));
    }

    /* access modifiers changed from: package-private */
    public void setG(BigInteger bigInteger) {
        this.f27614g = bigInteger;
    }

    public void setG(byte[] bArr) {
        setG(new BigInteger(1, bArr));
    }

    /* access modifiers changed from: package-private */
    public void setP(BigInteger bigInteger) {
        this.f27615p = bigInteger;
    }

    public void setP(byte[] bArr) {
        setP(new BigInteger(1, bArr));
    }
}

package com.jcraft.jsch.jce;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

public class KeyPairGenRSA implements com.jcraft.jsch.KeyPairGenRSA {

    /* renamed from: c  reason: collision with root package name */
    byte[] f27624c;

    /* renamed from: d  reason: collision with root package name */
    byte[] f27625d;

    /* renamed from: e  reason: collision with root package name */
    byte[] f27626e;

    /* renamed from: ep  reason: collision with root package name */
    byte[] f27627ep;

    /* renamed from: eq  reason: collision with root package name */
    byte[] f27628eq;

    /* renamed from: n  reason: collision with root package name */
    byte[] f27629n;

    /* renamed from: p  reason: collision with root package name */
    byte[] f27630p;

    /* renamed from: q  reason: collision with root package name */
    byte[] f27631q;

    public byte[] getC() {
        return this.f27624c;
    }

    public byte[] getD() {
        return this.f27625d;
    }

    public byte[] getE() {
        return this.f27626e;
    }

    public byte[] getEP() {
        return this.f27627ep;
    }

    public byte[] getEQ() {
        return this.f27628eq;
    }

    public byte[] getN() {
        return this.f27629n;
    }

    public byte[] getP() {
        return this.f27630p;
    }

    public byte[] getQ() {
        return this.f27631q;
    }

    public void init(int i10) throws Exception {
        KeyPairGenerator instance = KeyPairGenerator.getInstance("RSA");
        instance.initialize(i10, new SecureRandom());
        KeyPair generateKeyPair = instance.generateKeyPair();
        PublicKey publicKey = generateKeyPair.getPublic();
        PrivateKey privateKey = generateKeyPair.getPrivate();
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) privateKey;
        this.f27625d = rSAPrivateKey.getPrivateExponent().toByteArray();
        this.f27626e = ((RSAPublicKey) publicKey).getPublicExponent().toByteArray();
        this.f27629n = rSAPrivateKey.getModulus().toByteArray();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) privateKey;
        this.f27624c = rSAPrivateCrtKey.getCrtCoefficient().toByteArray();
        this.f27627ep = rSAPrivateCrtKey.getPrimeExponentP().toByteArray();
        this.f27628eq = rSAPrivateCrtKey.getPrimeExponentQ().toByteArray();
        this.f27630p = rSAPrivateCrtKey.getPrimeP().toByteArray();
        this.f27631q = rSAPrivateCrtKey.getPrimeQ().toByteArray();
    }
}

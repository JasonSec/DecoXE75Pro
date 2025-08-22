package com.jcraft.jsch.jce;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.DSAKey;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;

public class KeyPairGenDSA implements com.jcraft.jsch.KeyPairGenDSA {

    /* renamed from: g  reason: collision with root package name */
    byte[] f27616g;

    /* renamed from: p  reason: collision with root package name */
    byte[] f27617p;

    /* renamed from: q  reason: collision with root package name */
    byte[] f27618q;

    /* renamed from: x  reason: collision with root package name */
    byte[] f27619x;

    /* renamed from: y  reason: collision with root package name */
    byte[] f27620y;

    public byte[] getG() {
        return this.f27616g;
    }

    public byte[] getP() {
        return this.f27617p;
    }

    public byte[] getQ() {
        return this.f27618q;
    }

    public byte[] getX() {
        return this.f27619x;
    }

    public byte[] getY() {
        return this.f27620y;
    }

    public void init(int i10) throws Exception {
        KeyPairGenerator instance = KeyPairGenerator.getInstance("DSA");
        instance.initialize(i10, new SecureRandom());
        KeyPair generateKeyPair = instance.generateKeyPair();
        PublicKey publicKey = generateKeyPair.getPublic();
        PrivateKey privateKey = generateKeyPair.getPrivate();
        this.f27619x = ((DSAPrivateKey) privateKey).getX().toByteArray();
        this.f27620y = ((DSAPublicKey) publicKey).getY().toByteArray();
        DSAParams params = ((DSAKey) privateKey).getParams();
        this.f27617p = params.getP().toByteArray();
        this.f27618q = params.getQ().toByteArray();
        this.f27616g = params.getG().toByteArray();
    }
}

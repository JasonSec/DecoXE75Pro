package org.bouncycastle.jcajce.util;

import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathValidator;
import java.security.cert.CertStore;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import javax.crypto.Cipher;
import javax.crypto.ExemptionMechanism;
import javax.crypto.KeyAgreement;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;

public class c implements d {
    public Signature a(String str) throws NoSuchAlgorithmException {
        return Signature.getInstance(str);
    }

    public KeyFactory b(String str) throws NoSuchAlgorithmException {
        return KeyFactory.getInstance(str);
    }

    public MessageDigest c(String str) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance(str);
    }

    public Cipher e(String str) throws NoSuchAlgorithmException, NoSuchPaddingException {
        return Cipher.getInstance(str);
    }

    public KeyStore f(String str) throws KeyStoreException {
        return KeyStore.getInstance(str);
    }

    public KeyAgreement g(String str) throws NoSuchAlgorithmException {
        return KeyAgreement.getInstance(str);
    }

    public ExemptionMechanism i(String str) throws NoSuchAlgorithmException {
        return ExemptionMechanism.getInstance(str);
    }

    public AlgorithmParameterGenerator j(String str) throws NoSuchAlgorithmException {
        return AlgorithmParameterGenerator.getInstance(str);
    }

    public CertPathValidator k(String str) throws NoSuchAlgorithmException {
        return CertPathValidator.getInstance(str);
    }

    public CertificateFactory l(String str) throws CertificateException {
        return CertificateFactory.getInstance(str);
    }

    public SecretKeyFactory m(String str) throws NoSuchAlgorithmException {
        return SecretKeyFactory.getInstance(str);
    }

    public CertPathBuilder n(String str) throws NoSuchAlgorithmException {
        return CertPathBuilder.getInstance(str);
    }

    public CertStore o(String str, CertStoreParameters certStoreParameters) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        return CertStore.getInstance(str, certStoreParameters);
    }

    public KeyPairGenerator q(String str) throws NoSuchAlgorithmException {
        return KeyPairGenerator.getInstance(str);
    }

    public SecureRandom r(String str) throws NoSuchAlgorithmException {
        return SecureRandom.getInstance(str);
    }

    public KeyGenerator s(String str) throws NoSuchAlgorithmException {
        return KeyGenerator.getInstance(str);
    }

    public MessageDigest t(String str) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance(str);
    }

    public Mac u(String str) throws NoSuchAlgorithmException {
        return Mac.getInstance(str);
    }

    public AlgorithmParameters v(String str) throws NoSuchAlgorithmException {
        return AlgorithmParameters.getInstance(str);
    }
}

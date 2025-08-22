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
import java.security.NoSuchProviderException;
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

public interface d {
    Signature a(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    KeyFactory b(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    MessageDigest c(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    Cipher e(String str) throws NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException;

    KeyStore f(String str) throws KeyStoreException, NoSuchProviderException;

    KeyAgreement g(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    ExemptionMechanism i(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    AlgorithmParameterGenerator j(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    CertPathValidator k(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    CertificateFactory l(String str) throws NoSuchProviderException, CertificateException;

    SecretKeyFactory m(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    CertPathBuilder n(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    CertStore o(String str, CertStoreParameters certStoreParameters) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException, NoSuchProviderException;

    KeyPairGenerator q(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    SecureRandom r(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    KeyGenerator s(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    MessageDigest t(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    Mac u(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    AlgorithmParameters v(String str) throws NoSuchAlgorithmException, NoSuchProviderException;
}

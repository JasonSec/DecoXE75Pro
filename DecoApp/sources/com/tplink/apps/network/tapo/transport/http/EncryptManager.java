package com.tplink.apps.network.tapo.transport.http;

import android.text.TextUtils;
import android.util.Base64;
import com.tplink.libtputility.security.a;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

public class EncryptManager {
    private static final String KEY_AES = "AES";
    private static final String KEY_RSA = "RSA";
    private static final String defaultCharset = "UTF-8";
    private a aes;
    private String aesKey;
    private Map<Integer, String> keyMap = new HashMap();

    public String decryptParams(String str) {
        try {
            a aVar = this.aes;
            if (aVar != null) {
                String b10 = aVar.b(str);
                td.a.r("IOT_HTTP", b10);
                return b10;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return str;
    }

    public void decryptRsa(String str) throws Exception {
        byte[] decode = Base64.decode(str.getBytes("UTF-8"), 0);
        byte[] decode2 = Base64.decode(this.keyMap.get(1), 0);
        Cipher instance = Cipher.getInstance("RSA/NONE/PKCS1Padding");
        instance.init(2, (RSAPrivateKey) KeyFactory.getInstance(KEY_RSA).generatePrivate(new PKCS8EncodedKeySpec(decode2)));
        byte[] doFinal = instance.doFinal(decode);
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[16];
        System.arraycopy(doFinal, 0, bArr, 0, 16);
        System.arraycopy(doFinal, 16, bArr2, 0, 16);
        String encodeToString = Base64.encodeToString(bArr, 0);
        String encodeToString2 = Base64.encodeToString(bArr2, 0);
        this.aes = new a(bArr, bArr2);
        setAESKey(encodeToString, encodeToString2);
        td.a.f("realKey-->" + encodeToString);
    }

    public String encryptParams(String str) {
        try {
            if (this.aes != null) {
                td.a.r("IOT_HTTP", str);
                return this.aes.e(str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return str;
    }

    public void genRsaKeyPair() {
        KeyPairGenerator keyPairGenerator;
        try {
            keyPairGenerator = KeyPairGenerator.getInstance(KEY_RSA);
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            keyPairGenerator = null;
        }
        keyPairGenerator.initialize(1024, new SecureRandom());
        KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
        String str = new String(Base64.encode(((RSAPublicKey) generateKeyPair.getPublic()).getEncoded(), 0));
        String str2 = new String(Base64.encode(((RSAPrivateKey) generateKeyPair.getPrivate()).getEncoded(), 0));
        this.keyMap.put(0, str);
        this.keyMap.put(1, str2);
    }

    public String getRsaPublicKey() {
        if (TextUtils.isEmpty(this.keyMap.get(0))) {
            genRsaKeyPair();
        }
        return "-----BEGIN PUBLIC KEY-----\n" + this.keyMap.get(0) + "-----END PUBLIC KEY-----\n";
    }

    public boolean isAESAvailable() {
        return !TextUtils.isEmpty(this.aesKey);
    }

    public void removeAES() {
        this.aesKey = "";
        this.aes = null;
    }

    public void setAESKey(String str, String str2) {
        this.aesKey = str;
    }
}

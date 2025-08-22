package com.tplink.libtputility.security;

import android.util.Base64;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import xd.b;

public class a {

    /* renamed from: g  reason: collision with root package name */
    private static final String f57206g = "AES";

    /* renamed from: h  reason: collision with root package name */
    private static final String f57207h = "AES/CBC/PKCS7Padding";

    /* renamed from: i  reason: collision with root package name */
    private static final String f57208i = "AES/ECB/PKCS7Padding";

    /* renamed from: a  reason: collision with root package name */
    private final Object f57209a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f57210b;

    /* renamed from: c  reason: collision with root package name */
    private Cipher f57211c;

    /* renamed from: d  reason: collision with root package name */
    private Cipher f57212d;

    /* renamed from: e  reason: collision with root package name */
    private SecretKey f57213e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f57214f;

    public a() {
        this((byte[]) null, new SecureRandom().generateSeed(16), f57207h);
    }

    public a(String str) {
        this((byte[]) null, (byte[]) null, str);
    }

    public a(String str, String str2) {
        this(Base64.decode(str, 0), Base64.decode(str2, 0));
    }

    public a(byte[] bArr, byte[] bArr2) {
        this(bArr, bArr2, f57207h);
    }

    public a(byte[] bArr, byte[] bArr2, String str) {
        this.f57209a = new Object();
        this.f57210b = new Object();
        this.f57211c = null;
        this.f57212d = null;
        this.f57213e = null;
        this.f57214f = null;
        if (bArr == null) {
            try {
                this.f57213e = g();
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
                td.a.i(e10, a.class.getSimpleName(), new Object[0]);
                return;
            }
        } else {
            this.f57213e = new SecretKeySpec(bArr, f57206g);
        }
        this.f57211c = Cipher.getInstance(str);
        this.f57212d = Cipher.getInstance(str);
        if (bArr2 == null) {
            this.f57211c.init(1, this.f57213e);
            this.f57212d.init(2, this.f57213e);
            return;
        }
        this.f57214f = bArr2;
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        this.f57211c.init(1, this.f57213e, ivParameterSpec);
        this.f57212d.init(2, this.f57213e, ivParameterSpec);
    }

    public int a(byte[] bArr, byte[] bArr2, int i10) throws Exception {
        int doFinal;
        synchronized (this.f57210b) {
            doFinal = this.f57212d.doFinal(bArr, 0, i10, bArr2);
        }
        return doFinal;
    }

    public String b(String str) throws Exception {
        byte[] doFinal;
        if (b.i(str)) {
            return "";
        }
        synchronized (this.f57210b) {
            doFinal = this.f57212d.doFinal(Base64.decode(str.getBytes("utf-8"), 0));
        }
        return new String(doFinal);
    }

    public byte[] c(byte[] bArr) throws Exception {
        byte[] doFinal;
        synchronized (this.f57210b) {
            doFinal = this.f57212d.doFinal(bArr);
        }
        return doFinal;
    }

    public int d(byte[] bArr, byte[] bArr2, int i10) throws Exception {
        int doFinal;
        synchronized (this.f57209a) {
            doFinal = this.f57211c.doFinal(bArr, 0, i10, bArr2);
        }
        return doFinal;
    }

    public String e(String str) throws Exception {
        byte[] doFinal;
        if (b.i(str)) {
            return "";
        }
        synchronized (this.f57209a) {
            doFinal = this.f57211c.doFinal(str.getBytes());
        }
        return Base64.encodeToString(doFinal, 0);
    }

    public byte[] f(byte[] bArr) throws Exception {
        byte[] doFinal;
        synchronized (this.f57209a) {
            doFinal = this.f57211c.doFinal(bArr);
        }
        return doFinal;
    }

    public SecretKey g() throws NoSuchAlgorithmException {
        KeyGenerator instance = KeyGenerator.getInstance(f57206g);
        instance.init(256);
        return instance.generateKey();
    }

    public byte[] h() {
        return this.f57213e.getEncoded();
    }

    public String i() {
        return Base64.encodeToString(this.f57214f, 0);
    }

    public String j() {
        return Base64.encodeToString(this.f57213e.getEncoded(), 0);
    }

    public void k(SecretKey secretKey) throws InvalidKeyException {
        this.f57213e = secretKey;
        this.f57211c.init(1, secretKey);
        this.f57212d.init(2, secretKey);
    }

    public void l(byte[] bArr) throws InvalidKeyException, InvalidAlgorithmParameterException {
        m(bArr, this.f57214f);
    }

    public void m(byte[] bArr, byte[] bArr2) throws InvalidAlgorithmParameterException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, f57206g);
        this.f57213e = secretKeySpec;
        this.f57214f = bArr2;
        if (bArr2 == null) {
            this.f57211c.init(1, secretKeySpec);
            this.f57212d.init(2, this.f57213e);
            return;
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        this.f57211c.init(1, this.f57213e, ivParameterSpec);
        this.f57212d.init(2, this.f57213e, ivParameterSpec);
    }
}

package com.tplink.security.cipher;

import com.tplink.security.exception.SecException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import ne.c;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.generators.x;
import org.bouncycastle.crypto.modes.d;
import org.bouncycastle.crypto.modes.g;
import org.bouncycastle.crypto.params.f1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;

public enum SecEncryptor {
    ENCRYPTOR_TYPE_AES_128(c.f67390a, "tp-kdf-salt-aes128-key", "tp-kdf-info-aes128-key", "tp-kdf-salt-aes128-iv", "tp-kdf-info-aes128-iv") {
        public byte[] decrypt(byte[] bArr, byte[] bArr2, a aVar) {
            try {
                return SecEncryptor.aesDecrypt(bArr, bArr2, aVar.a(), 128);
            } catch (InvalidCipherTextException e10) {
                throw new SecException(-3002, (Throwable) e10);
            }
        }

        public a encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            try {
                return SecEncryptor.aesEncrypt(bArr, bArr2, bArr3, 128);
            } catch (InvalidCipherTextException e10) {
                throw new SecException(-3001, (Throwable) e10);
            }
        }

        public int getKeyLength() {
            return 16;
        }
    },
    ENCRYPTOR_TYPE_AES_256(c.f67391b, "tp-kdf-salt-aes256-key", "tp-kdf-info-aes256-key", "tp-kdf-salt-aes256-iv", "tp-kdf-info-aes256-iv") {
        public byte[] decrypt(byte[] bArr, byte[] bArr2, a aVar) {
            try {
                return SecEncryptor.aesDecrypt(bArr, bArr2, aVar.a(), 128);
            } catch (InvalidCipherTextException e10) {
                throw new SecException(-3002, (Throwable) e10);
            }
        }

        public a encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            try {
                return SecEncryptor.aesEncrypt(bArr, bArr2, bArr3, 128);
            } catch (InvalidCipherTextException e10) {
                throw new SecException(-3001, (Throwable) e10);
            }
        }
    },
    ENCRYPTOR_TYPE_CHACHA_20(c.f67392c, "tp-kdf-salt-chacha20-key", "tp-kdf-info-chacha20-key", "tp-kdf-salt-chacha20-iv", "tp-kdf-info-chacha20-iv") {
        public byte[] decrypt(byte[] bArr, byte[] bArr2, a aVar) {
            try {
                return SecEncryptor.chachaDecrypt(bArr, bArr2, aVar.a());
            } catch (InvalidCipherTextException e10) {
                throw new SecException(-3002, (Throwable) e10);
            }
        }

        public a encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            try {
                byte[] access$100 = SecEncryptor.chachaEncrypt(bArr, bArr2, bArr3);
                return new a(Arrays.copyOfRange(access$100, 0, access$100.length - 16), Arrays.copyOfRange(access$100, access$100.length - 16, access$100.length));
            } catch (InvalidCipherTextException e10) {
                throw new SecException(-3001, (Throwable) e10);
            }
        }
    };
    
    private static final int BITS_PER_BYTE = 8;
    private static final int MAC_SIZE_128 = 128;
    private static final int NONCE_DEFAULT_LENGTH = 12;

    /* renamed from: id  reason: collision with root package name */
    private final String f57438id;
    private final String keyInfo;
    private final String keySalt;
    private final String nonceInfo;
    private final String nonceSalt;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f57439a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f57440b;

        public a(byte[] bArr, byte[] bArr2) {
            this.f57439a = bArr;
            this.f57440b = bArr2;
        }

        public byte[] a() {
            byte[] bArr = this.f57439a;
            byte[] bArr2 = new byte[(bArr.length + this.f57440b.length)];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            byte[] bArr3 = this.f57440b;
            System.arraycopy(bArr3, 0, bArr2, this.f57439a.length, bArr3.length);
            return bArr2;
        }

        public byte[] b() {
            return this.f57439a;
        }

        public byte[] c() {
            return this.f57440b;
        }
    }

    private SecEncryptor(String str, String str2, String str3, String str4, String str5) {
        this.f57438id = str;
        this.keySalt = str2;
        this.keyInfo = str3;
        this.nonceSalt = str4;
        this.nonceInfo = str5;
    }

    public static byte[] aesDecrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) throws InvalidCipherTextException {
        d dVar = new d(new org.bouncycastle.crypto.engines.a());
        dVar.a(false, new org.bouncycastle.crypto.params.a(new n1(bArr), i10, bArr2, (byte[]) null));
        byte[] bArr4 = new byte[dVar.e(bArr3.length)];
        dVar.doFinal(bArr4, dVar.c(bArr3, 0, bArr3.length, bArr4, 0));
        return bArr4;
    }

    public static a aesEncrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) throws InvalidCipherTextException {
        d dVar = new d(new org.bouncycastle.crypto.engines.a());
        dVar.a(true, new org.bouncycastle.crypto.params.a(new n1(bArr), i10, bArr2, (byte[]) null));
        int e10 = dVar.e(bArr3.length);
        byte[] bArr4 = new byte[e10];
        dVar.doFinal(bArr4, dVar.c(bArr3, 0, bArr3.length, bArr4, 0));
        int i11 = e10 - (i10 / 8);
        return new a(Arrays.copyOfRange(bArr4, 0, i11), Arrays.copyOfRange(bArr4, i11, e10));
    }

    /* access modifiers changed from: private */
    public static byte[] chachaDecrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws InvalidCipherTextException {
        g gVar = new g();
        gVar.a(false, new v1(new n1(bArr), bArr2));
        byte[] bArr4 = new byte[gVar.e(bArr3.length)];
        gVar.doFinal(bArr4, gVar.c(bArr3, 0, bArr3.length, bArr4, 0));
        return bArr4;
    }

    /* access modifiers changed from: private */
    public static byte[] chachaEncrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws InvalidCipherTextException {
        g gVar = new g();
        gVar.a(true, new v1(new n1(bArr), bArr2));
        byte[] bArr4 = new byte[gVar.e(bArr3.length)];
        gVar.doFinal(bArr4, gVar.c(bArr3, 0, bArr3.length, bArr4, 0));
        return bArr4;
    }

    public static SecEncryptor fromEncryptionType(String str) {
        if (c.f67392c.equals(str)) {
            return ENCRYPTOR_TYPE_CHACHA_20;
        }
        if (c.f67391b.equals(str)) {
            return ENCRYPTOR_TYPE_AES_256;
        }
        if (c.f67390a.equals(str)) {
            return ENCRYPTOR_TYPE_AES_128;
        }
        throw new SecException(-3003);
    }

    private byte[] keyDerive(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        s e10 = f.e();
        x xVar = new x(e10);
        xVar.a(new f1(bArr, bArr2, bArr3));
        int e11 = e10.e();
        byte[] bArr4 = new byte[e11];
        xVar.b(bArr4, 0, e11);
        return bArr4;
    }

    public byte[] buildKey(byte[] bArr) {
        return keyDerive(bArr, this.keySalt.getBytes(StandardCharsets.UTF_8), this.keyInfo.getBytes(StandardCharsets.UTF_8));
    }

    public byte[] buildNonce(byte[] bArr) {
        return keyDerive(bArr, this.nonceSalt.getBytes(StandardCharsets.UTF_8), this.nonceInfo.getBytes(StandardCharsets.UTF_8));
    }

    public byte[] decrypt(byte[] bArr, byte[] bArr2, a aVar) {
        return new byte[0];
    }

    public a encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return new a(bArr3, new byte[0]);
    }

    public String getId() {
        return this.f57438id;
    }

    public String getKeyInfo() {
        return this.keyInfo;
    }

    public int getKeyLength() {
        return 32;
    }

    public String getKeySalt() {
        return this.keySalt;
    }

    public String getNonceInfo() {
        return this.nonceInfo;
    }

    public int getNonceLength() {
        return 12;
    }

    public String getNonceSalt() {
        return this.nonceSalt;
    }
}

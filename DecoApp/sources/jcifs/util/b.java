package jcifs.util;

import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import jcifs.CIFSUnsupportedCryptoException;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final BouncyCastleProvider f92129a = new BouncyCastleProvider();

    private b() {
    }

    static byte[] a(byte[] bArr) {
        byte[] bArr2 = {(byte) (bArr[0] & 254), (byte) ((bArr[0] << 7) | ((bArr[1] & 255) >>> 1)), (byte) ((bArr[1] << 6) | ((bArr[2] & 255) >>> 2)), (byte) ((bArr[2] << 5) | ((bArr[3] & 255) >>> 3)), (byte) ((bArr[3] << 4) | ((bArr[4] & 255) >>> 4)), (byte) ((bArr[4] << 3) | ((bArr[5] & 255) >>> 5)), (byte) ((bArr[5] << 2) | ((bArr[6] & 255) >>> 6)), (byte) (bArr[6] << 1)};
        for (int i10 = 0; i10 < 8; i10++) {
            byte b10 = bArr2[i10];
            bArr2[i10] = (byte) (b10 ^ (Integer.bitCount(b10 ^ 1) & 1));
        }
        return bArr2;
    }

    public static Cipher b(byte[] bArr) {
        try {
            Cipher instance = Cipher.getInstance("RC4");
            instance.init(1, new SecretKeySpec(bArr, "RC4"));
            return instance;
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
            throw new CIFSUnsupportedCryptoException(e10);
        }
    }

    public static Cipher c(byte[] bArr) {
        if (bArr.length == 7) {
            return c(a(bArr));
        }
        try {
            Cipher instance = Cipher.getInstance("DES/ECB/NoPadding");
            instance.init(1, new SecretKeySpec(bArr, "DES"));
            return instance;
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
            throw new CIFSUnsupportedCryptoException(e10);
        }
    }

    public static MessageDigest d(byte[] bArr) {
        return new d(bArr);
    }

    public static MessageDigest e() {
        try {
            return MessageDigest.getInstance("MD4", f92129a);
        } catch (NoSuchAlgorithmException e10) {
            throw new CIFSUnsupportedCryptoException((Throwable) e10);
        }
    }

    public static MessageDigest f() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e10) {
            throw new CIFSUnsupportedCryptoException((Throwable) e10);
        }
    }

    public static MessageDigest g() {
        try {
            return MessageDigest.getInstance("SHA-512");
        } catch (NoSuchAlgorithmException e10) {
            throw new CIFSUnsupportedCryptoException((Throwable) e10);
        }
    }
}

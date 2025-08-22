package com.jcraft.jsch.jce;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PBKDF implements com.jcraft.jsch.PBKDF {
    public byte[] getKey(byte[] bArr, byte[] bArr2, int i10, int i11) {
        char[] cArr = new char[bArr.length];
        for (int i12 = 0; i12 < bArr.length; i12++) {
            cArr[i12] = (char) (bArr[i12] & 255);
        }
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, bArr2, i10, i11 * 8)).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            return null;
        }
    }
}

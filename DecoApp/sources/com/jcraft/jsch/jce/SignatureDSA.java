package com.jcraft.jsch.jce;

import com.jcraft.jsch.Buffer;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.DSAPrivateKeySpec;
import java.security.spec.DSAPublicKeySpec;

public class SignatureDSA implements com.jcraft.jsch.SignatureDSA {
    KeyFactory keyFactory;
    Signature signature;

    public void init() throws Exception {
        this.signature = Signature.getInstance("SHA1withDSA");
        this.keyFactory = KeyFactory.getInstance("DSA");
    }

    /* access modifiers changed from: protected */
    public byte[] normalize(byte[] bArr) {
        if (bArr.length <= 1 || bArr[0] != 0 || (bArr[1] & 128) != 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        return normalize(bArr2);
    }

    public void setPrvKey(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.signature.initSign(this.keyFactory.generatePrivate(new DSAPrivateKeySpec(new BigInteger(bArr), new BigInteger(bArr2), new BigInteger(bArr3), new BigInteger(bArr4))));
    }

    public void setPubKey(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.signature.initVerify(this.keyFactory.generatePublic(new DSAPublicKeySpec(new BigInteger(bArr), new BigInteger(bArr2), new BigInteger(bArr3), new BigInteger(bArr4))));
    }

    public byte[] sign() throws Exception {
        byte[] sign = this.signature.sign();
        int i10 = sign[3] & 255;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        System.arraycopy(sign, 4, bArr, 0, i10);
        int i12 = 4 + i10 + 1;
        int i13 = i12 + 1;
        int i14 = sign[i12] & 255;
        byte[] bArr2 = new byte[i14];
        System.arraycopy(sign, i13, bArr2, 0, i14);
        byte[] bArr3 = new byte[40];
        int i15 = i10 > 20 ? 1 : 0;
        int i16 = i10 > 20 ? 0 : 20 - i10;
        if (i10 > 20) {
            i10 = 20;
        }
        System.arraycopy(bArr, i15, bArr3, i16, i10);
        if (i14 > 20) {
            i11 = 1;
        }
        int i17 = i14 > 20 ? 20 : 40 - i14;
        if (i14 > 20) {
            i14 = 20;
        }
        System.arraycopy(bArr2, i11, bArr3, i17, i14);
        return bArr3;
    }

    public void update(byte[] bArr) throws Exception {
        this.signature.update(bArr);
    }

    public boolean verify(byte[] bArr) throws Exception {
        Buffer buffer = new Buffer(bArr);
        if (new String(buffer.getString()).equals("ssh-dss")) {
            int i10 = buffer.getInt();
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, buffer.getOffSet(), bArr2, 0, i10);
            bArr = bArr2;
        }
        byte[] bArr3 = new byte[20];
        System.arraycopy(bArr, 0, bArr3, 0, 20);
        byte[] normalize = normalize(bArr3);
        byte[] bArr4 = new byte[20];
        System.arraycopy(bArr, 20, bArr4, 0, 20);
        byte[] normalize2 = normalize(bArr4);
        byte b10 = (normalize[0] & 128) != 0 ? (byte) 1 : 0;
        byte b11 = (normalize2[0] & 128) != 0 ? (byte) 1 : 0;
        byte[] bArr5 = new byte[(normalize.length + normalize2.length + 6 + b10 + b11)];
        bArr5[0] = 48;
        byte length = (byte) (normalize.length + normalize2.length + 4);
        bArr5[1] = length;
        byte b12 = (byte) (length + b10);
        bArr5[1] = b12;
        bArr5[1] = (byte) (b12 + b11);
        bArr5[2] = 2;
        byte length2 = (byte) normalize.length;
        bArr5[3] = length2;
        bArr5[3] = (byte) (length2 + b10);
        System.arraycopy(normalize, 0, bArr5, b10 + 4, normalize.length);
        bArr5[bArr5[3] + 4] = 2;
        bArr5[bArr5[3] + 5] = (byte) normalize2.length;
        int i11 = bArr5[3] + 5;
        bArr5[i11] = (byte) (bArr5[i11] + b11);
        System.arraycopy(normalize2, 0, bArr5, bArr5[3] + 6 + b11, normalize2.length);
        return this.signature.verify(bArr5);
    }
}

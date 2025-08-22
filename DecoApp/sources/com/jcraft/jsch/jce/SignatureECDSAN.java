package com.jcraft.jsch.jce;

import com.jcraft.jsch.Buffer;
import com.jcraft.jsch.SignatureECDSA;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;

public abstract class SignatureECDSAN implements SignatureECDSA {
    KeyFactory keyFactory;
    Signature signature;

    private void bzero(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    private byte[] chop0(byte[] bArr) {
        if (bArr[0] != 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        bzero(bArr);
        return bArr2;
    }

    private byte[] insert0(byte[] bArr) {
        if ((bArr[0] & 128) == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[(bArr.length + 1)];
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        bzero(bArr);
        return bArr2;
    }

    /* access modifiers changed from: package-private */
    public abstract String getName();

    public void init() throws Exception {
        String name = getName();
        this.signature = Signature.getInstance(name.equals("ecdsa-sha2-nistp384") ? "SHA384withECDSA" : name.equals("ecdsa-sha2-nistp521") ? "SHA512withECDSA" : "SHA256withECDSA");
        this.keyFactory = KeyFactory.getInstance("EC");
    }

    public void setPrvKey(byte[] bArr) throws Exception {
        byte[] insert0 = insert0(bArr);
        String str = insert0.length >= 64 ? "secp521r1" : insert0.length >= 48 ? "secp384r1" : "secp256r1";
        AlgorithmParameters instance = AlgorithmParameters.getInstance("EC");
        instance.init(new ECGenParameterSpec(str));
        this.signature.initSign(this.keyFactory.generatePrivate(new ECPrivateKeySpec(new BigInteger(1, insert0), (ECParameterSpec) instance.getParameterSpec(ECParameterSpec.class))));
    }

    public void setPubKey(byte[] bArr, byte[] bArr2) throws Exception {
        byte[] insert0 = insert0(bArr);
        byte[] insert02 = insert0(bArr2);
        String str = insert0.length >= 64 ? "secp521r1" : insert0.length >= 48 ? "secp384r1" : "secp256r1";
        AlgorithmParameters instance = AlgorithmParameters.getInstance("EC");
        instance.init(new ECGenParameterSpec(str));
        this.signature.initVerify(this.keyFactory.generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, insert0), new BigInteger(1, insert02)), (ECParameterSpec) instance.getParameterSpec(ECParameterSpec.class))));
    }

    public byte[] sign() throws Exception {
        byte[] sign = this.signature.sign();
        if (sign[0] != 48) {
            return sign;
        }
        byte b10 = sign[1];
        int i10 = 3;
        if (b10 + 2 != sign.length && ((b10 & 128) == 0 || (sign[2] & 255) + 3 != sign.length)) {
            return sign;
        }
        if ((b10 & 128) != 0 && (sign[2] & 255) + 3 == sign.length) {
            i10 = 4;
        }
        byte b11 = sign[i10];
        byte[] bArr = new byte[b11];
        byte b12 = sign[i10 + 2 + b11];
        byte[] bArr2 = new byte[b12];
        System.arraycopy(sign, i10 + 1, bArr, 0, b11);
        System.arraycopy(sign, i10 + 3 + sign[i10], bArr2, 0, b12);
        byte[] chop0 = chop0(bArr);
        byte[] chop02 = chop0(bArr2);
        Buffer buffer = new Buffer();
        buffer.putMPInt(chop0);
        buffer.putMPInt(chop02);
        byte[] bArr3 = new byte[buffer.getLength()];
        buffer.setOffSet(0);
        buffer.getByte(bArr3);
        return bArr3;
    }

    public void update(byte[] bArr) throws Exception {
        this.signature.update(bArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (((r11[2] & 255) + 3) != r11.length) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean verify(byte[] r11) throws java.lang.Exception {
        /*
            r10 = this;
            r0 = 0
            byte r1 = r11[r0]
            r2 = 3
            r3 = 1
            r4 = 2
            r5 = 48
            if (r1 != r5) goto L_0x001d
            byte r1 = r11[r3]
            int r6 = r1 + 2
            int r7 = r11.length
            if (r6 == r7) goto L_0x009d
            r1 = r1 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x001d
            byte r1 = r11[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r2
            int r6 = r11.length
            if (r1 == r6) goto L_0x009d
        L_0x001d:
            com.jcraft.jsch.Buffer r1 = new com.jcraft.jsch.Buffer
            r1.<init>((byte[]) r11)
            r1.getString()
            r1.getInt()
            byte[] r11 = r1.getMPInt()
            byte[] r1 = r1.getMPInt()
            byte[] r11 = r10.insert0(r11)
            byte[] r1 = r10.insert0(r1)
            int r6 = r11.length
            r7 = 64
            r8 = 5
            r9 = 4
            if (r6 >= r7) goto L_0x006b
            int r6 = r11.length
            int r6 = r6 + 6
            int r7 = r1.length
            int r6 = r6 + r7
            byte[] r6 = new byte[r6]
            r6[r0] = r5
            int r5 = r11.length
            int r5 = r5 + r9
            int r7 = r1.length
            int r5 = r5 + r7
            byte r5 = (byte) r5
            r6[r3] = r5
            r6[r4] = r4
            int r3 = r11.length
            byte r3 = (byte) r3
            r6[r2] = r3
            int r2 = r11.length
            java.lang.System.arraycopy(r11, r0, r6, r9, r2)
            int r2 = r11.length
            int r2 = r2 + r9
            r6[r2] = r4
            int r2 = r11.length
            int r2 = r2 + r8
            int r3 = r1.length
            byte r3 = (byte) r3
            r6[r2] = r3
            int r11 = r11.length
            int r11 = r11 + 6
            int r2 = r1.length
            java.lang.System.arraycopy(r1, r0, r6, r11, r2)
            goto L_0x009c
        L_0x006b:
            int r6 = r11.length
            int r6 = r6 + 6
            int r7 = r1.length
            int r6 = r6 + r7
            int r6 = r6 + r3
            byte[] r6 = new byte[r6]
            r6[r0] = r5
            r5 = -127(0xffffffffffffff81, float:NaN)
            r6[r3] = r5
            int r3 = r11.length
            int r3 = r3 + r9
            int r5 = r1.length
            int r3 = r3 + r5
            byte r3 = (byte) r3
            r6[r4] = r3
            r6[r2] = r4
            int r2 = r11.length
            byte r2 = (byte) r2
            r6[r9] = r2
            int r2 = r11.length
            java.lang.System.arraycopy(r11, r0, r6, r8, r2)
            int r2 = r11.length
            int r2 = r2 + r8
            r6[r2] = r4
            int r2 = r11.length
            int r2 = r2 + 6
            int r3 = r1.length
            byte r3 = (byte) r3
            r6[r2] = r3
            int r11 = r11.length
            int r11 = r11 + 7
            int r2 = r1.length
            java.lang.System.arraycopy(r1, r0, r6, r11, r2)
        L_0x009c:
            r11 = r6
        L_0x009d:
            java.security.Signature r0 = r10.signature
            boolean r11 = r0.verify(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.jce.SignatureECDSAN.verify(byte[]):boolean");
    }
}

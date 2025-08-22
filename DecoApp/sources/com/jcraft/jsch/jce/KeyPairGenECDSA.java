package com.jcraft.jsch.jce;

import com.jcraft.jsch.JSchException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;

public class KeyPairGenECDSA implements com.jcraft.jsch.KeyPairGenECDSA {

    /* renamed from: d  reason: collision with root package name */
    byte[] f27621d;
    ECParameterSpec params;
    ECPrivateKey prvKey;
    ECPublicKey pubKey;

    /* renamed from: r  reason: collision with root package name */
    byte[] f27622r;

    /* renamed from: s  reason: collision with root package name */
    byte[] f27623s;

    private void bzero(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    private byte[] chop0(byte[] bArr) {
        if (bArr[0] != 0 || (bArr[1] & 128) == 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        bzero(bArr);
        return bArr2;
    }

    private byte[] insert0(byte[] bArr) {
        byte[] bArr2 = new byte[(bArr.length + 1)];
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        bzero(bArr);
        return bArr2;
    }

    public byte[] getD() {
        return this.f27621d;
    }

    /* access modifiers changed from: package-private */
    public ECPrivateKey getPrivateKey() {
        return this.prvKey;
    }

    /* access modifiers changed from: package-private */
    public ECPublicKey getPublicKey() {
        return this.pubKey;
    }

    public byte[] getR() {
        return this.f27622r;
    }

    public byte[] getS() {
        return this.f27623s;
    }

    public void init(int i10) throws Exception {
        String str;
        if (i10 == 256) {
            str = "secp256r1";
        } else if (i10 == 384) {
            str = "secp384r1";
        } else if (i10 == 521) {
            str = "secp521r1";
        } else {
            throw new JSchException("unsupported key size: " + i10);
        }
        for (int i11 = 0; i11 < 1000; i11++) {
            KeyPairGenerator instance = KeyPairGenerator.getInstance("EC");
            instance.initialize(new ECGenParameterSpec(str));
            KeyPair genKeyPair = instance.genKeyPair();
            this.prvKey = (ECPrivateKey) genKeyPair.getPrivate();
            ECPublicKey eCPublicKey = (ECPublicKey) genKeyPair.getPublic();
            this.pubKey = eCPublicKey;
            this.params = eCPublicKey.getParams();
            this.f27621d = this.prvKey.getS().toByteArray();
            ECPoint w10 = this.pubKey.getW();
            this.f27622r = w10.getAffineX().toByteArray();
            byte[] byteArray = w10.getAffineY().toByteArray();
            this.f27623s = byteArray;
            byte[] bArr = this.f27622r;
            if (bArr.length == byteArray.length && ((i10 == 256 && bArr.length == 32) || ((i10 == 384 && bArr.length == 48) || (i10 == 521 && bArr.length == 66)))) {
                break;
            }
        }
        byte[] bArr2 = this.f27621d;
        if (bArr2.length < this.f27622r.length) {
            this.f27621d = insert0(bArr2);
        }
    }
}

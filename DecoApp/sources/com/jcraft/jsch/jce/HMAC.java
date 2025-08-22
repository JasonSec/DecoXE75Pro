package com.jcraft.jsch.jce;

import com.jcraft.jsch.MAC;
import javax.crypto.Mac;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

abstract class HMAC implements MAC {
    protected String algorithm;
    protected int bsize;
    private Mac mac;
    protected String name;
    private final byte[] tmp = new byte[4];

    HMAC() {
    }

    public void doFinal(byte[] bArr, int i10) {
        try {
            this.mac.doFinal(bArr, i10);
        } catch (ShortBufferException e10) {
            System.err.println(e10);
        }
    }

    public int getBlockSize() {
        return this.bsize;
    }

    public String getName() {
        return this.name;
    }

    public void init(byte[] bArr) throws Exception {
        int length = bArr.length;
        int i10 = this.bsize;
        if (length > i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, i10);
            bArr = bArr2;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, this.algorithm);
        Mac instance = Mac.getInstance(this.algorithm);
        this.mac = instance;
        instance.init(secretKeySpec);
    }

    public void update(int i10) {
        byte[] bArr = this.tmp;
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) i10;
        update(bArr, 0, 4);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.mac.update(bArr, i10, i11);
    }
}

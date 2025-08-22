package com.jcraft.jsch.jce;

import com.jcraft.jsch.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class AES192CTR implements Cipher {
    private static final int bsize = 24;
    private static final int ivsize = 16;
    private javax.crypto.Cipher cipher;

    public int getBlockSize() {
        return 24;
    }

    public int getIVSize() {
        return 16;
    }

    public void init(int i10, byte[] bArr, byte[] bArr2) throws Exception {
        if (bArr2.length > 16) {
            byte[] bArr3 = new byte[16];
            System.arraycopy(bArr2, 0, bArr3, 0, 16);
            bArr2 = bArr3;
        }
        if (bArr.length > 24) {
            byte[] bArr4 = new byte[24];
            System.arraycopy(bArr, 0, bArr4, 0, 24);
            bArr = bArr4;
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            this.cipher = javax.crypto.Cipher.getInstance("AES/CTR/" + "NoPadding");
            synchronized (javax.crypto.Cipher.class) {
                this.cipher.init(i10 == 0 ? 1 : 2, secretKeySpec, new IvParameterSpec(bArr2));
            }
        } catch (Exception e10) {
            this.cipher = null;
            throw e10;
        }
    }

    public boolean isCBC() {
        return false;
    }

    public void update(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws Exception {
        this.cipher.update(bArr, i10, i11, bArr2, i12);
    }
}

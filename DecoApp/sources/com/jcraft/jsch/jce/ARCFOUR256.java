package com.jcraft.jsch.jce;

import com.jcraft.jsch.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class ARCFOUR256 implements Cipher {
    private static final int bsize = 32;
    private static final int ivsize = 8;
    private static final int skip = 1536;
    private javax.crypto.Cipher cipher;

    public int getBlockSize() {
        return 32;
    }

    public int getIVSize() {
        return 8;
    }

    public void init(int i10, byte[] bArr, byte[] bArr2) throws Exception {
        if (bArr.length > 32) {
            byte[] bArr3 = new byte[32];
            System.arraycopy(bArr, 0, bArr3, 0, 32);
            bArr = bArr3;
        }
        try {
            this.cipher = javax.crypto.Cipher.getInstance("RC4");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "RC4");
            synchronized (javax.crypto.Cipher.class) {
                this.cipher.init(i10 == 0 ? 1 : 2, secretKeySpec);
            }
            byte[] bArr4 = new byte[1];
            for (int i11 = 0; i11 < 1536; i11++) {
                this.cipher.update(bArr4, 0, 1, bArr4, 0);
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

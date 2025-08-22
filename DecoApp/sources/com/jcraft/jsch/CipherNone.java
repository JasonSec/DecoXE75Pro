package com.jcraft.jsch;

public class CipherNone implements Cipher {
    private static final int bsize = 16;
    private static final int ivsize = 8;

    public int getBlockSize() {
        return 16;
    }

    public int getIVSize() {
        return 8;
    }

    public void init(int i10, byte[] bArr, byte[] bArr2) throws Exception {
    }

    public boolean isCBC() {
        return false;
    }

    public void update(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws Exception {
    }
}

package com.jcraft.jsch;

public interface MAC {
    void doFinal(byte[] bArr, int i10);

    int getBlockSize();

    String getName();

    void init(byte[] bArr) throws Exception;

    void update(int i10);

    void update(byte[] bArr, int i10, int i11);
}

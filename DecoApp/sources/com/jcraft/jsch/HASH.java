package com.jcraft.jsch;

public interface HASH {
    byte[] digest() throws Exception;

    int getBlockSize();

    void init() throws Exception;

    void update(byte[] bArr, int i10, int i11) throws Exception;
}

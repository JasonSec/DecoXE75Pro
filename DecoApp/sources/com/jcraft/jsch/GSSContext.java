package com.jcraft.jsch;

public interface GSSContext {
    void create(String str, String str2) throws JSchException;

    void dispose();

    byte[] getMIC(byte[] bArr, int i10, int i11);

    byte[] init(byte[] bArr, int i10, int i11) throws JSchException;

    boolean isEstablished();
}

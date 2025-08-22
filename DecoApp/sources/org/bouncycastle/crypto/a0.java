package org.bouncycastle.crypto;

public interface a0 {
    void a(k kVar) throws IllegalArgumentException;

    String b();

    int c();

    int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException;

    void reset();

    void update(byte b10) throws IllegalStateException;

    void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException;
}

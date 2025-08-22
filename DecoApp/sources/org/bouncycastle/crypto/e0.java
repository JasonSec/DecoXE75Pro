package org.bouncycastle.crypto;

public interface e0 {
    void a(boolean z10, k kVar);

    boolean b(byte[] bArr);

    byte[] c() throws CryptoException, DataLengthException;

    void reset();

    void update(byte b10);

    void update(byte[] bArr, int i10, int i11);
}

package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.k;

public interface b {
    void a(boolean z10, k kVar) throws IllegalArgumentException;

    String b();

    int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException;

    int d(int i10);

    int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException;

    int e(int i10);

    int g(byte b10, byte[] bArr, int i10) throws DataLengthException;

    byte[] getMac();

    void h(byte b10);

    void i(byte[] bArr, int i10, int i11);

    void reset();
}

package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

public interface a {
    int a(byte[] bArr) throws InvalidCipherTextException;

    void b(SecureRandom secureRandom) throws IllegalArgumentException;

    String c();

    int d(byte[] bArr, int i10);
}

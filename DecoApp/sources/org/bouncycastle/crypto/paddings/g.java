package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class g implements a {

    /* renamed from: a  reason: collision with root package name */
    SecureRandom f50933a = null;

    public int a(byte[] bArr) throws InvalidCipherTextException {
        byte b10 = bArr[bArr.length - 1] & 255;
        if (b10 <= bArr.length) {
            return b10;
        }
        throw new InvalidCipherTextException("pad block corrupted");
    }

    public void b(SecureRandom secureRandom) throws IllegalArgumentException {
        this.f50933a = secureRandom;
    }

    public String c() {
        return "X9.23";
    }

    public int d(byte[] bArr, int i10) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length - 1) {
            SecureRandom secureRandom = this.f50933a;
            if (secureRandom == null) {
                bArr[i10] = 0;
            } else {
                bArr[i10] = (byte) secureRandom.nextInt();
            }
            i10++;
        }
        bArr[i10] = length;
        return length;
    }
}

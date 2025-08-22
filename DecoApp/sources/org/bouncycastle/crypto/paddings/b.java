package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.n;

public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    SecureRandom f50931a;

    public int a(byte[] bArr) throws InvalidCipherTextException {
        byte b10 = bArr[bArr.length - 1] & 255;
        if (b10 <= bArr.length) {
            return b10;
        }
        throw new InvalidCipherTextException("pad block corrupted");
    }

    public void b(SecureRandom secureRandom) throws IllegalArgumentException {
        this.f50931a = n.g(secureRandom);
    }

    public String c() {
        return "ISO10126-2";
    }

    public int d(byte[] bArr, int i10) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length - 1) {
            bArr[i10] = (byte) this.f50931a.nextInt();
            i10++;
        }
        bArr[i10] = length;
        return length;
    }
}

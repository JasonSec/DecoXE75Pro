package org.bouncycastle.crypto.util;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.a;

public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private Map<Character, Integer> f67703a;

    /* renamed from: b  reason: collision with root package name */
    private Map<Integer, Character> f67704b;

    public b(String str) {
        this(str.toCharArray());
    }

    public b(char[] cArr) {
        this.f67703a = new HashMap();
        this.f67704b = new HashMap();
        int i10 = 0;
        while (i10 != cArr.length) {
            if (!this.f67703a.containsKey(Character.valueOf(cArr[i10]))) {
                this.f67703a.put(Character.valueOf(cArr[i10]), Integer.valueOf(i10));
                this.f67704b.put(Integer.valueOf(i10), Character.valueOf(cArr[i10]));
                i10++;
            } else {
                throw new IllegalArgumentException("duplicate key detected in alphabet: " + cArr[i10]);
            }
        }
    }

    public byte[] a(char[] cArr) {
        byte[] bArr;
        int i10 = 0;
        if (this.f67703a.size() <= 256) {
            bArr = new byte[cArr.length];
            while (i10 != cArr.length) {
                bArr[i10] = this.f67703a.get(Character.valueOf(cArr[i10])).byteValue();
                i10++;
            }
        } else {
            bArr = new byte[(cArr.length * 2)];
            while (i10 != cArr.length) {
                int intValue = this.f67703a.get(Character.valueOf(cArr[i10])).intValue();
                int i11 = i10 * 2;
                bArr[i11] = (byte) ((intValue >> 8) & 255);
                bArr[i11 + 1] = (byte) (intValue & 255);
                i10++;
            }
        }
        return bArr;
    }

    public int b() {
        return this.f67703a.size();
    }

    public char[] c(byte[] bArr) {
        char[] cArr;
        int i10 = 0;
        if (this.f67704b.size() <= 256) {
            cArr = new char[bArr.length];
            while (i10 != bArr.length) {
                cArr[i10] = this.f67704b.get(Integer.valueOf(bArr[i10] & 255)).charValue();
                i10++;
            }
        } else if ((bArr.length & 1) == 0) {
            cArr = new char[(bArr.length / 2)];
            while (i10 != bArr.length) {
                cArr[i10 / 2] = this.f67704b.get(Integer.valueOf(((bArr[i10] << 8) & 65280) | (bArr[i10 + 1] & 255))).charValue();
                i10 += 2;
            }
        } else {
            throw new IllegalArgumentException("two byte radix and input string odd length");
        }
        return cArr;
    }
}

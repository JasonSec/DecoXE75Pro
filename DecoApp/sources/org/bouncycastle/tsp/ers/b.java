package org.bouncycastle.tsp.ers;

import java.util.Comparator;

class b implements Comparator {
    b() {
    }

    public int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        int i10 = 0;
        while (i10 < bArr.length && i10 < bArr2.length) {
            byte b10 = bArr[i10] & 255;
            byte b11 = bArr2[i10] & 255;
            if (b10 != b11) {
                return b10 - b11;
            }
            i10++;
        }
        return bArr.length - bArr2.length;
    }
}

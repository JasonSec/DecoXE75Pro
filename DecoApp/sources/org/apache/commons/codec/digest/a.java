package org.apache.commons.codec.digest;

import java.security.SecureRandom;
import java.util.Random;

class a {

    /* renamed from: a  reason: collision with root package name */
    static final String f94456a = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    /* renamed from: b  reason: collision with root package name */
    static final char[] f94457b = f94456a.toCharArray();

    a() {
    }

    static void a(byte b10, byte b11, byte b12, int i10, StringBuilder sb2) {
        int i11 = ((b10 << 16) & 16777215) | ((b11 << 8) & 65535) | (b12 & 255);
        while (true) {
            int i12 = i10 - 1;
            if (i10 > 0) {
                sb2.append(f94457b[i11 & 63]);
                i11 >>= 6;
                i10 = i12;
            } else {
                return;
            }
        }
    }

    static String b(int i10) {
        return c(i10, new SecureRandom());
    }

    static String c(int i10, Random random) {
        StringBuilder sb2 = new StringBuilder(i10);
        for (int i11 = 1; i11 <= i10; i11++) {
            sb2.append(f94456a.charAt(random.nextInt(64)));
        }
        return sb2.toString();
    }
}

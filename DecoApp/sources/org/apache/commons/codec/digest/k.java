package org.apache.commons.codec.digest;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final int f94519a = 5000;

    /* renamed from: b  reason: collision with root package name */
    private static final int f94520b = 999999999;

    /* renamed from: c  reason: collision with root package name */
    private static final int f94521c = 1000;

    /* renamed from: d  reason: collision with root package name */
    private static final String f94522d = "rounds=";

    /* renamed from: e  reason: collision with root package name */
    private static final int f94523e = 32;

    /* renamed from: f  reason: collision with root package name */
    static final String f94524f = "$5$";

    /* renamed from: g  reason: collision with root package name */
    private static final int f94525g = 64;

    /* renamed from: h  reason: collision with root package name */
    static final String f94526h = "$6$";

    /* renamed from: i  reason: collision with root package name */
    private static final Pattern f94527i = Pattern.compile("^\\$([56])\\$(rounds=(\\d+)\\$)?([\\.\\/a-zA-Z0-9]{1,16}).*");

    public static String a(byte[] bArr) {
        return b(bArr, (String) null);
    }

    public static String b(byte[] bArr, String str) {
        if (str == null) {
            str = f94524f + a.b(8);
        }
        return d(bArr, str, f94524f, 32, "SHA-256");
    }

    public static String c(byte[] bArr, String str, Random random) {
        if (str == null) {
            str = f94524f + a.c(8, random);
        }
        return d(bArr, str, f94524f, 32, "SHA-256");
    }

    private static String d(byte[] bArr, String str, String str2, int i10, String str3) {
        boolean z10;
        int i11;
        byte b10;
        byte[] bArr2 = bArr;
        String str4 = str;
        int i12 = i10;
        int length = bArr2.length;
        if (str4 != null) {
            Matcher matcher = f94527i.matcher(str4);
            if (matcher.find()) {
                if (matcher.group(3) != null) {
                    i11 = Math.max(1000, Math.min(f94520b, Integer.parseInt(matcher.group(3))));
                    z10 = true;
                } else {
                    i11 = 5000;
                    z10 = false;
                }
                String group = matcher.group(4);
                byte[] bytes = group.getBytes(StandardCharsets.UTF_8);
                int length2 = bytes.length;
                MessageDigest s10 = c.s(str3);
                s10.update(bArr2);
                s10.update(bytes);
                MessageDigest s11 = c.s(str3);
                s11.update(bArr2);
                s11.update(bytes);
                s11.update(bArr2);
                byte[] digest = s11.digest();
                int length3 = bArr2.length;
                while (length3 > i12) {
                    s10.update(digest, 0, i12);
                    length3 -= i12;
                }
                s10.update(digest, 0, length3);
                for (int length4 = bArr2.length; length4 > 0; length4 >>= 1) {
                    if ((length4 & 1) != 0) {
                        s10.update(digest, 0, i12);
                    } else {
                        s10.update(bArr2);
                    }
                }
                byte[] digest2 = s10.digest();
                MessageDigest s12 = c.s(str3);
                for (int i13 = 1; i13 <= length; i13++) {
                    s12.update(bArr2);
                }
                byte[] digest3 = s12.digest();
                byte[] bArr3 = new byte[length];
                int i14 = 0;
                while (i14 < length - i12) {
                    System.arraycopy(digest3, 0, bArr3, i14, i12);
                    i14 += i12;
                }
                System.arraycopy(digest3, 0, bArr3, i14, length - i14);
                MessageDigest s13 = c.s(str3);
                for (int i15 = 1; i15 <= (digest2[0] & 255) + 16; i15++) {
                    s13.update(bytes);
                }
                byte[] digest4 = s13.digest();
                byte[] bArr4 = new byte[length2];
                int i16 = 0;
                MessageDigest messageDigest = s10;
                while (i16 < length2 - i12) {
                    System.arraycopy(digest4, 0, bArr4, i16, i12);
                    i16 += i12;
                }
                System.arraycopy(digest4, 0, bArr4, i16, length2 - i16);
                int i17 = 0;
                MessageDigest messageDigest2 = messageDigest;
                while (i17 <= i11 - 1) {
                    messageDigest2 = c.s(str3);
                    int i18 = i17 & 1;
                    byte[] bArr5 = bytes;
                    if (i18 != 0) {
                        messageDigest2.update(bArr3, 0, length);
                    } else {
                        messageDigest2.update(digest2, 0, i12);
                    }
                    if (i17 % 3 != 0) {
                        messageDigest2.update(bArr4, 0, length2);
                    }
                    if (i17 % 7 != 0) {
                        messageDigest2.update(bArr3, 0, length);
                    }
                    if (i18 != 0) {
                        messageDigest2.update(digest2, 0, i12);
                    } else {
                        messageDigest2.update(bArr3, 0, length);
                    }
                    digest2 = messageDigest2.digest();
                    i17++;
                    bytes = bArr5;
                }
                byte[] bArr6 = bytes;
                StringBuilder sb2 = new StringBuilder(str2);
                if (z10) {
                    sb2.append(f94522d);
                    sb2.append(i11);
                    sb2.append("$");
                }
                sb2.append(group);
                sb2.append("$");
                if (i12 == 32) {
                    a.a(digest2[0], digest2[10], digest2[20], 4, sb2);
                    a.a(digest2[21], digest2[1], digest2[11], 4, sb2);
                    a.a(digest2[12], digest2[22], digest2[2], 4, sb2);
                    a.a(digest2[3], digest2[13], digest2[23], 4, sb2);
                    a.a(digest2[24], digest2[4], digest2[14], 4, sb2);
                    a.a(digest2[15], digest2[25], digest2[5], 4, sb2);
                    a.a(digest2[6], digest2[16], digest2[26], 4, sb2);
                    a.a(digest2[27], digest2[7], digest2[17], 4, sb2);
                    a.a(digest2[18], digest2[28], digest2[8], 4, sb2);
                    a.a(digest2[9], digest2[19], digest2[29], 4, sb2);
                    a.a((byte) 0, digest2[31], digest2[30], 3, sb2);
                    b10 = 0;
                } else {
                    a.a(digest2[0], digest2[21], digest2[42], 4, sb2);
                    a.a(digest2[22], digest2[43], digest2[1], 4, sb2);
                    a.a(digest2[44], digest2[2], digest2[23], 4, sb2);
                    a.a(digest2[3], digest2[24], digest2[45], 4, sb2);
                    a.a(digest2[25], digest2[46], digest2[4], 4, sb2);
                    a.a(digest2[47], digest2[5], digest2[26], 4, sb2);
                    a.a(digest2[6], digest2[27], digest2[48], 4, sb2);
                    a.a(digest2[28], digest2[49], digest2[7], 4, sb2);
                    a.a(digest2[50], digest2[8], digest2[29], 4, sb2);
                    a.a(digest2[9], digest2[30], digest2[51], 4, sb2);
                    a.a(digest2[31], digest2[52], digest2[10], 4, sb2);
                    a.a(digest2[53], digest2[11], digest2[32], 4, sb2);
                    a.a(digest2[12], digest2[33], digest2[54], 4, sb2);
                    a.a(digest2[34], digest2[55], digest2[13], 4, sb2);
                    a.a(digest2[56], digest2[14], digest2[35], 4, sb2);
                    a.a(digest2[15], digest2[36], digest2[57], 4, sb2);
                    a.a(digest2[37], digest2[58], digest2[16], 4, sb2);
                    a.a(digest2[59], digest2[17], digest2[38], 4, sb2);
                    a.a(digest2[18], digest2[39], digest2[60], 4, sb2);
                    a.a(digest2[40], digest2[61], digest2[19], 4, sb2);
                    a.a(digest2[62], digest2[20], digest2[41], 4, sb2);
                    b10 = 0;
                    a.a((byte) 0, (byte) 0, digest2[63], 2, sb2);
                }
                Arrays.fill(digest4, b10);
                Arrays.fill(bArr3, b10);
                Arrays.fill(bArr4, b10);
                messageDigest2.reset();
                s13.reset();
                Arrays.fill(bArr2, b10);
                Arrays.fill(bArr6, b10);
                return sb2.toString();
            }
            throw new IllegalArgumentException("Invalid salt value: " + str4);
        }
        throw new IllegalArgumentException("Salt must not be null");
    }

    public static String e(byte[] bArr) {
        return f(bArr, (String) null);
    }

    public static String f(byte[] bArr, String str) {
        if (str == null) {
            str = f94526h + a.b(8);
        }
        return d(bArr, str, f94526h, 64, "SHA-512");
    }

    public static String g(byte[] bArr, String str, Random random) {
        if (str == null) {
            str = f94526h + a.c(8, random);
        }
        return d(bArr, str, f94526h, 64, "SHA-512");
    }
}

package yl;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.kerberos.KerberosKey;
import zl.c;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f98572a = "HMAC";

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f98573b = "signaturekey\u0000".getBytes(StandardCharsets.US_ASCII);

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f98574c = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX WARNING: type inference failed for: r5v0, types: [java.util.Map, java.util.Map<java.lang.Integer, javax.security.auth.kerberos.KerberosKey>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] a(int r4, java.util.Map<java.lang.Integer, javax.security.auth.kerberos.KerberosKey> r5, byte[] r6) throws jcifs.pac.PACDecodingException {
        /*
            r0 = -138(0xffffffffffffff76, float:NaN)
            java.lang.String r1 = "Missing key"
            r2 = 17
            if (r4 != r0) goto L_0x0023
            r4 = 23
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ GeneralSecurityException -> 0x0021 }
            java.lang.Object r4 = r5.get(r4)     // Catch:{ GeneralSecurityException -> 0x0021 }
            javax.security.auth.kerberos.KerberosKey r4 = (javax.security.auth.kerberos.KerberosKey) r4     // Catch:{ GeneralSecurityException -> 0x0021 }
            if (r4 == 0) goto L_0x001b
            byte[] r4 = b(r2, r4, r6)     // Catch:{ GeneralSecurityException -> 0x0021 }
            return r4
        L_0x001b:
            jcifs.pac.PACDecodingException r4 = new jcifs.pac.PACDecodingException     // Catch:{ GeneralSecurityException -> 0x0021 }
            r4.<init>((java.lang.String) r1)     // Catch:{ GeneralSecurityException -> 0x0021 }
            throw r4     // Catch:{ GeneralSecurityException -> 0x0021 }
        L_0x0021:
            r4 = move-exception
            goto L_0x0059
        L_0x0023:
            r0 = 15
            if (r4 == r0) goto L_0x0034
            r3 = 16
            if (r4 != r3) goto L_0x002c
            goto L_0x0034
        L_0x002c:
            jcifs.pac.PACDecodingException r4 = new jcifs.pac.PACDecodingException     // Catch:{ GeneralSecurityException -> 0x0021 }
            java.lang.String r5 = "Invalid MAC algorithm"
            r4.<init>((java.lang.String) r5)     // Catch:{ GeneralSecurityException -> 0x0021 }
            throw r4     // Catch:{ GeneralSecurityException -> 0x0021 }
        L_0x0034:
            if (r4 != r0) goto L_0x0041
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)     // Catch:{ GeneralSecurityException -> 0x0021 }
            java.lang.Object r4 = r5.get(r4)     // Catch:{ GeneralSecurityException -> 0x0021 }
        L_0x003e:
            javax.security.auth.kerberos.KerberosKey r4 = (javax.security.auth.kerberos.KerberosKey) r4     // Catch:{ GeneralSecurityException -> 0x0021 }
            goto L_0x004c
        L_0x0041:
            r4 = 18
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ GeneralSecurityException -> 0x0021 }
            java.lang.Object r4 = r5.get(r4)     // Catch:{ GeneralSecurityException -> 0x0021 }
            goto L_0x003e
        L_0x004c:
            if (r4 == 0) goto L_0x0053
            byte[] r4 = c(r2, r4, r6)     // Catch:{ GeneralSecurityException -> 0x0021 }
            return r4
        L_0x0053:
            jcifs.pac.PACDecodingException r4 = new jcifs.pac.PACDecodingException     // Catch:{ GeneralSecurityException -> 0x0021 }
            r4.<init>((java.lang.String) r1)     // Catch:{ GeneralSecurityException -> 0x0021 }
            throw r4     // Catch:{ GeneralSecurityException -> 0x0021 }
        L_0x0059:
            jcifs.pac.PACDecodingException r5 = new jcifs.pac.PACDecodingException
            java.lang.String r6 = "Failed to calculate MAC"
            r5.<init>(r6, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.h.a(int, java.util.Map, byte[]):byte[]");
    }

    public static byte[] b(int i10, Key key, byte[] bArr) throws GeneralSecurityException {
        int h10 = h(i10);
        Mac instance = Mac.getInstance(c.f98605m);
        MessageDigest instance2 = MessageDigest.getInstance("MD5");
        instance.init(key);
        byte[] doFinal = instance.doFinal(f98573b);
        try {
            instance2.update((byte) (h10 & 255));
            instance2.update((byte) ((h10 >> 8) & 255));
            instance2.update((byte) ((h10 >> 16) & 255));
            instance2.update((byte) ((h10 >> 24) & 255));
            byte[] digest = instance2.digest(bArr);
            instance.reset();
            instance.init(new SecretKeySpec(doFinal, "HMAC"));
            return instance.doFinal(digest);
        } finally {
            Arrays.fill(doFinal, 0, doFinal.length, (byte) 0);
        }
    }

    public static byte[] c(int i10, KerberosKey kerberosKey, byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = new byte[12];
        byte[] e10 = e(kerberosKey, new byte[]{(byte) ((i10 >> 24) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255), -103});
        try {
            Mac instance = Mac.getInstance("HmacSHA1");
            instance.init(new SecretKeySpec(e10, "HMAC"));
            System.arraycopy(instance.doFinal(bArr), 0, bArr2, 0, 12);
            return bArr2;
        } finally {
            Arrays.fill(e10, 0, e10.length, (byte) 0);
        }
    }

    private static int d(byte[] bArr, byte[] bArr2, int i10, int i11) {
        int length = bArr.length;
        int i12 = length << 3;
        int i13 = (((i12 - 1) + ((i12 + 13) * (i11 / length))) + ((length - (i11 % length)) << 3)) % i12;
        int i14 = i13 >>> 3;
        int length2 = i11 % bArr2.length;
        int i15 = i10 + (bArr2[length2] & 255) + ((((bArr[(length - i14) % length] & 255) | ((bArr[((length - 1) - i14) % length] & 255) << 8)) >>> ((i13 & 7) + 1)) & 255);
        bArr2[length2] = (byte) (i15 & 255);
        return i15 >>> 8;
    }

    public static byte[] e(KerberosKey kerberosKey, byte[] bArr) throws GeneralSecurityException {
        byte[] encoded = kerberosKey.getEncoded();
        Cipher instance = Cipher.getInstance("AES/CBC/NoPadding");
        SecretKeySpec secretKeySpec = new SecretKeySpec(encoded, "AES");
        byte[] bArr2 = f98574c;
        instance.init(1, secretKeySpec, new IvParameterSpec(bArr2, 0, bArr2.length));
        if (bArr.length != instance.getBlockSize()) {
            bArr = f(bArr, instance.getBlockSize());
        }
        int length = encoded.length;
        byte[] bArr3 = new byte[length];
        int i10 = 0;
        while (i10 < length) {
            bArr = instance.doFinal(bArr);
            int min = Math.min(length - i10, bArr.length);
            System.arraycopy(bArr, 0, bArr3, i10, min);
            i10 += min;
        }
        return bArr3;
    }

    public static byte[] f(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        int i11 = 0;
        for (int g10 = g(i10, bArr.length) - 1; g10 >= 0; g10--) {
            i11 = d(bArr, bArr2, i11, g10);
        }
        if (i11 != 0) {
            for (int i12 = i10 - 1; i12 >= 0; i12--) {
                int i13 = i11 + (bArr2[i12] & 255);
                bArr2[i12] = (byte) (i13 & 255);
                i11 = i13 >>> 8;
            }
        }
        return bArr2;
    }

    private static int g(int i10, int i11) {
        int i12 = i10;
        int i13 = i11;
        while (i13 != 0) {
            int i14 = i12 % i13;
            i12 = i13;
            i13 = i14;
        }
        return (i10 * i11) / i12;
    }

    private static int h(int i10) {
        if (i10 == 3 || i10 == 9 || i10 == 23) {
            return 13;
        }
        return i10;
    }
}

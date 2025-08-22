package org.apache.commons.codec.digest;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.o;
import org.apache.commons.codec.binary.p;

public final class d {

    /* renamed from: b  reason: collision with root package name */
    private static final int f94460b = 1024;

    /* renamed from: a  reason: collision with root package name */
    private final Mac f94461a;

    @Deprecated
    public d() {
        this((Mac) null);
    }

    public d(String str, String str2) {
        this(str, p.k(str2));
    }

    public d(String str, byte[] bArr) {
        this(f(str, bArr));
    }

    private d(Mac mac) {
        this.f94461a = mac;
    }

    public d(HmacAlgorithms hmacAlgorithms, String str) {
        this(hmacAlgorithms.getName(), p.k(str));
    }

    public d(HmacAlgorithms hmacAlgorithms, byte[] bArr) {
        this(hmacAlgorithms.getName(), bArr);
    }

    @Deprecated
    public static String A(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_SHA_1, str).o(str2);
    }

    @Deprecated
    public static String B(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_SHA_1, bArr).n(inputStream);
    }

    @Deprecated
    public static String C(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_SHA_1, bArr).q(bArr2);
    }

    @Deprecated
    public static byte[] D(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_SHA_256, str).j(str2);
    }

    @Deprecated
    public static byte[] E(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_SHA_256, bArr).i(inputStream);
    }

    @Deprecated
    public static byte[] F(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_SHA_256, bArr).l(bArr2);
    }

    @Deprecated
    public static String G(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_SHA_256, str).o(str2);
    }

    @Deprecated
    public static String H(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_SHA_256, bArr).n(inputStream);
    }

    @Deprecated
    public static String I(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_SHA_256, bArr).q(bArr2);
    }

    @Deprecated
    public static byte[] J(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_SHA_384, str).j(str2);
    }

    @Deprecated
    public static byte[] K(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_SHA_384, bArr).i(inputStream);
    }

    @Deprecated
    public static byte[] L(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_SHA_384, bArr).l(bArr2);
    }

    @Deprecated
    public static String M(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_SHA_384, str).o(str2);
    }

    @Deprecated
    public static String N(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_SHA_384, bArr).n(inputStream);
    }

    @Deprecated
    public static String O(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_SHA_384, bArr).q(bArr2);
    }

    @Deprecated
    public static byte[] P(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_SHA_512, str).j(str2);
    }

    @Deprecated
    public static byte[] Q(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_SHA_512, bArr).i(inputStream);
    }

    @Deprecated
    public static byte[] R(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_SHA_512, bArr).l(bArr2);
    }

    @Deprecated
    public static String S(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_SHA_512, str).o(str2);
    }

    @Deprecated
    public static String T(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_SHA_512, bArr).n(inputStream);
    }

    @Deprecated
    public static String U(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_SHA_512, bArr).q(bArr2);
    }

    public static boolean V(String str) {
        try {
            Mac.getInstance(str);
            return true;
        } catch (NoSuchAlgorithmException unused) {
            return false;
        }
    }

    public static boolean W(HmacAlgorithms hmacAlgorithms) {
        try {
            Mac.getInstance(hmacAlgorithms.getName());
            return true;
        } catch (NoSuchAlgorithmException unused) {
            return false;
        }
    }

    public static Mac X(Mac mac, InputStream inputStream) throws IOException {
        mac.reset();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read <= -1) {
                return mac;
            }
            mac.update(bArr, 0, read);
        }
    }

    public static Mac Y(Mac mac, String str) {
        mac.reset();
        mac.update(p.k(str));
        return mac;
    }

    public static Mac Z(Mac mac, byte[] bArr) {
        mac.reset();
        mac.update(bArr);
        return mac;
    }

    @Deprecated
    public static Mac a(byte[] bArr) {
        return g(HmacAlgorithms.HMAC_MD5, bArr);
    }

    @Deprecated
    public static Mac b(byte[] bArr) {
        return g(HmacAlgorithms.HMAC_SHA_1, bArr);
    }

    @Deprecated
    public static Mac c(byte[] bArr) {
        return g(HmacAlgorithms.HMAC_SHA_256, bArr);
    }

    @Deprecated
    public static Mac d(byte[] bArr) {
        return g(HmacAlgorithms.HMAC_SHA_384, bArr);
    }

    @Deprecated
    public static Mac e(byte[] bArr) {
        return g(HmacAlgorithms.HMAC_SHA_512, bArr);
    }

    public static Mac f(String str, byte[] bArr) {
        if (bArr != null) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, str);
                Mac instance = Mac.getInstance(str);
                instance.init(secretKeySpec);
                return instance;
            } catch (NoSuchAlgorithmException e10) {
                throw new IllegalArgumentException(e10);
            } catch (InvalidKeyException e11) {
                throw new IllegalArgumentException(e11);
            }
        } else {
            throw new IllegalArgumentException("Null key");
        }
    }

    public static Mac g(HmacAlgorithms hmacAlgorithms, byte[] bArr) {
        return f(hmacAlgorithms.getName(), bArr);
    }

    @Deprecated
    public static byte[] r(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_MD5, str).j(str2);
    }

    @Deprecated
    public static byte[] s(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_MD5, bArr).i(inputStream);
    }

    @Deprecated
    public static byte[] t(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_MD5, bArr).l(bArr2);
    }

    @Deprecated
    public static String u(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_MD5, str).o(str2);
    }

    @Deprecated
    public static String v(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_MD5, bArr).n(inputStream);
    }

    @Deprecated
    public static String w(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_MD5, bArr).q(bArr2);
    }

    @Deprecated
    public static byte[] x(String str, String str2) {
        return new d(HmacAlgorithms.HMAC_SHA_1, str).j(str2);
    }

    @Deprecated
    public static byte[] y(byte[] bArr, InputStream inputStream) throws IOException {
        return new d(HmacAlgorithms.HMAC_SHA_1, bArr).i(inputStream);
    }

    @Deprecated
    public static byte[] z(byte[] bArr, byte[] bArr2) {
        return new d(HmacAlgorithms.HMAC_SHA_1, bArr).l(bArr2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0019, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001a, code lost:
        r3.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r1 = move-exception;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] h(java.io.File r3) throws java.io.IOException {
        /*
            r2 = this;
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r3)
            r0.<init>(r1)
            byte[] r3 = r2.i(r0)     // Catch:{ all -> 0x0012 }
            r0.close()
            return r3
        L_0x0012:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0014 }
        L_0x0014:
            r1 = move-exception
            r0.close()     // Catch:{ all -> 0x0019 }
            goto L_0x001d
        L_0x0019:
            r0 = move-exception
            r3.addSuppressed(r0)
        L_0x001d:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.digest.d.h(java.io.File):byte[]");
    }

    public byte[] i(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read <= -1) {
                return this.f94461a.doFinal();
            }
            this.f94461a.update(bArr, 0, read);
        }
    }

    public byte[] j(String str) {
        return this.f94461a.doFinal(p.k(str));
    }

    public byte[] k(ByteBuffer byteBuffer) {
        this.f94461a.update(byteBuffer);
        return this.f94461a.doFinal();
    }

    public byte[] l(byte[] bArr) {
        return this.f94461a.doFinal(bArr);
    }

    public String m(File file) throws IOException {
        return o.v(h(file));
    }

    public String n(InputStream inputStream) throws IOException {
        return o.v(i(inputStream));
    }

    public String o(String str) {
        return o.v(j(str));
    }

    public String p(ByteBuffer byteBuffer) {
        return o.v(k(byteBuffer));
    }

    public String q(byte[] bArr) {
        return o.v(l(bArr));
    }
}

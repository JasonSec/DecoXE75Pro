package org.apache.commons.codec.digest;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.binary.o;
import org.apache.commons.codec.binary.p;

public class c {

    /* renamed from: b  reason: collision with root package name */
    private static final int f94458b = 1024;

    /* renamed from: a  reason: collision with root package name */
    private final MessageDigest f94459a;

    @Deprecated
    public c() {
        this.f94459a = null;
    }

    public c(String str) {
        this(s(str));
    }

    public c(MessageDigest messageDigest) {
        this.f94459a = messageDigest;
    }

    public static MessageDigest A() {
        return s(f.f94475j);
    }

    public static String A0(String str) {
        return o.v(x0(str));
    }

    public static MessageDigest B() {
        return s("SHA3-256");
    }

    public static String B0(byte[] bArr) {
        return o.v(y0(bArr));
    }

    public static MessageDigest C() {
        return s(f.f94477l);
    }

    public static byte[] C0(InputStream inputStream) throws IOException {
        return g(C(), inputStream);
    }

    public static MessageDigest D() {
        return s(f.f94478m);
    }

    public static byte[] D0(String str) {
        return E0(p.k(str));
    }

    public static MessageDigest E() {
        return s("SHA-512");
    }

    public static byte[] E0(byte[] bArr) {
        return C().digest(bArr);
    }

    public static MessageDigest F() {
        return s(f.f94473h);
    }

    public static String F0(InputStream inputStream) throws IOException {
        return o.v(C0(inputStream));
    }

    public static MessageDigest G() {
        return s("SHA-512/256");
    }

    public static String G0(String str) {
        return o.v(D0(str));
    }

    @Deprecated
    public static MessageDigest H() {
        return x();
    }

    public static String H0(byte[] bArr) {
        return o.v(E0(bArr));
    }

    public static boolean I(String str) {
        return t(str, (MessageDigest) null) != null;
    }

    public static byte[] I0(InputStream inputStream) throws IOException {
        return g(D(), inputStream);
    }

    public static byte[] J(InputStream inputStream) throws IOException {
        return g(u(), inputStream);
    }

    public static byte[] J0(String str) {
        return K0(p.k(str));
    }

    public static byte[] K(String str) {
        return L(p.k(str));
    }

    public static byte[] K0(byte[] bArr) {
        return D().digest(bArr);
    }

    public static byte[] L(byte[] bArr) {
        return u().digest(bArr);
    }

    public static String L0(InputStream inputStream) throws IOException {
        return o.v(I0(inputStream));
    }

    public static String M(InputStream inputStream) throws IOException {
        return o.v(J(inputStream));
    }

    public static String M0(String str) {
        return o.v(J0(str));
    }

    public static String N(String str) {
        return o.v(K(str));
    }

    public static String N0(byte[] bArr) {
        return o.v(K0(bArr));
    }

    public static String O(byte[] bArr) {
        return o.v(L(bArr));
    }

    public static byte[] O0(InputStream inputStream) throws IOException {
        return g(E(), inputStream);
    }

    public static byte[] P(InputStream inputStream) throws IOException {
        return g(v(), inputStream);
    }

    public static byte[] P0(String str) {
        return Q0(p.k(str));
    }

    public static byte[] Q(String str) {
        return R(p.k(str));
    }

    public static byte[] Q0(byte[] bArr) {
        return E().digest(bArr);
    }

    public static byte[] R(byte[] bArr) {
        return v().digest(bArr);
    }

    public static String R0(InputStream inputStream) throws IOException {
        return o.v(O0(inputStream));
    }

    public static String S(InputStream inputStream) throws IOException {
        return o.v(P(inputStream));
    }

    public static String S0(String str) {
        return o.v(P0(str));
    }

    public static String T(String str) {
        return o.v(Q(str));
    }

    public static String T0(byte[] bArr) {
        return o.v(Q0(bArr));
    }

    public static String U(byte[] bArr) {
        return o.v(R(bArr));
    }

    public static byte[] U0(InputStream inputStream) throws IOException {
        return g(F(), inputStream);
    }

    @Deprecated
    public static byte[] V(InputStream inputStream) throws IOException {
        return Y(inputStream);
    }

    public static byte[] V0(String str) {
        return W0(p.k(str));
    }

    @Deprecated
    public static byte[] W(String str) {
        return Z(str);
    }

    public static byte[] W0(byte[] bArr) {
        return F().digest(bArr);
    }

    @Deprecated
    public static byte[] X(byte[] bArr) {
        return a0(bArr);
    }

    public static String X0(InputStream inputStream) throws IOException {
        return o.v(U0(inputStream));
    }

    public static byte[] Y(InputStream inputStream) throws IOException {
        return g(x(), inputStream);
    }

    public static String Y0(String str) {
        return o.v(V0(str));
    }

    public static byte[] Z(String str) {
        return a0(p.k(str));
    }

    public static String Z0(byte[] bArr) {
        return o.v(W0(bArr));
    }

    public static byte[] a0(byte[] bArr) {
        return x().digest(bArr);
    }

    public static byte[] a1(InputStream inputStream) throws IOException {
        return g(G(), inputStream);
    }

    public static String b0(InputStream inputStream) throws IOException {
        return o.v(Y(inputStream));
    }

    public static byte[] b1(String str) {
        return c1(p.k(str));
    }

    public static String c0(String str) {
        return o.v(Z(str));
    }

    public static byte[] c1(byte[] bArr) {
        return G().digest(bArr);
    }

    public static String d0(byte[] bArr) {
        return o.v(a0(bArr));
    }

    public static String d1(InputStream inputStream) throws IOException {
        return o.v(a1(inputStream));
    }

    public static byte[] e0(InputStream inputStream) throws IOException {
        return g(y(), inputStream);
    }

    public static String e1(String str) {
        return o.v(b1(str));
    }

    public static byte[] f(MessageDigest messageDigest, File file) throws IOException {
        return j1(messageDigest, file).digest();
    }

    public static byte[] f0(String str) {
        return g0(p.k(str));
    }

    public static String f1(byte[] bArr) {
        return o.v(c1(bArr));
    }

    public static byte[] g(MessageDigest messageDigest, InputStream inputStream) throws IOException {
        return k1(messageDigest, inputStream).digest();
    }

    public static byte[] g0(byte[] bArr) {
        return y().digest(bArr);
    }

    @Deprecated
    public static String g1(InputStream inputStream) throws IOException {
        return b0(inputStream);
    }

    public static byte[] h(MessageDigest messageDigest, RandomAccessFile randomAccessFile) throws IOException {
        return l1(messageDigest, randomAccessFile).digest();
    }

    public static String h0(InputStream inputStream) throws IOException {
        return o.v(e0(inputStream));
    }

    @Deprecated
    public static String h1(String str) {
        return c0(str);
    }

    public static byte[] i(MessageDigest messageDigest, ByteBuffer byteBuffer) {
        messageDigest.update(byteBuffer);
        return messageDigest.digest();
    }

    public static String i0(String str) {
        return o.v(f0(str));
    }

    @Deprecated
    public static String i1(byte[] bArr) {
        return d0(bArr);
    }

    public static byte[] j(MessageDigest messageDigest, Path path, OpenOption... openOptionArr) throws IOException {
        return p1(messageDigest, path, openOptionArr).digest();
    }

    public static String j0(byte[] bArr) {
        return o.v(g0(bArr));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0019, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001a, code lost:
        r2.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r3 = move-exception;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.security.MessageDigest j1(java.security.MessageDigest r2, java.io.File r3) throws java.io.IOException {
        /*
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r3)
            r0.<init>(r1)
            java.security.MessageDigest r2 = k1(r2, r0)     // Catch:{ all -> 0x0012 }
            r0.close()
            return r2
        L_0x0012:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0014 }
        L_0x0014:
            r3 = move-exception
            r0.close()     // Catch:{ all -> 0x0019 }
            goto L_0x001d
        L_0x0019:
            r0 = move-exception
            r2.addSuppressed(r0)
        L_0x001d:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.digest.c.j1(java.security.MessageDigest, java.io.File):java.security.MessageDigest");
    }

    public static byte[] k(MessageDigest messageDigest, byte[] bArr) {
        return messageDigest.digest(bArr);
    }

    public static byte[] k0(InputStream inputStream) throws IOException {
        return g(z(), inputStream);
    }

    public static MessageDigest k1(MessageDigest messageDigest, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read <= -1) {
                return messageDigest;
            }
            messageDigest.update(bArr, 0, read);
        }
    }

    public static byte[] l0(String str) {
        return m0(p.k(str));
    }

    public static MessageDigest l1(MessageDigest messageDigest, RandomAccessFile randomAccessFile) throws IOException {
        return o1(messageDigest, randomAccessFile.getChannel());
    }

    public static byte[] m0(byte[] bArr) {
        return z().digest(bArr);
    }

    public static MessageDigest m1(MessageDigest messageDigest, String str) {
        messageDigest.update(p.k(str));
        return messageDigest;
    }

    public static String n0(InputStream inputStream) throws IOException {
        return o.v(k0(inputStream));
    }

    public static MessageDigest n1(MessageDigest messageDigest, ByteBuffer byteBuffer) {
        messageDigest.update(byteBuffer);
        return messageDigest;
    }

    public static String o0(String str) {
        return o.v(l0(str));
    }

    private static MessageDigest o1(MessageDigest messageDigest, FileChannel fileChannel) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(1024);
        while (fileChannel.read(allocate) > 0) {
            allocate.flip();
            messageDigest.update(allocate);
            allocate.clear();
        }
        return messageDigest;
    }

    public static String p0(byte[] bArr) {
        return o.v(m0(bArr));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0019, code lost:
        r1.addSuppressed(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0013, code lost:
        r2 = move-exception;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.security.MessageDigest p1(java.security.MessageDigest r1, java.nio.file.Path r2, java.nio.file.OpenOption... r3) throws java.io.IOException {
        /*
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream
            java.io.InputStream r2 = java.nio.file.Files.newInputStream(r2, r3)
            r0.<init>(r2)
            java.security.MessageDigest r1 = k1(r1, r0)     // Catch:{ all -> 0x0011 }
            r0.close()
            return r1
        L_0x0011:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0013 }
        L_0x0013:
            r2 = move-exception
            r0.close()     // Catch:{ all -> 0x0018 }
            goto L_0x001c
        L_0x0018:
            r3 = move-exception
            r1.addSuppressed(r3)
        L_0x001c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.digest.c.p1(java.security.MessageDigest, java.nio.file.Path, java.nio.file.OpenOption[]):java.security.MessageDigest");
    }

    public static byte[] q0(InputStream inputStream) throws IOException {
        return g(A(), inputStream);
    }

    public static MessageDigest q1(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.update(bArr);
        return messageDigest;
    }

    public static byte[] r0(String str) {
        return s0(p.k(str));
    }

    public static MessageDigest s(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static byte[] s0(byte[] bArr) {
        return A().digest(bArr);
    }

    public static MessageDigest t(String str, MessageDigest messageDigest) {
        try {
            return MessageDigest.getInstance(str);
        } catch (Exception unused) {
            return messageDigest;
        }
    }

    public static String t0(InputStream inputStream) throws IOException {
        return o.v(q0(inputStream));
    }

    public static MessageDigest u() {
        return s(f.f94466a);
    }

    public static String u0(String str) {
        return o.v(r0(str));
    }

    public static MessageDigest v() {
        return s("MD5");
    }

    public static String v0(byte[] bArr) {
        return o.v(s0(bArr));
    }

    public static byte[] w0(InputStream inputStream) throws IOException {
        return g(B(), inputStream);
    }

    public static MessageDigest x() {
        return s("SHA-1");
    }

    public static byte[] x0(String str) {
        return y0(p.k(str));
    }

    public static MessageDigest y() {
        return s("SHA-256");
    }

    public static byte[] y0(byte[] bArr) {
        return B().digest(bArr);
    }

    public static MessageDigest z() {
        return s("SHA-384");
    }

    public static String z0(InputStream inputStream) throws IOException {
        return o.v(w0(inputStream));
    }

    public byte[] a(File file) throws IOException {
        return j1(this.f94459a, file).digest();
    }

    public byte[] b(InputStream inputStream) throws IOException {
        return k1(this.f94459a, inputStream).digest();
    }

    public byte[] c(String str) {
        return m1(this.f94459a, str).digest();
    }

    public byte[] d(ByteBuffer byteBuffer) {
        return n1(this.f94459a, byteBuffer).digest();
    }

    public byte[] e(Path path, OpenOption... openOptionArr) throws IOException {
        return p1(this.f94459a, path, openOptionArr).digest();
    }

    public byte[] l(byte[] bArr) {
        return q1(this.f94459a, bArr).digest();
    }

    public String m(File file) throws IOException {
        return o.v(a(file));
    }

    public String n(InputStream inputStream) throws IOException {
        return o.v(b(inputStream));
    }

    public String o(String str) {
        return o.v(c(str));
    }

    public String p(ByteBuffer byteBuffer) {
        return o.v(d(byteBuffer));
    }

    public String q(Path path, OpenOption... openOptionArr) throws IOException {
        return o.v(e(path, openOptionArr));
    }

    public String r(byte[] bArr) {
        return o.v(l(bArr));
    }

    public MessageDigest w() {
        return this.f94459a;
    }
}

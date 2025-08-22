package org.apache.commons.codec.net;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.BitSet;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.p;
import um.a;
import um.b;
import um.h;
import um.i;

public class d implements b, a, i, h {

    /* renamed from: c  reason: collision with root package name */
    private static final BitSet f94720c = new BitSet(256);

    /* renamed from: d  reason: collision with root package name */
    private static final byte f94721d = 61;

    /* renamed from: e  reason: collision with root package name */
    private static final byte f94722e = 9;

    /* renamed from: f  reason: collision with root package name */
    private static final byte f94723f = 32;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f94724g = 13;

    /* renamed from: h  reason: collision with root package name */
    private static final byte f94725h = 10;

    /* renamed from: i  reason: collision with root package name */
    private static final int f94726i = 73;

    /* renamed from: a  reason: collision with root package name */
    private final Charset f94727a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f94728b;

    static {
        for (int i10 = 33; i10 <= 60; i10++) {
            f94720c.set(i10);
        }
        for (int i11 = 62; i11 <= 126; i11++) {
            f94720c.set(i11);
        }
        BitSet bitSet = f94720c;
        bitSet.set(9);
        bitSet.set(32);
    }

    public d() {
        this(StandardCharsets.UTF_8, false);
    }

    public d(String str) throws IllegalCharsetNameException, IllegalArgumentException, UnsupportedCharsetException {
        this(Charset.forName(str), false);
    }

    public d(Charset charset) {
        this(charset, false);
    }

    public d(Charset charset, boolean z10) {
        this.f94727a = charset;
        this.f94728b = z10;
    }

    public d(boolean z10) {
        this(StandardCharsets.UTF_8, z10);
    }

    public static final byte[] h(byte[] bArr) throws DecoderException {
        if (bArr == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        while (i10 < bArr.length) {
            byte b10 = bArr[i10];
            if (b10 == 61) {
                i10++;
                try {
                    byte b11 = bArr[i10];
                    if (b11 != 13) {
                        i10++;
                        byteArrayOutputStream.write((char) ((g.a(b11) << 4) + g.a(bArr[i10])));
                    }
                } catch (ArrayIndexOutOfBoundsException e10) {
                    throw new DecoderException("Invalid quoted-printable encoding", e10);
                }
            } else if (!(b10 == 13 || b10 == 10)) {
                byteArrayOutputStream.write(b10);
            }
            i10++;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static int k(int i10, boolean z10, ByteArrayOutputStream byteArrayOutputStream) {
        if (z10) {
            return l(i10, byteArrayOutputStream);
        }
        byteArrayOutputStream.write(i10);
        return 1;
    }

    private static final int l(int i10, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write(61);
        char b10 = g.b(i10 >> 4);
        char b11 = g.b(i10);
        byteArrayOutputStream.write(b10);
        byteArrayOutputStream.write(b11);
        return 3;
    }

    public static final byte[] m(BitSet bitSet, byte[] bArr) {
        return n(bitSet, bArr, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final byte[] n(java.util.BitSet r9, byte[] r10, boolean r11) {
        /*
            if (r10 != 0) goto L_0x0004
            r9 = 0
            return r9
        L_0x0004:
            if (r9 != 0) goto L_0x0008
            java.util.BitSet r9 = f94720c
        L_0x0008:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 0
            if (r11 == 0) goto L_0x00a3
            r11 = 1
            r3 = r11
            r2 = r1
        L_0x0013:
            int r4 = r10.length
            int r4 = r4 + -3
            r5 = 10
            r6 = 13
            r7 = 61
            if (r2 >= r4) goto L_0x0051
            int r4 = q(r2, r10)
            r8 = 73
            if (r3 >= r8) goto L_0x0031
            boolean r5 = r9.get(r4)
            r5 = r5 ^ r11
            int r4 = k(r4, r5, r0)
            int r3 = r3 + r4
            goto L_0x004e
        L_0x0031:
            boolean r3 = r9.get(r4)
            if (r3 == 0) goto L_0x0040
            boolean r3 = r(r4)
            if (r3 == 0) goto L_0x003e
            goto L_0x0040
        L_0x003e:
            r3 = r1
            goto L_0x0041
        L_0x0040:
            r3 = r11
        L_0x0041:
            k(r4, r3, r0)
            r0.write(r7)
            r0.write(r6)
            r0.write(r5)
            r3 = r11
        L_0x004e:
            int r2 = r2 + 1
            goto L_0x0013
        L_0x0051:
            int r2 = r10.length
            int r2 = r2 + -3
            int r2 = q(r2, r10)
            boolean r4 = r9.get(r2)
            if (r4 == 0) goto L_0x006b
            boolean r4 = r(r2)
            if (r4 == 0) goto L_0x0069
            r4 = 68
            if (r3 <= r4) goto L_0x0069
            goto L_0x006b
        L_0x0069:
            r4 = r1
            goto L_0x006c
        L_0x006b:
            r4 = r11
        L_0x006c:
            int r2 = k(r2, r4, r0)
            int r3 = r3 + r2
            r2 = 71
            if (r3 <= r2) goto L_0x007e
            r0.write(r7)
            r0.write(r6)
            r0.write(r5)
        L_0x007e:
            int r2 = r10.length
            int r2 = r2 + -2
        L_0x0081:
            int r3 = r10.length
            if (r2 >= r3) goto L_0x00bc
            int r3 = q(r2, r10)
            boolean r4 = r9.get(r3)
            if (r4 == 0) goto L_0x009c
            int r4 = r10.length
            int r4 = r4 + -2
            if (r2 <= r4) goto L_0x009a
            boolean r4 = r(r3)
            if (r4 == 0) goto L_0x009a
            goto L_0x009c
        L_0x009a:
            r4 = r1
            goto L_0x009d
        L_0x009c:
            r4 = r11
        L_0x009d:
            k(r3, r4, r0)
            int r2 = r2 + 1
            goto L_0x0081
        L_0x00a3:
            int r11 = r10.length
        L_0x00a4:
            if (r1 >= r11) goto L_0x00bc
            byte r2 = r10[r1]
            if (r2 >= 0) goto L_0x00ac
            int r2 = r2 + 256
        L_0x00ac:
            boolean r3 = r9.get(r2)
            if (r3 == 0) goto L_0x00b6
            r0.write(r2)
            goto L_0x00b9
        L_0x00b6:
            l(r2, r0)
        L_0x00b9:
            int r1 = r1 + 1
            goto L_0x00a4
        L_0x00bc:
            byte[] r9 = r0.toByteArray()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.net.d.n(java.util.BitSet, byte[], boolean):byte[]");
    }

    private static int q(int i10, byte[] bArr) {
        byte b10 = bArr[i10];
        return b10 < 0 ? b10 + 256 : b10;
    }

    private static boolean r(int i10) {
        return i10 == 32 || i10 == 9;
    }

    public byte[] a(byte[] bArr) throws DecoderException {
        return h(bArr);
    }

    public String b(String str) throws DecoderException {
        return g(str, o());
    }

    public String c(String str) throws EncoderException {
        return j(str, o());
    }

    public Object d(Object obj) throws DecoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return a((byte[]) obj);
        }
        if (obj instanceof String) {
            return b((String) obj);
        }
        throw new DecoderException("Objects of type " + obj.getClass().getName() + " cannot be quoted-printable decoded");
    }

    public byte[] e(byte[] bArr) {
        return n(f94720c, bArr, this.f94728b);
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return e((byte[]) obj);
        }
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be quoted-printable encoded");
    }

    public String f(String str, String str2) throws DecoderException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return new String(a(p.g(str)), str2);
    }

    public String g(String str, Charset charset) throws DecoderException {
        if (str == null) {
            return null;
        }
        return new String(a(p.g(str)), charset);
    }

    public String i(String str, String str2) throws UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return p.p(e(str.getBytes(str2)));
    }

    public String j(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return p.p(e(str.getBytes(charset)));
    }

    public Charset o() {
        return this.f94727a;
    }

    public String p() {
        return this.f94727a.name();
    }
}

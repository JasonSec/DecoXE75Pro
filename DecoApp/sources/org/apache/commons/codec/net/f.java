package org.apache.commons.codec.net;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.BitSet;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.p;
import um.a;
import um.b;
import um.h;
import um.i;

public class f implements b, a, i, h {

    /* renamed from: b  reason: collision with root package name */
    protected static final byte f94732b = 37;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    protected static final BitSet f94733c;

    /* renamed from: d  reason: collision with root package name */
    private static final BitSet f94734d = new BitSet(256);
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    protected volatile String f94735a;

    static {
        for (int i10 = 97; i10 <= 122; i10++) {
            f94734d.set(i10);
        }
        for (int i11 = 65; i11 <= 90; i11++) {
            f94734d.set(i11);
        }
        for (int i12 = 48; i12 <= 57; i12++) {
            f94734d.set(i12);
        }
        BitSet bitSet = f94734d;
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        bitSet.set(42);
        bitSet.set(32);
        f94733c = (BitSet) bitSet.clone();
    }

    public f() {
        this("UTF-8");
    }

    public f(String str) {
        this.f94735a = str;
    }

    public static final byte[] g(byte[] bArr) throws DecoderException {
        if (bArr == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        while (i10 < bArr.length) {
            byte b10 = bArr[i10];
            if (b10 == 43) {
                b10 = 32;
            } else if (b10 == 37) {
                int i11 = i10 + 1;
                try {
                    int a10 = g.a(bArr[i11]);
                    i10 = i11 + 1;
                    byteArrayOutputStream.write((char) ((a10 << 4) + g.a(bArr[i10])));
                    i10++;
                } catch (ArrayIndexOutOfBoundsException e10) {
                    throw new DecoderException("Invalid URL encoding: ", e10);
                }
            }
            byteArrayOutputStream.write(b10);
            i10++;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final byte[] i(java.util.BitSet r5, byte[] r6) {
        /*
            if (r6 != 0) goto L_0x0004
            r5 = 0
            return r5
        L_0x0004:
            if (r5 != 0) goto L_0x0008
            java.util.BitSet r5 = f94734d
        L_0x0008:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            int r1 = r6.length
            r2 = 0
        L_0x000f:
            if (r2 >= r1) goto L_0x003c
            byte r3 = r6[r2]
            if (r3 >= 0) goto L_0x0017
            int r3 = r3 + 256
        L_0x0017:
            boolean r4 = r5.get(r3)
            if (r4 == 0) goto L_0x0024
            r4 = 32
            if (r3 != r4) goto L_0x0036
            r3 = 43
            goto L_0x0036
        L_0x0024:
            r4 = 37
            r0.write(r4)
            int r4 = r3 >> 4
            char r4 = org.apache.commons.codec.net.g.b(r4)
            char r3 = org.apache.commons.codec.net.g.b(r3)
            r0.write(r4)
        L_0x0036:
            r0.write(r3)
            int r2 = r2 + 1
            goto L_0x000f
        L_0x003c:
            byte[] r5 = r0.toByteArray()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.net.f.i(java.util.BitSet, byte[]):byte[]");
    }

    public byte[] a(byte[] bArr) throws DecoderException {
        return g(bArr);
    }

    public String b(String str) throws DecoderException {
        if (str == null) {
            return null;
        }
        try {
            return f(str, j());
        } catch (UnsupportedEncodingException e10) {
            throw new DecoderException(e10.getMessage(), e10);
        }
    }

    public String c(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        try {
            return h(str, j());
        } catch (UnsupportedEncodingException e10) {
            throw new EncoderException(e10.getMessage(), e10);
        }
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
        throw new DecoderException("Objects of type " + obj.getClass().getName() + " cannot be URL decoded");
    }

    public byte[] e(byte[] bArr) {
        return i(f94734d, bArr);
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
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be URL encoded");
    }

    public String f(String str, String str2) throws DecoderException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return new String(a(p.g(str)), str2);
    }

    public String h(String str, String str2) throws UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return p.p(e(str.getBytes(str2)));
    }

    public String j() {
        return this.f94735a;
    }

    @Deprecated
    public String k() {
        return this.f94735a;
    }
}

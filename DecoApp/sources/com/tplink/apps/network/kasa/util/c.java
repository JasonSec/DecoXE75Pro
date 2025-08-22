package com.tplink.apps.network.kasa.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import um.a;
import um.b;
import um.d;

public class c implements b, a {

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f44284b = d.f98370f;

    /* renamed from: c  reason: collision with root package name */
    public static final String f44285c = "UTF-8";

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f44286d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f44287e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    private final Charset f44288a;

    public c() {
        this.f44288a = f44284b;
    }

    public c(String str) {
        this(Charset.forName(str));
    }

    public c(Charset charset) {
        this.f44288a = charset;
    }

    public static byte[] g(String str) throws DecoderException {
        return h(str.toCharArray());
    }

    public static byte[] h(char[] cArr) throws DecoderException {
        int length = cArr.length;
        if ((length & 1) == 0) {
            byte[] bArr = new byte[(length >> 1)];
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i10 + 1;
                i10 = i12 + 1;
                bArr[i11] = (byte) (((v(cArr[i10], i10) << 4) | v(cArr[i12], i12)) & 255);
                i11++;
            }
            return bArr;
        }
        throw new DecoderException("Odd number of characters.");
    }

    public static char[] j(ByteBuffer byteBuffer) {
        return k(byteBuffer, true);
    }

    public static char[] k(ByteBuffer byteBuffer, boolean z10) {
        return l(byteBuffer, z10 ? f44286d : f44287e);
    }

    protected static char[] l(ByteBuffer byteBuffer, char[] cArr) {
        return o(byteBuffer.array(), cArr);
    }

    public static char[] m(byte[] bArr) {
        return n(bArr, true);
    }

    public static char[] n(byte[] bArr, boolean z10) {
        return o(bArr, z10 ? f44286d : f44287e);
    }

    protected static char[] o(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[(r0 << 1)];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 & 240) >>> 4];
            i10 = i11 + 1;
            cArr2[i11] = cArr[b10 & BinaryMemcacheOpcodes.PREPEND];
        }
        return cArr2;
    }

    public static String p(ByteBuffer byteBuffer) {
        return new String(j(byteBuffer));
    }

    public static String q(ByteBuffer byteBuffer, boolean z10) {
        return new String(k(byteBuffer, z10));
    }

    public static String r(byte[] bArr) {
        return new String(m(bArr));
    }

    public static String s(byte[] bArr, boolean z10) {
        return new String(n(bArr, z10));
    }

    protected static int v(char c10, int i10) throws DecoderException {
        int digit = Character.digit(c10, 16);
        if (digit != -1) {
            return digit;
        }
        throw new DecoderException("Illegal hexadecimal character " + c10 + " at index " + i10);
    }

    public byte[] a(byte[] bArr) throws DecoderException {
        return h(new String(bArr, t()).toCharArray());
    }

    public Object d(Object obj) throws DecoderException {
        if (obj instanceof String) {
            return d(((String) obj).toCharArray());
        }
        if (obj instanceof byte[]) {
            return a((byte[]) obj);
        }
        if (obj instanceof ByteBuffer) {
            return f((ByteBuffer) obj);
        }
        try {
            return h((char[]) obj);
        } catch (ClassCastException e10) {
            throw new DecoderException(e10.getMessage(), e10);
        }
    }

    public byte[] e(byte[] bArr) {
        return r(bArr).getBytes(t());
    }

    public Object encode(Object obj) throws EncoderException {
        byte[] bArr;
        if (obj instanceof String) {
            bArr = ((String) obj).getBytes(t());
        } else if (obj instanceof ByteBuffer) {
            bArr = ((ByteBuffer) obj).array();
        } else {
            try {
                bArr = (byte[]) obj;
            } catch (ClassCastException e10) {
                throw new EncoderException(e10.getMessage(), e10);
            }
        }
        return m(bArr);
    }

    public byte[] f(ByteBuffer byteBuffer) throws DecoderException {
        return h(new String(byteBuffer.array(), t()).toCharArray());
    }

    public byte[] i(ByteBuffer byteBuffer) {
        return p(byteBuffer).getBytes(t());
    }

    public Charset t() {
        return this.f44288a;
    }

    public String toString() {
        return super.toString() + "[charsetName=" + this.f44288a + "]";
    }

    public String u() {
        return this.f44288a.name();
    }
}

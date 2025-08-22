package org.apache.commons.codec.binary;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import um.a;
import um.b;

public class o implements b, a {

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f94451b = StandardCharsets.UTF_8;

    /* renamed from: c  reason: collision with root package name */
    public static final String f94452c = "UTF-8";

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f94453d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f94454e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    private final Charset f94455a;

    public o() {
        this.f94455a = f94451b;
    }

    public o(String str) {
        this(Charset.forName(str));
    }

    public o(Charset charset) {
        this.f94455a = charset;
    }

    protected static int A(char c10, int i10) throws DecoderException {
        int digit = Character.digit(c10, 16);
        if (digit != -1) {
            return digit;
        }
        throw new DecoderException("Illegal hexadecimal character " + c10 + " at index " + i10);
    }

    public static int g(char[] cArr, byte[] bArr, int i10) throws DecoderException {
        int length = cArr.length;
        if ((length & 1) == 0) {
            int i11 = length >> 1;
            if (bArr.length - i10 >= i11) {
                int i12 = 0;
                while (i12 < length) {
                    int i13 = i12 + 1;
                    i12 = i13 + 1;
                    bArr[i10] = (byte) (((A(cArr[i12], i12) << 4) | A(cArr[i13], i13)) & 255);
                    i10++;
                }
                return i11;
            }
            throw new DecoderException("Output array is not large enough to accommodate decoded data.");
        }
        throw new DecoderException("Odd number of characters.");
    }

    public static byte[] h(String str) throws DecoderException {
        return i(str.toCharArray());
    }

    public static byte[] i(char[] cArr) throws DecoderException {
        byte[] bArr = new byte[(cArr.length >> 1)];
        g(cArr, bArr, 0);
        return bArr;
    }

    public static void k(byte[] bArr, int i10, int i11, boolean z10, char[] cArr, int i12) {
        l(bArr, i10, i11, z10 ? f94453d : f94454e, cArr, i12);
    }

    private static void l(byte[] bArr, int i10, int i11, char[] cArr, char[] cArr2, int i12) {
        for (int i13 = i10; i13 < i10 + i11; i13++) {
            int i14 = i12 + 1;
            byte b10 = bArr[i13];
            cArr2[i12] = cArr[(b10 & 240) >>> 4];
            i12 = i14 + 1;
            cArr2[i14] = cArr[b10 & BinaryMemcacheOpcodes.PREPEND];
        }
    }

    public static char[] m(ByteBuffer byteBuffer) {
        return n(byteBuffer, true);
    }

    public static char[] n(ByteBuffer byteBuffer, boolean z10) {
        return o(byteBuffer, z10 ? f94453d : f94454e);
    }

    protected static char[] o(ByteBuffer byteBuffer, char[] cArr) {
        return s(z(byteBuffer), cArr);
    }

    public static char[] p(byte[] bArr) {
        return r(bArr, true);
    }

    public static char[] q(byte[] bArr, int i10, int i11, boolean z10) {
        char[] cArr = new char[(i11 << 1)];
        l(bArr, i10, i11, z10 ? f94453d : f94454e, cArr, 0);
        return cArr;
    }

    public static char[] r(byte[] bArr, boolean z10) {
        return s(bArr, z10 ? f94453d : f94454e);
    }

    protected static char[] s(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[(bArr.length << 1)];
        l(bArr, 0, bArr.length, cArr, cArr2, 0);
        return cArr2;
    }

    public static String t(ByteBuffer byteBuffer) {
        return new String(m(byteBuffer));
    }

    public static String u(ByteBuffer byteBuffer, boolean z10) {
        return new String(n(byteBuffer, z10));
    }

    public static String v(byte[] bArr) {
        return new String(p(bArr));
    }

    public static String w(byte[] bArr, boolean z10) {
        return new String(r(bArr, z10));
    }

    private static byte[] z(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        if (byteBuffer.hasArray()) {
            byte[] array = byteBuffer.array();
            if (remaining == array.length) {
                byteBuffer.position(remaining);
                return array;
            }
        }
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr);
        return bArr;
    }

    public byte[] a(byte[] bArr) throws DecoderException {
        return i(new String(bArr, x()).toCharArray());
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
            return i((char[]) obj);
        } catch (ClassCastException e10) {
            throw new DecoderException(e10.getMessage(), e10);
        }
    }

    public byte[] e(byte[] bArr) {
        return v(bArr).getBytes(x());
    }

    public Object encode(Object obj) throws EncoderException {
        byte[] bArr;
        if (obj instanceof String) {
            bArr = ((String) obj).getBytes(x());
        } else if (obj instanceof ByteBuffer) {
            bArr = z((ByteBuffer) obj);
        } else {
            try {
                bArr = (byte[]) obj;
            } catch (ClassCastException e10) {
                throw new EncoderException(e10.getMessage(), e10);
            }
        }
        return p(bArr);
    }

    public byte[] f(ByteBuffer byteBuffer) throws DecoderException {
        return i(new String(z(byteBuffer), x()).toCharArray());
    }

    public byte[] j(ByteBuffer byteBuffer) {
        return t(byteBuffer).getBytes(x());
    }

    public String toString() {
        return super.toString() + "[charsetName=" + this.f94455a + "]";
    }

    public Charset x() {
        return this.f94455a;
    }

    public String y() {
        return this.f94455a.name();
    }
}

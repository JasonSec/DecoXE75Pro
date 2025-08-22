package org.apache.commons.codec.net;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import um.h;
import um.i;

public class c extends e implements i, h {

    /* renamed from: f  reason: collision with root package name */
    private static final BitSet f94715f;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f94716g = 32;

    /* renamed from: h  reason: collision with root package name */
    private static final byte f94717h = 95;

    /* renamed from: d  reason: collision with root package name */
    private final Charset f94718d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f94719e;

    static {
        BitSet bitSet = new BitSet(256);
        f94715f = bitSet;
        bitSet.set(32);
        bitSet.set(33);
        bitSet.set(34);
        bitSet.set(35);
        bitSet.set(36);
        bitSet.set(37);
        bitSet.set(38);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        bitSet.set(42);
        bitSet.set(43);
        bitSet.set(44);
        bitSet.set(45);
        bitSet.set(46);
        bitSet.set(47);
        for (int i10 = 48; i10 <= 57; i10++) {
            f94715f.set(i10);
        }
        BitSet bitSet2 = f94715f;
        bitSet2.set(58);
        bitSet2.set(59);
        bitSet2.set(60);
        bitSet2.set(62);
        bitSet2.set(64);
        for (int i11 = 65; i11 <= 90; i11++) {
            f94715f.set(i11);
        }
        BitSet bitSet3 = f94715f;
        bitSet3.set(91);
        bitSet3.set(92);
        bitSet3.set(93);
        bitSet3.set(94);
        bitSet3.set(96);
        for (int i12 = 97; i12 <= 122; i12++) {
            f94715f.set(i12);
        }
        BitSet bitSet4 = f94715f;
        bitSet4.set(123);
        bitSet4.set(124);
        bitSet4.set(125);
        bitSet4.set(126);
    }

    public c() {
        this(StandardCharsets.UTF_8);
    }

    public c(String str) {
        this(Charset.forName(str));
    }

    public c(Charset charset) {
        this.f94719e = false;
        this.f94718d = charset;
    }

    public String b(String str) throws DecoderException {
        if (str == null) {
            return null;
        }
        try {
            return f(str);
        } catch (UnsupportedEncodingException e10) {
            throw new DecoderException(e10.getMessage(), e10);
        }
    }

    public String c(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        return m(str, n());
    }

    public Object d(Object obj) throws DecoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return b((String) obj);
        }
        throw new DecoderException("Objects of type " + obj.getClass().getName() + " cannot be decoded using Q codec");
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be encoded using Q codec");
    }

    /* access modifiers changed from: protected */
    public byte[] g(byte[] bArr) throws DecoderException {
        boolean z10;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z10 = false;
                break;
            } else if (bArr[i10] == 95) {
                z10 = true;
                break;
            } else {
                i10++;
            }
        }
        if (!z10) {
            return d.h(bArr);
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b10 = bArr[i11];
            if (b10 != 95) {
                bArr2[i11] = b10;
            } else {
                bArr2[i11] = 32;
            }
        }
        return d.h(bArr2);
    }

    /* access modifiers changed from: protected */
    public byte[] h(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] m10 = d.m(f94715f, bArr);
        if (this.f94719e) {
            for (int i10 = 0; i10 < m10.length; i10++) {
                if (m10[i10] == 32) {
                    m10[i10] = f94717h;
                }
            }
        }
        return m10;
    }

    /* access modifiers changed from: protected */
    public String k() {
        return "Q";
    }

    public String l(String str, String str2) throws EncoderException {
        if (str == null) {
            return null;
        }
        try {
            return i(str, str2);
        } catch (UnsupportedEncodingException e10) {
            throw new EncoderException(e10.getMessage(), e10);
        }
    }

    public String m(String str, Charset charset) throws EncoderException {
        if (str == null) {
            return null;
        }
        return j(str, charset);
    }

    public Charset n() {
        return this.f94718d;
    }

    public String o() {
        return this.f94718d.name();
    }

    public boolean p() {
        return this.f94719e;
    }

    public void q(boolean z10) {
        this.f94719e = z10;
    }
}

package org.apache.commons.codec.net;

import java.nio.ByteBuffer;
import java.util.BitSet;
import jcifs.internal.smb1.c;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import um.a;

public class b implements um.b, a {

    /* renamed from: e  reason: collision with root package name */
    private static final byte f94710e = 37;

    /* renamed from: a  reason: collision with root package name */
    private final BitSet f94711a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f94712b;

    /* renamed from: c  reason: collision with root package name */
    private int f94713c;

    /* renamed from: d  reason: collision with root package name */
    private int f94714d;

    public b() {
        this.f94711a = new BitSet();
        this.f94713c = Integer.MAX_VALUE;
        this.f94714d = Integer.MIN_VALUE;
        this.f94712b = false;
        l((byte) 37);
    }

    public b(byte[] bArr, boolean z10) {
        this.f94711a = new BitSet();
        this.f94713c = Integer.MAX_VALUE;
        this.f94714d = Integer.MIN_VALUE;
        this.f94712b = z10;
        m(bArr);
    }

    private boolean f(byte b10) {
        return !n(b10) || (k(b10) && this.f94711a.get(b10));
    }

    private boolean g(byte[] bArr) {
        for (byte b10 : bArr) {
            if (b10 == 32) {
                return true;
            }
        }
        return false;
    }

    private byte[] h(byte[] bArr, int i10, boolean z10) {
        ByteBuffer allocate = ByteBuffer.allocate(i10);
        for (byte b10 : bArr) {
            if (z10 && f(b10)) {
                if (b10 < 0) {
                    b10 = (byte) (b10 + 256);
                }
                char b11 = g.b(b10 >> 4);
                char b12 = g.b(b10);
                allocate.put((byte) 37);
                allocate.put((byte) b11);
                b10 = (byte) b12;
            } else if (this.f94712b && b10 == 32) {
                b10 = c.f91086e1;
            }
            allocate.put(b10);
        }
        return allocate.array();
    }

    private int i(byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length) {
            i10 += bArr[i10] == 37 ? 3 : 1;
            i11++;
        }
        return i11;
    }

    private int j(byte[] bArr) {
        int length = bArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += f(bArr[i11]) ? 3 : 1;
        }
        return i10;
    }

    private boolean k(byte b10) {
        return b10 >= this.f94713c && b10 <= this.f94714d;
    }

    private void l(byte b10) {
        this.f94711a.set(b10);
        if (b10 < this.f94713c) {
            this.f94713c = b10;
        }
        if (b10 > this.f94714d) {
            this.f94714d = b10;
        }
    }

    private void m(byte[] bArr) {
        if (bArr != null) {
            for (byte l10 : bArr) {
                l(l10);
            }
        }
        l((byte) 37);
    }

    private boolean n(byte b10) {
        return b10 >= 0;
    }

    public byte[] a(byte[] bArr) throws DecoderException {
        if (bArr == null) {
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i(bArr));
        int i10 = 0;
        while (i10 < bArr.length) {
            byte b10 = bArr[i10];
            if (b10 == 37) {
                int i11 = i10 + 1;
                try {
                    int a10 = g.a(bArr[i11]);
                    i10 = i11 + 1;
                    allocate.put((byte) ((a10 << 4) + g.a(bArr[i10])));
                } catch (ArrayIndexOutOfBoundsException e10) {
                    throw new DecoderException("Invalid percent decoding: ", e10);
                }
            } else {
                if (this.f94712b && b10 == 43) {
                    b10 = 32;
                }
                allocate.put(b10);
            }
            i10++;
        }
        return allocate.array();
    }

    public Object d(Object obj) throws DecoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return a((byte[]) obj);
        }
        throw new DecoderException("Objects of type " + obj.getClass().getName() + " cannot be Percent decoded");
    }

    public byte[] e(byte[] bArr) throws EncoderException {
        if (bArr == null) {
            return null;
        }
        int j10 = j(bArr);
        boolean z10 = j10 != bArr.length;
        return (z10 || (this.f94712b && g(bArr))) ? h(bArr, j10, z10) : bArr;
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return e((byte[]) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be Percent encoded");
    }
}

package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class e0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f100645a;

    public static class a extends e0 {
        public a(byte[] bArr) {
            super(bArr);
            if (bArr.length != 10) {
                throw new IllegalArgumentException("hash id not 10 bytes");
            }
        }
    }

    public static class b extends e0 {
        public b(byte[] bArr) {
            super(bArr);
            if (bArr.length != 32) {
                throw new IllegalArgumentException("hash id not 32 bytes");
            }
        }
    }

    public static class c extends e0 {
        public c(byte[] bArr) {
            super(bArr);
            if (bArr.length != 3) {
                throw new IllegalArgumentException("hash id not 3 bytes");
            }
        }
    }

    public static class d extends e0 {
        public d(byte[] bArr) {
            super(bArr);
            if (bArr.length != 8) {
                throw new IllegalArgumentException("hash id not 8 bytes");
            }
        }
    }

    protected e0(byte[] bArr) {
        this.f100645a = org.bouncycastle.util.a.p(bArr);
    }

    public static e0 J(Object obj) {
        if (obj instanceof e0) {
            return (e0) obj;
        }
        byte[] b02 = z.Z(obj).b0();
        int length = b02.length;
        if (length == 3) {
            return new c(b02);
        }
        if (length == 8) {
            return new d(b02);
        }
        if (length == 10) {
            return new a(b02);
        }
        if (length == 32) {
            return new b(b02);
        }
        throw new IllegalStateException("hash id of unsupported length, length was: " + b02.length);
    }

    public c0 o() {
        return new f2(this.f100645a);
    }
}

package org.bouncycastle.asn1;

public class b2 extends q {
    public b2(byte[] bArr) {
        this(bArr, true);
    }

    b2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static b2 c0(Object obj) {
        if (obj == null || (obj instanceof b2)) {
            return (b2) obj;
        }
        if (obj instanceof q) {
            return new b2(((q) obj).f96908a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (b2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static b2 d0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof b2)) ? c0(m02) : new b2(z.Z(m02).b0());
    }
}

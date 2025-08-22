package org.bouncycastle.asn1;

public class t1 extends c {
    public t1(String str) {
        super(str);
    }

    t1(byte[] bArr) {
        super(bArr);
    }

    t1(char[] cArr) {
        super(cArr);
    }

    public static t1 c0(Object obj) {
        if (obj == null || (obj instanceof t1)) {
            return (t1) obj;
        }
        if (obj instanceof c) {
            return new t1(((c) obj).f95492a);
        }
        if (obj instanceof byte[]) {
            try {
                return (t1) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static t1 d0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof t1)) ? c0(m02) : new t1(z.Z(m02).b0());
    }
}

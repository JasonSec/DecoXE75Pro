package org.bouncycastle.asn1;

public class y1 extends n {
    public y1(String str) {
        super(str);
    }

    y1(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static y1 c0(Object obj) {
        if (obj == null || (obj instanceof y1)) {
            return (y1) obj;
        }
        if (obj instanceof n) {
            return new y1(((n) obj).f96562a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (y1) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static y1 d0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof y1)) ? c0(m02) : new y1(z.Z(m02).b0(), true);
    }
}

package org.bouncycastle.asn1;

public class i2 extends d0 {
    public i2(String str) {
        this(str, false);
    }

    public i2(String str, boolean z10) {
        super(str, z10);
    }

    i2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static i2 d0(Object obj) {
        if (obj == null || (obj instanceof i2)) {
            return (i2) obj;
        }
        if (obj instanceof d0) {
            return new i2(((d0) obj).f96087a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (i2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static i2 e0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof i2)) ? d0(m02) : new i2(z.Z(m02).b0(), true);
    }
}

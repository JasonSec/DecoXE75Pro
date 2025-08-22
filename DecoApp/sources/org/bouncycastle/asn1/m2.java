package org.bouncycastle.asn1;

public class m2 extends l0 {
    public m2(String str) {
        super(str);
    }

    public m2(byte[] bArr) {
        this(bArr, true);
    }

    m2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static m2 c0(Object obj) {
        if (obj == null || (obj instanceof m2)) {
            return (m2) obj;
        }
        if (obj instanceof l0) {
            return new m2(((l0) obj).f96510a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (m2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static m2 d0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof m2)) ? c0(m02) : new m2(z.Z(m02).b0(), true);
    }
}

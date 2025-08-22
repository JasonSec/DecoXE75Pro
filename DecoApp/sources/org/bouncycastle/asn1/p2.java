package org.bouncycastle.asn1;

public class p2 extends r0 {
    public p2(String str) {
        super(str);
    }

    p2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static p2 b0(Object obj) {
        if (obj == null || (obj instanceof p2)) {
            return (p2) obj;
        }
        if (obj instanceof r0) {
            return new p2(((r0) obj).f96920a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (p2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static p2 c0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof p2)) ? b0(m02) : new p2(z.Z(m02).b0(), true);
    }
}

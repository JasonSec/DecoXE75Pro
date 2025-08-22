package org.bouncycastle.asn1;

public class s2 extends x0 {
    public s2(String str) {
        super(str);
    }

    s2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static s2 c0(Object obj) {
        if (obj == null || (obj instanceof s2)) {
            return (s2) obj;
        }
        if (obj instanceof x0) {
            return new s2(((x0) obj).f97135a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (s2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static s2 d0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof s2)) ? c0(m02) : new s2(z.Z(m02).b0(), true);
    }
}

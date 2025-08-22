package org.bouncycastle.asn1;

public class c2 extends r {
    public c2(String str) {
        this(str, false);
    }

    public c2(String str, boolean z10) {
        super(str, z10);
    }

    c2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static c2 d0(Object obj) {
        if (obj == null || (obj instanceof c2)) {
            return (c2) obj;
        }
        if (obj instanceof r) {
            return new c2(((r) obj).f96918a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (c2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static c2 e0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof c2)) ? d0(m02) : new c2(z.Z(m02).b0(), true);
    }
}

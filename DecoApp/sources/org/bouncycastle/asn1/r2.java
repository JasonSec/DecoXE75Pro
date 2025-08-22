package org.bouncycastle.asn1;

public class r2 extends w0 {
    public r2(byte[] bArr) {
        this(bArr, true);
    }

    r2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static r2 c0(Object obj) {
        if (obj == null || (obj instanceof r2)) {
            return (r2) obj;
        }
        if (obj instanceof w0) {
            return new r2(((w0) obj).f97130a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (r2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static r2 d0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof r2)) ? c0(m02) : new r2(z.Z(m02).b0());
    }
}

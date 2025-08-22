package org.bouncycastle.asn1;

public class q2 extends s0 {
    public q2(byte[] bArr) {
        this(bArr, true);
    }

    q2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static q2 e0(Object obj) {
        if (obj == null || (obj instanceof q2)) {
            return (q2) obj;
        }
        if (obj instanceof s0) {
            return new q2(((s0) obj).f96929a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (q2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static q2 f0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof q2)) ? e0(m02) : new q2(z.Z(m02).b0(), true);
    }
}

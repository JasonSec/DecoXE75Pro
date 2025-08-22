package org.bouncycastle.asn1;

public class e2 extends v {
    public e2(String str) {
        this(str, false);
    }

    public e2(String str, boolean z10) {
        super(str, z10);
    }

    e2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static e2 e0(Object obj) {
        if (obj == null || (obj instanceof e2)) {
            return (e2) obj;
        }
        if (obj instanceof v) {
            return new e2(((v) obj).f97126a, false);
        }
        if (obj instanceof byte[]) {
            try {
                return (e2) c0.V((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static e2 f0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof e2)) ? e0(m02) : new e2(z.Z(m02).b0(), true);
    }
}

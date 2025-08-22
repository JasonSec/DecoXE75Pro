package org.bouncycastle.cms;

import org.bouncycastle.util.a;

public class z0 extends v1 {

    /* renamed from: f  reason: collision with root package name */
    private byte[] f22239f;

    public z0(byte[] bArr) {
        super(1);
        this.f22239f = bArr;
    }

    public byte[] b() {
        return a.p(this.f22239f);
    }

    public Object clone() {
        return new z0(this.f22239f);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z0)) {
            return false;
        }
        return a.g(this.f22239f, ((z0) obj).f22239f);
    }

    public boolean h8(Object obj) {
        if (obj instanceof byte[]) {
            return a.g(this.f22239f, (byte[]) obj);
        }
        if (obj instanceof b1) {
            return ((b1) obj).j().equals(this);
        }
        return false;
    }

    public int hashCode() {
        return a.s0(this.f22239f);
    }
}

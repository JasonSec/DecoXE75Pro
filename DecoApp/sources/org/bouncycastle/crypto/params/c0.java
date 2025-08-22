package org.bouncycastle.crypto.params;

import org.bouncycastle.util.a;

public class c0 {

    /* renamed from: a  reason: collision with root package name */
    private int f50979a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50980b;

    /* renamed from: c  reason: collision with root package name */
    private int f50981c;

    public c0(byte[] bArr, int i10) {
        this(bArr, i10, -1);
    }

    public c0(byte[] bArr, int i10, int i11) {
        this.f50980b = a.p(bArr);
        this.f50981c = i10;
        this.f50979a = i11;
    }

    public int a() {
        return this.f50981c;
    }

    public byte[] b() {
        return a.p(this.f50980b);
    }

    public int c() {
        return this.f50979a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (c0Var.f50981c != this.f50981c) {
            return false;
        }
        return a.g(this.f50980b, c0Var.f50980b);
    }

    public int hashCode() {
        return this.f50981c ^ a.s0(this.f50980b);
    }
}

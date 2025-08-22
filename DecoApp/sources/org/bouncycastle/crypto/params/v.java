package org.bouncycastle.crypto.params;

import org.bouncycastle.util.a;

public class v {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51161a;

    /* renamed from: b  reason: collision with root package name */
    private int f51162b;

    public v(byte[] bArr, int i10) {
        this.f51161a = a.p(bArr);
        this.f51162b = i10;
    }

    public int a() {
        return this.f51162b;
    }

    public byte[] b() {
        return a.p(this.f51161a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (vVar.f51162b != this.f51162b) {
            return false;
        }
        return a.g(this.f51161a, vVar.f51161a);
    }

    public int hashCode() {
        return this.f51162b ^ a.s0(this.f51161a);
    }
}

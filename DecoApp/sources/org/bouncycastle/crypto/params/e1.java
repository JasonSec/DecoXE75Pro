package org.bouncycastle.crypto.params;

public class e1 {

    /* renamed from: a  reason: collision with root package name */
    private int f50995a;

    /* renamed from: b  reason: collision with root package name */
    private int f50996b;

    /* renamed from: c  reason: collision with root package name */
    private long f50997c;

    /* renamed from: d  reason: collision with root package name */
    private long f50998d;

    public e1(int i10, int i11) {
        this.f50995a = i10;
        this.f50996b = i11;
    }

    public e1(long j10, long j11) {
        this.f50997c = j10;
        this.f50998d = j11;
    }

    public int a() {
        return this.f50996b;
    }

    public long b() {
        return this.f50998d;
    }

    public int c() {
        return this.f50995a;
    }

    public long d() {
        return this.f50997c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return e1Var.f50996b == this.f50996b && e1Var.f50995a == this.f50995a && e1Var.f50998d == this.f50998d && e1Var.f50997c == this.f50997c;
    }

    public int hashCode() {
        int i10 = this.f50995a ^ this.f50996b;
        long j10 = this.f50997c;
        int i11 = (i10 ^ ((int) j10)) ^ ((int) (j10 >> 32));
        long j11 = this.f50998d;
        return (i11 ^ ((int) j11)) ^ ((int) (j11 >> 32));
    }
}

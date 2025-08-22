package jcifs.internal.dfs;

import java.util.Arrays;
import tl.i;
import wl.a;

public class d implements i {

    /* renamed from: j0  reason: collision with root package name */
    private int f91038j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f91039k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f91040l0;

    /* renamed from: m0  reason: collision with root package name */
    private e[] f91041m0;

    public final int a() {
        return this.f91039k0;
    }

    public final int d() {
        return this.f91038j0;
    }

    public int f(byte[] bArr, int i10, int i11) {
        this.f91038j0 = a.a(bArr, i10) / 2;
        int i12 = i10 + 2;
        this.f91039k0 = a.a(bArr, i12);
        int i13 = i12 + 2;
        this.f91040l0 = a.a(bArr, i13);
        int i14 = i13 + 4;
        this.f91041m0 = new e[this.f91039k0];
        for (int i15 = 0; i15 < this.f91039k0; i15++) {
            this.f91041m0[i15] = new e();
            i14 += this.f91041m0[i15].f(bArr, i14, i11);
        }
        return i14 - i10;
    }

    public final e[] g() {
        return this.f91041m0;
    }

    public final int h() {
        return this.f91040l0;
    }

    public String toString() {
        return "pathConsumed=" + this.f91038j0 + ",numReferrals=" + this.f91039k0 + ",flags=" + this.f91040l0 + ",referrals=" + Arrays.toString(this.f91041m0);
    }
}

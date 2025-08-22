package jcifs.internal.smb1.trans.nt;

import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;

public abstract class g extends a {

    /* renamed from: o2  reason: collision with root package name */
    private static final int f91237o2 = 69;

    /* renamed from: p2  reason: collision with root package name */
    private static final int f91238p2 = 51;

    /* renamed from: q2  reason: collision with root package name */
    public static final int f91239q2 = 6;

    /* renamed from: r2  reason: collision with root package name */
    public static final int f91240r2 = 4;

    /* renamed from: n2  reason: collision with root package name */
    private final int f91241n2;

    protected g(tl.g gVar, int i10) {
        super(gVar, c.f91097p1, (byte) 0);
        this.f91241n2 = i10;
        this.A1 = 69;
        this.B1 = 51;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        int i11;
        int i12;
        if (c0() != -95) {
            i11 = i10 + 1;
            bArr[i10] = this.M1;
        } else {
            i11 = i10 + 1;
            bArr[i10] = 0;
        }
        int i13 = i11 + 1;
        bArr[i11] = 0;
        int i14 = i13 + 1;
        bArr[i13] = 0;
        wl.a.g((long) this.I1, bArr, i14);
        int i15 = i14 + 4;
        wl.a.g((long) this.J1, bArr, i15);
        int i16 = i15 + 4;
        if (c0() != -95) {
            wl.a.g((long) this.K1, bArr, i16);
            int i17 = i16 + 4;
            wl.a.g((long) this.L1, bArr, i17);
            i16 = i17 + 4;
        }
        wl.a.g((long) this.C1, bArr, i16);
        int i18 = i16 + 4;
        wl.a.g((long) (this.C1 == 0 ? 0 : this.D1), bArr, i18);
        int i19 = i18 + 4;
        if (c0() == -95) {
            wl.a.g((long) this.E1, bArr, i19);
            i19 += 4;
        }
        wl.a.g((long) this.F1, bArr, i19);
        int i20 = i19 + 4;
        wl.a.g((long) (this.F1 == 0 ? 0 : this.G1), bArr, i20);
        int i21 = i20 + 4;
        if (c0() == -95) {
            wl.a.g((long) this.H1, bArr, i21);
            int i22 = i21 + 4;
            i12 = i22 + 1;
            bArr[i22] = 0;
        } else {
            int i23 = i21 + 1;
            bArr[i21] = (byte) this.O1;
            wl.a.f((long) this.f91241n2, bArr, i23);
            int i24 = i23 + 2;
            i12 = i24 + t1(bArr, i24);
        }
        return i12 - i10;
    }

    public ul.c r0() {
        return new f(w0(), (int) h());
    }
}

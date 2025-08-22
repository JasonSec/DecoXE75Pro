package jcifs.internal.smb1.com;

import jcifs.internal.smb1.a;
import jcifs.util.e;
import tl.d;
import ul.f;

public class k extends a implements f<l> {
    static final int L1 = 0;
    static final int M1 = 1;
    static final int N1 = 2;
    static final int O1 = 3;
    static final int P1 = 4;
    static final int Q1 = 5;
    static final int R1 = 2;
    static final int S1 = 4;
    static final int T1 = 16;
    static final int U1 = 32;
    static final int V1 = 1;
    static final int W1 = 2;
    private int A1;
    private int B1;
    private int C1;
    private int D1;
    private int E1;
    private int F1;
    private long G1;
    private byte H1;
    private int I1;
    private int J1;
    private int K1;

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k(tl.g r2, java.lang.String r3, int r4, int r5, int r6, int r7, int r8, jcifs.internal.smb1.c r9) {
        /*
            r1 = this;
            r0 = -94
            r1.<init>(r2, r0, r3, r9)
            r2 = r5 | 137(0x89, float:1.92E-43)
            r1.K1 = r2
            r1.B1 = r7
            r1.C1 = r6
            r2 = r4 & 64
            r3 = 2
            r5 = 3
            r6 = 16
            r7 = 64
            if (r2 != r7) goto L_0x001f
            r2 = r4 & 16
            if (r2 != r6) goto L_0x001d
            r2 = 5
            goto L_0x002f
        L_0x001d:
            r2 = 4
            goto L_0x002f
        L_0x001f:
            r2 = r4 & 16
            if (r2 != r6) goto L_0x002e
            r2 = 32
            r4 = r4 & r2
            if (r4 != r2) goto L_0x002b
            r1.D1 = r3
            goto L_0x0031
        L_0x002b:
            r1.D1 = r5
            goto L_0x0031
        L_0x002e:
            r2 = 1
        L_0x002f:
            r1.D1 = r2
        L_0x0031:
            r2 = r8 & 1
            if (r2 != 0) goto L_0x003a
            r2 = r8 | 64
            r1.E1 = r2
            goto L_0x003c
        L_0x003a:
            r1.E1 = r8
        L_0x003c:
            r1.F1 = r3
            r1.H1 = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb1.com.k.<init>(tl.g, java.lang.String, int, int, int, int, int, jcifs.internal.smb1.c):void");
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        int d12 = d1(this.C0, bArr, i10);
        wl.a.f((long) (J0() ? this.C0.length() * 2 : d12), bArr, this.I1);
        return d12;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        bArr[i10] = 0;
        this.I1 = i11;
        int i12 = i11 + 2;
        wl.a.g((long) this.J1, bArr, i12);
        int i13 = i12 + 4;
        wl.a.g((long) this.A1, bArr, i13);
        int i14 = i13 + 4;
        wl.a.g((long) this.K1, bArr, i14);
        int i15 = i14 + 4;
        wl.a.h(this.G1, bArr, i15);
        int i16 = i15 + 8;
        wl.a.g((long) this.B1, bArr, i16);
        int i17 = i16 + 4;
        wl.a.g((long) this.C1, bArr, i17);
        int i18 = i17 + 4;
        wl.a.g((long) this.D1, bArr, i18);
        int i19 = i18 + 4;
        wl.a.g((long) this.E1, bArr, i19);
        int i20 = i19 + 4;
        wl.a.g((long) this.F1, bArr, i20);
        int i21 = i20 + 4;
        bArr[i21] = this.H1;
        return (i21 + 1) - i10;
    }

    public final void k1(int i10) {
        this.J1 = i10 | this.J1;
    }

    /* renamed from: l1 */
    public final l f() {
        return (l) super.f();
    }

    /* renamed from: m1 */
    public l i0(d dVar) {
        l lVar = new l(dVar.b());
        K(lVar);
        return lVar;
    }

    public String toString() {
        return new String("SmbComNTCreateAndX[" + super.toString() + ",flags=0x" + e.c(this.J1, 2) + ",rootDirectoryFid=" + this.A1 + ",desiredAccess=0x" + e.c(this.K1, 4) + ",allocationSize=" + this.G1 + ",extFileAttributes=0x" + e.c(this.B1, 4) + ",shareAccess=0x" + e.c(this.C1, 4) + ",createDisposition=0x" + e.c(this.D1, 4) + ",createOptions=0x" + e.c(this.E1, 8) + ",impersonationLevel=0x" + e.c(this.F1, 4) + ",securityFlags=0x" + e.c(this.H1, 2) + ",name=" + this.C0 + "]");
    }
}

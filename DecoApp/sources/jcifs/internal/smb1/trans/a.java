package jcifs.internal.smb1.trans;

import java.util.Enumeration;
import jcifs.internal.smb1.c;
import jcifs.util.e;
import tl.g;

public abstract class a extends c implements Enumeration<a> {
    private static final int T1 = 61;
    private static final int U1 = 51;
    static final int V1 = 1;
    static final int W1 = 2;
    static final int X1 = 2;
    static final int Y1 = 65535;
    public static final byte Z1 = 1;

    /* renamed from: a2  reason: collision with root package name */
    public static final byte f91191a2 = 2;

    /* renamed from: b2  reason: collision with root package name */
    public static final byte f91192b2 = 3;

    /* renamed from: c2  reason: collision with root package name */
    public static final byte f91193c2 = 5;

    /* renamed from: d2  reason: collision with root package name */
    public static final byte f91194d2 = 16;

    /* renamed from: e2  reason: collision with root package name */
    public static final byte f91195e2 = 7;

    /* renamed from: f2  reason: collision with root package name */
    public static final byte f91196f2 = 8;

    /* renamed from: g2  reason: collision with root package name */
    public static final byte f91197g2 = 0;

    /* renamed from: h2  reason: collision with root package name */
    public static final byte f91198h2 = 104;

    /* renamed from: i2  reason: collision with root package name */
    public static final byte f91199i2 = -41;

    /* renamed from: j2  reason: collision with root package name */
    public static final byte f91200j2 = 35;

    /* renamed from: k2  reason: collision with root package name */
    public static final byte f91201k2 = 83;

    /* renamed from: l2  reason: collision with root package name */
    public static final byte f91202l2 = 84;

    /* renamed from: m2  reason: collision with root package name */
    public static final byte f91203m2 = 38;
    protected int A1;
    protected int B1;
    protected int C1;
    protected int D1;
    protected int E1;
    protected int F1;
    protected int G1;
    protected int H1;
    protected int I1;
    protected int J1;
    protected int K1;
    protected int L1;
    protected byte M1;
    protected int N1 = 0;
    protected int O1 = 1;
    private byte P1;
    protected String Q1 = "";
    protected int R1;
    private byte[] S1;

    /* renamed from: t1  reason: collision with root package name */
    private int f91204t1 = 0;

    /* renamed from: u1  reason: collision with root package name */
    private int f91205u1 = 0;

    /* renamed from: v1  reason: collision with root package name */
    private int f91206v1 = 0;

    /* renamed from: w1  reason: collision with root package name */
    private boolean f91207w1 = true;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f91208x1 = true;

    /* renamed from: y1  reason: collision with root package name */
    private int f91209y1;

    /* renamed from: z1  reason: collision with root package name */
    private int f91210z1;

    protected a(g gVar, byte b10, byte b11) {
        super(gVar, b10);
        this.P1 = b11;
        this.L1 = gVar.n() - 512;
        this.K1 = 1024;
        this.A1 = 61;
        this.B1 = 51;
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
        int i11 = this.f91205u1;
        int d12 = (c0() != 37 || I0()) ? i10 : d1(this.Q1, bArr, i10) + i10;
        if (this.C1 > 0) {
            while (true) {
                int i12 = i11 - 1;
                if (i11 <= 0) {
                    break;
                }
                bArr[d12] = 0;
                d12++;
                i11 = i12;
            }
            System.arraycopy(this.S1, this.f91209y1, bArr, d12, this.C1);
            d12 += this.C1;
        }
        if (this.F1 > 0) {
            int i13 = this.f91206v1;
            while (true) {
                int i14 = i13 - 1;
                if (i13 <= 0) {
                    break;
                }
                bArr[d12] = 0;
                d12++;
                i13 = i14;
            }
            System.arraycopy(this.S1, this.f91210z1, bArr, d12, this.F1);
            int i15 = this.f91210z1;
            int i16 = this.F1;
            this.f91210z1 = i15 + i16;
            d12 += i16;
        }
        return d12 - i10;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        int i11;
        wl.a.f((long) this.I1, bArr, i10);
        int i12 = i10 + 2;
        wl.a.f((long) this.J1, bArr, i12);
        int i13 = i12 + 2;
        if (c0() != 38) {
            wl.a.f((long) this.K1, bArr, i13);
            int i14 = i13 + 2;
            wl.a.f((long) this.L1, bArr, i14);
            int i15 = i14 + 2;
            int i16 = i15 + 1;
            bArr[i15] = this.M1;
            int i17 = i16 + 1;
            bArr[i16] = 0;
            wl.a.f((long) this.f91204t1, bArr, i17);
            int i18 = i17 + 2;
            wl.a.g((long) this.N1, bArr, i18);
            int i19 = i18 + 4;
            int i20 = i19 + 1;
            bArr[i19] = 0;
            i13 = i20 + 1;
            bArr[i20] = 0;
        }
        wl.a.f((long) this.C1, bArr, i13);
        int i21 = i13 + 2;
        wl.a.f((long) this.D1, bArr, i21);
        int i22 = i21 + 2;
        if (c0() == 38) {
            wl.a.f((long) this.E1, bArr, i22);
            i22 += 2;
        }
        wl.a.f((long) this.F1, bArr, i22);
        int i23 = i22 + 2;
        wl.a.f((long) (this.F1 == 0 ? 0 : this.G1), bArr, i23);
        int i24 = i23 + 2;
        if (c0() == 38) {
            wl.a.f((long) this.H1, bArr, i24);
            i11 = i24 + 2;
        } else {
            int i25 = i24 + 1;
            bArr[i24] = (byte) this.O1;
            int i26 = i25 + 1;
            bArr[i25] = 0;
            i11 = i26 + t1(bArr, i26);
        }
        return i11 - i10;
    }

    public int f1() {
        return 2;
    }

    public final byte g1() {
        return this.P1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0081  */
    /* renamed from: h1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.internal.smb1.trans.a nextElement() {
        /*
            r5 = this;
            boolean r0 = r5.f91208x1
            r1 = -96
            r2 = 0
            if (r0 == 0) goto L_0x009b
            r5.f91208x1 = r2
            int r0 = r5.A1
            int r3 = r5.O1
            int r3 = r3 * 2
            int r0 = r0 + r3
            int r0 = r0 + 2
            r5.D1 = r0
            int r0 = r5.c0()
            if (r0 == r1) goto L_0x0032
            int r0 = r5.c0()
            r1 = 37
            if (r0 != r1) goto L_0x003e
            boolean r0 = r5.I0()
            if (r0 != 0) goto L_0x003e
            int r0 = r5.D1
            java.lang.String r1 = r5.Q1
            int r1 = r5.Z0(r1, r0)
            int r0 = r0 + r1
            goto L_0x003c
        L_0x0032:
            int r0 = r5.c0()
            if (r0 != r1) goto L_0x003e
            int r0 = r5.D1
            int r0 = r0 + 2
        L_0x003c:
            r5.D1 = r0
        L_0x003e:
            int r0 = r5.D1
            int r1 = r5.f1()
            int r0 = r0 % r1
            r5.f91205u1 = r0
            if (r0 != 0) goto L_0x004b
            r0 = r2
            goto L_0x0052
        L_0x004b:
            int r0 = r5.f1()
            int r1 = r5.f91205u1
            int r0 = r0 - r1
        L_0x0052:
            r5.f91205u1 = r0
            int r1 = r5.D1
            int r1 = r1 + r0
            r5.D1 = r1
            byte[] r0 = r5.S1
            int r1 = r5.f91209y1
            int r0 = r5.s1(r0, r1)
            r5.I1 = r0
            r5.f91210z1 = r0
            int r1 = r5.R1
            int r3 = r5.D1
            int r1 = r1 - r3
            int r0 = java.lang.Math.min(r0, r1)
            r5.C1 = r0
            int r1 = r1 - r0
            int r3 = r5.D1
            int r3 = r3 + r0
            r5.G1 = r3
            int r0 = r5.f1()
            int r3 = r3 % r0
            r5.f91206v1 = r3
            if (r3 != 0) goto L_0x0081
            r0 = r2
            goto L_0x0088
        L_0x0081:
            int r0 = r5.f1()
            int r3 = r5.f91206v1
            int r0 = r0 - r3
        L_0x0088:
            r5.f91206v1 = r0
            int r3 = r5.G1
            int r3 = r3 + r0
            r5.G1 = r3
            byte[] r0 = r5.S1
            int r3 = r5.f91210z1
            int r0 = r5.r1(r0, r3)
            r5.J1 = r0
            goto L_0x010f
        L_0x009b:
            int r0 = r5.c0()
            if (r0 == r1) goto L_0x00a4
            r0 = 38
            goto L_0x00a6
        L_0x00a4:
            r0 = -95
        L_0x00a6:
            r5.l0(r0)
            r0 = 51
            r5.D1 = r0
            int r1 = r5.I1
            int r3 = r5.E1
            int r1 = r1 - r3
            if (r1 <= 0) goto L_0x00cd
            int r1 = r5.f1()
            int r0 = r0 % r1
            r5.f91205u1 = r0
            if (r0 != 0) goto L_0x00bf
            r0 = r2
            goto L_0x00c6
        L_0x00bf:
            int r0 = r5.f1()
            int r1 = r5.f91205u1
            int r0 = r0 - r1
        L_0x00c6:
            r5.f91205u1 = r0
            int r1 = r5.D1
            int r1 = r1 + r0
            r5.D1 = r1
        L_0x00cd:
            int r0 = r5.E1
            int r1 = r5.C1
            int r0 = r0 + r1
            r5.E1 = r0
            int r1 = r5.R1
            int r3 = r5.D1
            int r1 = r1 - r3
            int r3 = r5.f91205u1
            int r1 = r1 - r3
            int r3 = r5.I1
            int r3 = r3 - r0
            int r0 = java.lang.Math.min(r3, r1)
            r5.C1 = r0
            int r1 = r1 - r0
            int r3 = r5.D1
            int r3 = r3 + r0
            r5.G1 = r3
            int r0 = r5.f1()
            int r3 = r3 % r0
            r5.f91206v1 = r3
            if (r3 != 0) goto L_0x00f6
            r0 = r2
            goto L_0x00fd
        L_0x00f6:
            int r0 = r5.f1()
            int r3 = r5.f91206v1
            int r0 = r0 - r3
        L_0x00fd:
            r5.f91206v1 = r0
            int r3 = r5.G1
            int r3 = r3 + r0
            r5.G1 = r3
            int r3 = r5.H1
            int r4 = r5.F1
            int r3 = r3 + r4
            r5.H1 = r3
            int r1 = r1 - r0
            int r0 = r5.J1
            int r0 = r0 - r3
        L_0x010f:
            int r0 = java.lang.Math.min(r0, r1)
            r5.F1 = r0
            int r0 = r5.E1
            int r1 = r5.C1
            int r0 = r0 + r1
            int r1 = r5.I1
            if (r0 < r1) goto L_0x0129
            int r0 = r5.H1
            int r1 = r5.F1
            int r0 = r0 + r1
            int r1 = r5.J1
            if (r0 < r1) goto L_0x0129
            r5.f91207w1 = r2
        L_0x0129:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb1.trans.a.nextElement():jcifs.internal.smb1.trans.a");
    }

    public boolean hasMoreElements() {
        return this.f91207w1;
    }

    /* access modifiers changed from: protected */
    public abstract int i1(byte[] bArr, int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract int j1(byte[] bArr, int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract int k1(byte[] bArr, int i10, int i11);

    public byte[] l1() {
        byte[] bArr = this.S1;
        this.S1 = null;
        return bArr;
    }

    /* access modifiers changed from: protected */
    public void m1(int i10, String str) {
        reset();
    }

    public void n1(byte[] bArr) {
        this.S1 = bArr;
    }

    public final void o1(int i10) {
        this.R1 = i10;
    }

    public final void p1(int i10) {
        this.L1 = i10;
    }

    public final void q1(byte b10) {
        this.P1 = b10;
    }

    /* access modifiers changed from: protected */
    public abstract int r1(byte[] bArr, int i10);

    public void reset() {
        super.reset();
        this.f91207w1 = true;
        this.f91208x1 = true;
    }

    /* access modifiers changed from: protected */
    public abstract int s1(byte[] bArr, int i10);

    /* access modifiers changed from: protected */
    public abstract int t1(byte[] bArr, int i10);

    public String toString() {
        return new String(super.toString() + ",totalParameterCount=" + this.I1 + ",totalDataCount=" + this.J1 + ",maxParameterCount=" + this.K1 + ",maxDataCount=" + this.L1 + ",maxSetupCount=" + this.M1 + ",flags=0x" + e.c(this.f91204t1, 2) + ",timeout=" + this.N1 + ",parameterCount=" + this.C1 + ",parameterOffset=" + this.D1 + ",parameterDisplacement=" + this.E1 + ",dataCount=" + this.F1 + ",dataOffset=" + this.G1 + ",dataDisplacement=" + this.H1 + ",setupCount=" + this.O1 + ",pad=" + this.f91205u1 + ",pad1=" + this.f91206v1);
    }
}

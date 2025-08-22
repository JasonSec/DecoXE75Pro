package jcifs.internal.smb2.ioctl;

import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import jcifs.internal.smb2.f;
import tl.d;
import tl.g;
import tl.m;

public class a extends c<b> implements jcifs.internal.smb2.a {
    public static final int A1 = 1311188;
    public static final int B1 = 1311228;
    public static final int C1 = 589988;
    public static final int D1 = 393648;
    public static final int E1 = 623112;
    public static final int F1 = 1311236;
    public static final int G1 = 1;

    /* renamed from: r1  reason: collision with root package name */
    public static final int f91456r1 = 393620;

    /* renamed from: s1  reason: collision with root package name */
    public static final int f91457s1 = 1130508;

    /* renamed from: t1  reason: collision with root package name */
    public static final int f91458t1 = 1114136;

    /* renamed from: u1  reason: collision with root package name */
    public static final int f91459u1 = 1163287;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f91460v1 = 1327346;

    /* renamed from: w1  reason: collision with root package name */
    public static final int f91461w1 = 1327204;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f91462x1 = 1310840;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f91463y1 = 1327547;

    /* renamed from: z1  reason: collision with root package name */
    public static final int f91464z1 = 1343730;

    /* renamed from: j1  reason: collision with root package name */
    private byte[] f91465j1;

    /* renamed from: k1  reason: collision with root package name */
    private final int f91466k1;

    /* renamed from: l1  reason: collision with root package name */
    private final byte[] f91467l1;

    /* renamed from: m1  reason: collision with root package name */
    private int f91468m1;

    /* renamed from: n1  reason: collision with root package name */
    private int f91469n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f91470o1;

    /* renamed from: p1  reason: collision with root package name */
    private m f91471p1;

    /* renamed from: q1  reason: collision with root package name */
    private m f91472q1;

    public a(g gVar, int i10) {
        this(gVar, i10, f.f91383u);
    }

    public a(g gVar, int i10, byte[] bArr) {
        super(gVar, 11);
        this.f91466k1 = i10;
        this.f91465j1 = bArr;
        this.f91468m1 = gVar.n() & -8;
        this.f91467l1 = null;
    }

    public a(g gVar, int i10, byte[] bArr, byte[] bArr2) {
        super(gVar, 11);
        this.f91466k1 = i10;
        this.f91465j1 = bArr;
        this.f91467l1 = bArr2;
        this.f91468m1 = bArr2.length;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(57, bArr, i10);
        int i11 = i10 + 4;
        wl.a.g((long) this.f91466k1, bArr, i11);
        int i12 = i11 + 4;
        System.arraycopy(this.f91465j1, 0, bArr, i12, 16);
        int i13 = i12 + 16;
        int i14 = i13 + 4;
        int i15 = i14 + 4;
        wl.a.g((long) this.f91469n1, bArr, i15);
        int i16 = i15 + 4;
        int i17 = i16 + 4;
        int i18 = i17 + 4;
        wl.a.g((long) this.f91468m1, bArr, i18);
        int i19 = i18 + 4;
        wl.a.g((long) this.f91470o1, bArr, i19);
        int i20 = i19 + 4 + 4;
        if (this.f91471p1 != null) {
            wl.a.g((long) (i20 - H0()), bArr, i13);
            int p10 = this.f91471p1.p(bArr, i20);
            wl.a.g((long) p10, bArr, i14);
            i20 += p10;
        } else {
            wl.a.g(0, bArr, i13);
            wl.a.g(0, bArr, i14);
        }
        if (this.f91472q1 != null) {
            wl.a.g((long) (i20 - H0()), bArr, i16);
            int p11 = this.f91472q1.p(bArr, i20);
            wl.a.g((long) p11, bArr, i17);
            i20 += p11;
        } else {
            wl.a.g(0, bArr, i16);
            wl.a.g(0, bArr, i17);
        }
        return i20 - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public b f1(d dVar, c<b> cVar) {
        return new b(dVar.b(), this.f91467l1, this.f91466k1);
    }

    public void m1(int i10) {
        this.f91470o1 = i10;
    }

    public void n1(m mVar) {
        this.f91471p1 = mVar;
    }

    public void o1(int i10) {
        this.f91469n1 = i10;
    }

    public void p1(int i10) {
        this.f91468m1 = i10;
    }

    public void q1(m mVar) {
        this.f91472q1 = mVar;
    }

    public int size() {
        m mVar = this.f91471p1;
        int i10 = 0;
        if (mVar != null) {
            i10 = 0 + mVar.size();
        }
        m mVar2 = this.f91472q1;
        if (mVar2 != null) {
            i10 += mVar2.size();
        }
        return b.b1(120 + i10);
    }

    public void y(byte[] bArr) {
        this.f91465j1 = bArr;
    }
}

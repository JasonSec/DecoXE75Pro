package jcifs.internal.smb2.io;

import jcifs.internal.smb2.a;
import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import tl.d;
import tl.g;

public class e extends c<f> implements a {

    /* renamed from: r1  reason: collision with root package name */
    public static final int f91445r1 = 112;

    /* renamed from: j1  reason: collision with root package name */
    private byte[] f91446j1;

    /* renamed from: k1  reason: collision with root package name */
    private int f91447k1;

    /* renamed from: l1  reason: collision with root package name */
    private int f91448l1;

    /* renamed from: m1  reason: collision with root package name */
    private byte[] f91449m1;

    /* renamed from: n1  reason: collision with root package name */
    private long f91450n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f91451o1;

    /* renamed from: p1  reason: collision with root package name */
    private int f91452p1;

    /* renamed from: q1  reason: collision with root package name */
    private int f91453q1;

    public e(g gVar, byte[] bArr) {
        super(gVar, 9);
        this.f91449m1 = bArr;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(49, bArr, i10);
        int i11 = i10 + 4;
        wl.a.g((long) this.f91448l1, bArr, i11);
        int i12 = i11 + 4;
        wl.a.h(this.f91450n1, bArr, i12);
        int i13 = i12 + 8;
        System.arraycopy(this.f91449m1, 0, bArr, i13, 16);
        int i14 = i13 + 16;
        wl.a.g((long) this.f91451o1, bArr, i14);
        int i15 = i14 + 4;
        wl.a.g((long) this.f91452p1, bArr, i15);
        int i16 = i15 + 4;
        wl.a.f(0, bArr, i16);
        wl.a.f(0, bArr, i16 + 2);
        int i17 = i16 + 4;
        wl.a.g((long) this.f91453q1, bArr, i17);
        int i18 = i17 + 4;
        wl.a.f((long) (i18 - H0()), bArr, i10 + 2);
        int i19 = this.f91448l1;
        if (i18 + i19 <= bArr.length) {
            System.arraycopy(this.f91446j1, this.f91447k1, bArr, i18, i19);
            return (i18 + this.f91448l1) - i10;
        }
        throw new IllegalArgumentException(String.format("Data exceeds buffer size ( remain buffer: %d data length: %d)", new Object[]{Integer.valueOf(bArr.length - i18), Integer.valueOf(this.f91448l1)}));
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public f f1(d dVar, c<f> cVar) {
        return new f(dVar.b());
    }

    public void m1(byte[] bArr, int i10, int i11) {
        this.f91446j1 = bArr;
        this.f91447k1 = i10;
        this.f91448l1 = i11;
    }

    public void n1(long j10) {
        this.f91450n1 = j10;
    }

    public void o1(int i10) {
        this.f91452p1 = i10;
    }

    public void p1(int i10) {
        this.f91453q1 = i10;
    }

    public int size() {
        return b.b1(this.f91448l1 + 112);
    }

    public void y(byte[] bArr) {
        this.f91449m1 = bArr;
    }
}

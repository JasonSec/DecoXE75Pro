package jcifs.internal.smb2.info;

import jcifs.internal.smb2.a;
import jcifs.internal.smb2.b;
import jcifs.internal.smb2.f;
import tl.d;
import tl.g;
import tl.m;

public class c extends jcifs.internal.smb2.c<d> implements a {

    /* renamed from: j1  reason: collision with root package name */
    private byte f91410j1;

    /* renamed from: k1  reason: collision with root package name */
    private byte f91411k1;

    /* renamed from: l1  reason: collision with root package name */
    private int f91412l1;

    /* renamed from: m1  reason: collision with root package name */
    private int f91413m1;

    /* renamed from: n1  reason: collision with root package name */
    private int f91414n1;

    /* renamed from: o1  reason: collision with root package name */
    private byte[] f91415o1;

    /* renamed from: p1  reason: collision with root package name */
    private m f91416p1;

    public c(g gVar) {
        this(gVar, f.f91383u);
    }

    public c(g gVar, byte[] bArr) {
        super(gVar, 16);
        this.f91412l1 = gVar.v0();
        this.f91415o1 = bArr;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(41, bArr, i10);
        bArr[i10 + 2] = this.f91410j1;
        bArr[i10 + 3] = this.f91411k1;
        int i11 = i10 + 4;
        wl.a.g((long) this.f91412l1, bArr, i11);
        int i12 = i11 + 4;
        int i13 = i12 + 4;
        int i14 = i13 + 4;
        wl.a.g((long) this.f91413m1, bArr, i14);
        int i15 = i14 + 4;
        wl.a.g((long) this.f91414n1, bArr, i15);
        int i16 = i15 + 4;
        System.arraycopy(this.f91415o1, 0, bArr, i16, 16);
        int i17 = i16 + 16;
        if (this.f91416p1 == null) {
            wl.a.f(0, bArr, i12);
            wl.a.g(0, bArr, i13);
        } else {
            wl.a.f((long) (i17 - H0()), bArr, i12);
            int p10 = this.f91416p1.p(bArr, i17);
            wl.a.g((long) p10, bArr, i13);
            i17 += p10;
        }
        return i17 - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public d f1(d dVar, jcifs.internal.smb2.c<d> cVar) {
        return new d(dVar.b(), this.f91410j1, this.f91411k1);
    }

    public final void m1(int i10) {
        this.f91413m1 = i10;
    }

    public final void n1(byte b10) {
        p1((byte) 1);
        this.f91411k1 = b10;
    }

    public final void o1(byte b10) {
        p1((byte) 2);
        this.f91411k1 = b10;
    }

    public final void p1(byte b10) {
        this.f91410j1 = b10;
    }

    public final void q1(int i10) {
        this.f91414n1 = i10;
    }

    public int size() {
        m mVar = this.f91416p1;
        int i10 = 104;
        if (mVar != null) {
            i10 = 104 + mVar.size();
        }
        return b.b1(i10);
    }

    public void y(byte[] bArr) {
        this.f91415o1 = bArr;
    }
}

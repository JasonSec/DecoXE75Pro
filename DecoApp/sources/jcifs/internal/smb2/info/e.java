package jcifs.internal.smb2.info;

import jcifs.internal.smb2.a;
import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import jcifs.internal.smb2.f;
import tl.d;
import tl.g;
import tl.m;

public class e extends c<f> implements a {

    /* renamed from: j1  reason: collision with root package name */
    private byte[] f91420j1;

    /* renamed from: k1  reason: collision with root package name */
    private byte f91421k1;

    /* renamed from: l1  reason: collision with root package name */
    private byte f91422l1;

    /* renamed from: m1  reason: collision with root package name */
    private int f91423m1;

    /* renamed from: n1  reason: collision with root package name */
    private m f91424n1;

    public e(g gVar) {
        this(gVar, f.f91383u);
    }

    public e(g gVar, byte[] bArr) {
        super(gVar, 17);
        this.f91420j1 = bArr;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(33, bArr, i10);
        bArr[i10 + 2] = this.f91421k1;
        bArr[i10 + 3] = this.f91422l1;
        int i11 = i10 + 4;
        int i12 = i11 + 4;
        int i13 = i12 + 4;
        wl.a.g((long) this.f91423m1, bArr, i13);
        int i14 = i13 + 4;
        System.arraycopy(this.f91420j1, 0, bArr, i14, 16);
        int i15 = i14 + 16;
        wl.a.f((long) (i15 - H0()), bArr, i12);
        int p10 = this.f91424n1.p(bArr, i15);
        wl.a.g((long) p10, bArr, i11);
        return (i15 + p10) - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public f f1(d dVar, c<f> cVar) {
        return new f(dVar.b());
    }

    public void m1(int i10) {
        this.f91423m1 = i10;
    }

    public void n1(byte b10) {
        this.f91422l1 = b10;
    }

    public <T extends vl.g & m> void o1(T t10) {
        q1((byte) 1);
        n1(t10.e());
        p1(t10);
    }

    public void p1(m mVar) {
        this.f91424n1 = mVar;
    }

    public void q1(byte b10) {
        this.f91421k1 = b10;
    }

    public int size() {
        return b.b1(this.f91424n1.size() + 96);
    }

    public void y(byte[] bArr) {
        this.f91420j1 = bArr;
    }
}

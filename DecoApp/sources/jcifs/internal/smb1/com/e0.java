package jcifs.internal.smb1.com;

import jcifs.internal.smb1.c;
import tl.g;
import wl.a;

public class e0 extends c {

    /* renamed from: t1  reason: collision with root package name */
    private int f91144t1;

    /* renamed from: u1  reason: collision with root package name */
    private int f91145u1;

    /* renamed from: v1  reason: collision with root package name */
    private int f91146v1;

    /* renamed from: w1  reason: collision with root package name */
    private int f91147w1;

    /* renamed from: x1  reason: collision with root package name */
    private int f91148x1;

    /* renamed from: y1  reason: collision with root package name */
    private byte[] f91149y1;

    public e0(g gVar) {
        super(gVar, (byte) 11);
    }

    public e0(g gVar, int i10, int i11, int i12, byte[] bArr, int i13, int i14) {
        super(gVar, (byte) 11);
        this.f91144t1 = i10;
        this.f91145u1 = i14;
        this.f91146v1 = i11;
        this.f91147w1 = i12;
        this.f91149y1 = bArr;
        this.f91148x1 = i13;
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
        int i11 = i10 + 1;
        bArr[i10] = 1;
        a.f((long) this.f91145u1, bArr, i11);
        int i12 = i11 + 2;
        System.arraycopy(this.f91149y1, this.f91148x1, bArr, i12, this.f91145u1);
        return (i12 + this.f91145u1) - i10;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        a.f((long) this.f91144t1, bArr, i10);
        int i11 = i10 + 2;
        a.f((long) this.f91145u1, bArr, i11);
        int i12 = i11 + 2;
        a.g((long) this.f91146v1, bArr, i12);
        int i13 = i12 + 4;
        a.f((long) this.f91147w1, bArr, i13);
        return (i13 + 2) - i10;
    }

    public final void f1(int i10, long j10, int i11, byte[] bArr, int i12, int i13) {
        this.f91144t1 = i10;
        this.f91146v1 = (int) (j10 & 4294967295L);
        this.f91147w1 = i11;
        this.f91149y1 = bArr;
        this.f91148x1 = i12;
        this.f91145u1 = i13;
        this.D0 = null;
    }

    public String toString() {
        return new String("SmbComWrite[" + super.toString() + ",fid=" + this.f91144t1 + ",count=" + this.f91145u1 + ",offset=" + this.f91146v1 + ",remaining=" + this.f91147w1 + "]");
    }
}

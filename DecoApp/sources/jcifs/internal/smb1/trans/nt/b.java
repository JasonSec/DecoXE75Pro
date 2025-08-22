package jcifs.internal.smb1.trans.nt;

import jcifs.util.e;
import tl.g;
import wl.a;

public class b extends g {

    /* renamed from: s2  reason: collision with root package name */
    int f91232s2;

    /* renamed from: t2  reason: collision with root package name */
    private int f91233t2;

    /* renamed from: u2  reason: collision with root package name */
    private boolean f91234u2;

    public b(g gVar, int i10, int i11, boolean z10) {
        super(gVar, 4);
        this.f91232s2 = i10;
        this.f91233t2 = i11;
        this.f91234u2 = z10;
        this.O1 = 4;
        this.J1 = 0;
        this.L1 = 0;
        this.K1 = gVar.r();
        this.M1 = 0;
    }

    /* access modifiers changed from: protected */
    public int i1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int j1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int k1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int r1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        a.g((long) this.f91233t2, bArr, i10);
        int i11 = i10 + 4;
        a.f((long) this.f91232s2, bArr, i11);
        int i12 = i11 + 2;
        int i13 = i12 + 1;
        bArr[i12] = this.f91234u2;
        bArr[i13] = 0;
        return (i13 + 1) - i10;
    }

    public String toString() {
        return new String("NtTransNotifyChange[" + super.toString() + ",fid=0x" + e.c(this.f91232s2, 4) + ",filter=0x" + e.c(this.f91233t2, 4) + ",watchTree=" + this.f91234u2 + "]");
    }
}

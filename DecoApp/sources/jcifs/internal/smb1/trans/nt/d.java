package jcifs.internal.smb1.trans.nt;

import jcifs.util.e;
import tl.g;
import wl.a;

public class d extends g {

    /* renamed from: s2  reason: collision with root package name */
    int f91235s2;

    /* renamed from: t2  reason: collision with root package name */
    int f91236t2;

    public d(g gVar, int i10, int i11) {
        super(gVar, 6);
        this.f91235s2 = i10;
        this.f91236t2 = i11;
        this.O1 = 0;
        this.J1 = 0;
        this.K1 = 4;
        this.L1 = 65536;
        this.M1 = 0;
    }

    public int f1() {
        return 4;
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
        a.f((long) this.f91235s2, bArr, i10);
        int i11 = i10 + 2;
        int i12 = i11 + 1;
        bArr[i11] = 0;
        int i13 = i12 + 1;
        bArr[i12] = 0;
        a.g((long) this.f91236t2, bArr, i13);
        return (i13 + 4) - i10;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        return 0;
    }

    public String toString() {
        return new String("NtTransQuerySecurityDesc[" + super.toString() + ",fid=0x" + e.c(this.f91235s2, 4) + ",securityInformation=0x" + e.c(this.f91236t2, 8) + "]");
    }
}

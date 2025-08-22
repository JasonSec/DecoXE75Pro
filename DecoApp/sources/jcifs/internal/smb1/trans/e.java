package jcifs.internal.smb1.trans;

import jcifs.internal.smb1.c;
import tl.g;
import wl.a;

public class e extends a {

    /* renamed from: n2  reason: collision with root package name */
    private int f91222n2;

    public e(g gVar, String str, int i10) {
        super(gVar, c.f91083b1, (byte) 35);
        this.Q1 = str;
        this.f91222n2 = i10;
        this.N1 = -1;
        this.K1 = 6;
        this.L1 = 1;
        this.M1 = 0;
        this.O1 = 2;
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
        int i11 = i10 + 1;
        bArr[i10] = g1();
        bArr[i11] = 0;
        a.f((long) this.f91222n2, bArr, i11 + 1);
        return 4;
    }

    public String toString() {
        return new String("TransPeekNamedPipe[" + super.toString() + ",pipeName=" + this.Q1 + "]");
    }
}

package jcifs.internal.smb1.trans;

import jcifs.internal.smb1.c;
import tl.g;

public class i extends a {
    public i(g gVar, String str) {
        super(gVar, c.f91083b1, a.f91201k2);
        this.Q1 = str;
        this.N1 = -1;
        this.K1 = 0;
        this.L1 = 0;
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
        int i12 = i11 + 1;
        bArr[i11] = 0;
        bArr[i12] = 0;
        bArr[i12 + 1] = 0;
        return 4;
    }

    public String toString() {
        return new String("TransWaitNamedPipe[" + super.toString() + ",pipeName=" + this.Q1 + "]");
    }
}

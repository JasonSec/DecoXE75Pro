package jcifs.internal.smb1.com;

import jcifs.internal.smb1.a;
import tl.g;

public class t extends a {
    private byte[] A1;
    private int B1;
    private int C1;
    private int D1;
    private int E1;

    public t(g gVar) {
        super(gVar);
    }

    public t(g gVar, byte[] bArr, int i10) {
        super(gVar);
        this.A1 = bArr;
        this.B1 = i10;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        int i11 = i10 + 2;
        this.C1 = wl.a.a(bArr, i11);
        int i12 = i11 + 4;
        this.D1 = wl.a.a(bArr, i12);
        int i13 = i12 + 2;
        this.E1 = wl.a.a(bArr, i13);
        return (i13 + 12) - i10;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public void k1(int i10) {
        this.B1 += i10;
    }

    public final byte[] l1() {
        return this.A1;
    }

    public final int m1() {
        return this.D1;
    }

    public final int n1() {
        return this.E1;
    }

    public final int o1() {
        return this.B1;
    }

    /* access modifiers changed from: package-private */
    public void p1(byte[] bArr, int i10) {
        this.A1 = bArr;
        this.B1 = i10;
    }

    public String toString() {
        return new String("SmbComReadAndXResponse[" + super.toString() + ",dataCompactionMode=" + this.C1 + ",dataLength=" + this.D1 + ",dataOffset=" + this.E1 + "]");
    }
}

package jcifs.internal.smb1.com;

import jcifs.internal.smb1.a;
import jcifs.internal.smb1.c;
import tl.g;

public class s extends a {
    private long A1;
    private int B1;
    int C1 = -1;
    int D1;
    int E1;
    int F1;

    public s(g gVar) {
        super(gVar, (byte) c.f91088g1);
    }

    public s(g gVar, int i10, long j10, int i11, c cVar) {
        super(gVar, c.f91088g1, cVar);
        this.B1 = i10;
        this.A1 = j10;
        this.E1 = i11;
        this.D1 = i11;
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
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        wl.a.f((long) this.B1, bArr, i10);
        int i11 = i10 + 2;
        wl.a.g(this.A1, bArr, i11);
        int i12 = i11 + 4;
        wl.a.f((long) this.D1, bArr, i12);
        int i13 = i12 + 2;
        wl.a.f((long) this.E1, bArr, i13);
        int i14 = i13 + 2;
        wl.a.g((long) this.C1, bArr, i14);
        int i15 = i14 + 4;
        wl.a.f((long) this.F1, bArr, i15);
        int i16 = i15 + 2;
        wl.a.g(this.A1 >> 32, bArr, i16);
        return (i16 + 4) - i10;
    }

    /* access modifiers changed from: protected */
    public int g1(g gVar, byte b10) {
        if (b10 == 4) {
            return gVar.w0("ReadAndX.Close");
        }
        return 0;
    }

    public final int k1() {
        return this.D1;
    }

    public final int l1() {
        return this.E1;
    }

    public final int m1() {
        return this.F1;
    }

    public final void n1(int i10) {
        this.D1 = i10;
    }

    public final void o1(int i10) {
        this.E1 = i10;
    }

    public final void p1(int i10) {
        this.C1 = i10;
    }

    /* access modifiers changed from: package-private */
    public void q1(int i10, long j10, int i11) {
        this.B1 = i10;
        this.A1 = j10;
        this.E1 = i11;
        this.D1 = i11;
    }

    public final void r1(int i10) {
        this.F1 = i10;
    }

    public String toString() {
        return new String("SmbComReadAndX[" + super.toString() + ",fid=" + this.B1 + ",offset=" + this.A1 + ",maxCount=" + this.D1 + ",minCount=" + this.E1 + ",openTimeout=" + this.C1 + ",remaining=" + this.F1 + ",offset=" + this.A1 + "]");
    }
}

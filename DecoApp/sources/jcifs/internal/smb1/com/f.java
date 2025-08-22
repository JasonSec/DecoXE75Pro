package jcifs.internal.smb1.com;

import jcifs.internal.smb1.c;
import jcifs.util.e;
import tl.g;
import wl.a;

public class f extends c {

    /* renamed from: t1  reason: collision with root package name */
    private int f91150t1 = 6;

    public f(g gVar, String str) {
        super(gVar, (byte) 6, str);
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
        bArr[i10] = 4;
        return (i11 + d1(this.C0, bArr, i11)) - i10;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        a.f((long) this.f91150t1, bArr, i10);
        return 2;
    }

    public String toString() {
        return new String("SmbComDelete[" + super.toString() + ",searchAttributes=0x" + e.c(this.f91150t1, 4) + ",fileName=" + this.C0 + "]");
    }
}

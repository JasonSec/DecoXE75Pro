package jcifs.internal.smb1.com;

import jcifs.internal.smb1.c;
import tl.g;
import wl.a;

public class h0 extends c {

    /* renamed from: t1  reason: collision with root package name */
    private long f91152t1;

    public h0(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        this.f91152t1 = ((long) a.a(bArr, i10)) & 65535;
        return 8;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public long f1() {
        return this.f91152t1;
    }

    public String toString() {
        return new String("SmbComWriteResponse[" + super.toString() + ",count=" + this.f91152t1 + "]");
    }
}

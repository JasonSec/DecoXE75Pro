package jcifs.internal.smb1.com;

import jcifs.internal.smb1.c;
import tl.g;
import wl.a;

public class h extends c {

    /* renamed from: t1  reason: collision with root package name */
    private int f91151t1;

    public h(g gVar, int i10) {
        super(gVar, c.f91091j1);
        this.f91151t1 = i10;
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
        a.f((long) this.f91151t1, bArr, i10);
        return 2;
    }

    public String toString() {
        return new String("SmbComFindClose2[" + super.toString() + ",sid=" + this.f91151t1 + "]");
    }
}

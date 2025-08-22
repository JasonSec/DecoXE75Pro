package jcifs.internal.smb1.com;

import jcifs.internal.smb1.c;
import tl.g;
import wl.a;

public class z extends c {

    /* renamed from: t1  reason: collision with root package name */
    private int f91173t1;

    /* renamed from: u1  reason: collision with root package name */
    private long f91174u1;

    public z(g gVar, String str, int i10, long j10) {
        super(gVar, (byte) 9, str);
        this.f91173t1 = i10;
        this.f91174u1 = j10;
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
        a.f((long) this.f91173t1, bArr, i10);
        int i11 = i10 + 2;
        a.j(this.f91174u1, bArr, i11);
        return ((i11 + 4) + 10) - i10;
    }

    public String toString() {
        return new String("SmbComSetInformation[" + super.toString() + ",filename=" + this.C0 + ",fileAttributes=" + this.f91173t1 + ",lastWriteTime=" + this.f91174u1 + "]");
    }
}

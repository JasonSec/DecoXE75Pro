package jcifs.internal.smb1.com;

import jcifs.internal.smb1.c;
import jcifs.util.e;
import tl.g;
import wl.a;

public class u extends c {

    /* renamed from: t1  reason: collision with root package name */
    private int f91166t1 = 22;

    /* renamed from: u1  reason: collision with root package name */
    private String f91167u1;

    /* renamed from: v1  reason: collision with root package name */
    private String f91168v1;

    public u(g gVar, String str, String str2) {
        super(gVar, (byte) 7);
        this.f91167u1 = str;
        this.f91168v1 = str2;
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
        int d12 = i11 + d1(this.f91167u1, bArr, i11);
        int i12 = d12 + 1;
        bArr[d12] = 4;
        if (J0()) {
            bArr[i12] = 0;
            i12++;
        }
        return (i12 + d1(this.f91168v1, bArr, i12)) - i10;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        a.f((long) this.f91166t1, bArr, i10);
        return 2;
    }

    public String toString() {
        return new String("SmbComRename[" + super.toString() + ",searchAttributes=0x" + e.c(this.f91166t1, 4) + ",oldFileName=" + this.f91167u1 + ",newFileName=" + this.f91168v1 + "]");
    }
}

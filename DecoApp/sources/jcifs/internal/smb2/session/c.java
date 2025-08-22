package jcifs.internal.smb2.session;

import jcifs.internal.smb2.b;
import tl.d;
import wl.a;

public class c extends jcifs.internal.smb2.c<d> {

    /* renamed from: j1  reason: collision with root package name */
    private byte[] f91572j1;

    /* renamed from: k1  reason: collision with root package name */
    private int f91573k1;

    /* renamed from: l1  reason: collision with root package name */
    private boolean f91574l1;

    /* renamed from: m1  reason: collision with root package name */
    private long f91575m1;

    /* renamed from: n1  reason: collision with root package name */
    private int f91576n1;

    public c(d dVar, int i10, int i11, long j10, byte[] bArr) {
        super(dVar.b(), 1);
        this.f91576n1 = i10;
        this.f91573k1 = i11;
        this.f91575m1 = j10;
        this.f91572j1 = bArr;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        a.f(25, bArr, i10);
        bArr[i10 + 2] = this.f91574l1 ? (byte) 1 : 0;
        bArr[i10 + 3] = (byte) this.f91576n1;
        int i11 = i10 + 4;
        a.g((long) this.f91573k1, bArr, i11);
        int i12 = i11 + 4;
        long j10 = 0;
        a.g(0, bArr, i12);
        int i13 = i12 + 4;
        int i14 = i13 + 2;
        byte[] bArr2 = this.f91572j1;
        if (bArr2 != null) {
            j10 = (long) bArr2.length;
        }
        a.f(j10, bArr, i14);
        int i15 = i14 + 2;
        a.h(this.f91575m1, bArr, i15);
        int i16 = i15 + 8;
        a.f((long) (i16 - H0()), bArr, i13);
        int S0 = i16 + S0(i16);
        byte[] bArr3 = this.f91572j1;
        if (bArr3 != null) {
            System.arraycopy(bArr3, 0, bArr, S0, bArr3.length);
            S0 += this.f91572j1.length;
        }
        return S0 - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public d f1(d dVar, jcifs.internal.smb2.c<d> cVar) {
        return new d(dVar.b());
    }

    public void m1(boolean z10) {
        this.f91574l1 = z10;
    }

    public int size() {
        byte[] bArr = this.f91572j1;
        return b.b1((bArr != null ? bArr.length : 0) + 88);
    }

    public boolean w0(b bVar) {
        bVar.Y(-1);
        return super.w0(bVar);
    }
}

package jcifs.internal.smb2.lock;

import jcifs.internal.smb2.a;
import jcifs.internal.smb2.c;
import pe.h;
import tl.d;
import tl.g;

public class b extends c<c> implements a {

    /* renamed from: j1  reason: collision with root package name */
    private int f91521j1;

    /* renamed from: k1  reason: collision with root package name */
    private int f91522k1;

    /* renamed from: l1  reason: collision with root package name */
    private byte[] f91523l1;

    /* renamed from: m1  reason: collision with root package name */
    private final a[] f91524m1;

    public b(g gVar, byte[] bArr, a[] aVarArr) {
        super(gVar, 10);
        this.f91523l1 = bArr;
        this.f91524m1 = aVarArr;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(48, bArr, i10);
        wl.a.f((long) this.f91524m1.length, bArr, i10 + 2);
        int i11 = i10 + 4;
        wl.a.g((long) (((this.f91521j1 & 15) << 28) | (this.f91522k1 & h.f67837z)), bArr, i11);
        int i12 = i11 + 4;
        System.arraycopy(this.f91523l1, 0, bArr, i12, 16);
        int i13 = i12 + 16;
        for (a p10 : this.f91524m1) {
            i13 += p10.p(bArr, i13);
        }
        return i13 - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public c f1(d dVar, c<c> cVar) {
        return new c(dVar.b());
    }

    public int size() {
        int i10 = 88;
        for (a size : this.f91524m1) {
            i10 += size.size();
        }
        return jcifs.internal.smb2.b.b1(i10);
    }

    public void y(byte[] bArr) {
        this.f91523l1 = bArr;
    }
}

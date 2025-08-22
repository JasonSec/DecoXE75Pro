package jcifs.internal.smb2.io;

import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import tl.d;
import tl.g;

public class a extends c<b> implements jcifs.internal.smb2.a {

    /* renamed from: j1  reason: collision with root package name */
    private byte[] f91425j1;

    public a(g gVar, byte[] bArr) {
        super(gVar, 7);
        this.f91425j1 = bArr;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(24, bArr, i10);
        int i11 = i10 + 2 + 2 + 4;
        System.arraycopy(this.f91425j1, 0, bArr, i11, 16);
        return (i11 + 16) - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public b f1(d dVar, c<b> cVar) {
        return new b(dVar.b());
    }

    public int size() {
        return b.b1(88);
    }

    public void y(byte[] bArr) {
        this.f91425j1 = bArr;
    }
}

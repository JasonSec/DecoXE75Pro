package jcifs.internal.smb2.session;

import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import tl.d;
import tl.g;

public class a extends c<b> {
    public a(g gVar) {
        super(gVar, 2);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(4, bArr, i10);
        wl.a.f(0, bArr, i10 + 2);
        return 4;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public b f1(d dVar, c<b> cVar) {
        return new b(dVar.b());
    }

    public int size() {
        return b.b1(68);
    }
}

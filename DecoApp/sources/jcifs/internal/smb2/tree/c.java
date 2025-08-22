package jcifs.internal.smb2.tree;

import jcifs.internal.smb2.b;
import tl.d;
import tl.g;
import wl.a;

public class c extends jcifs.internal.smb2.c<d> {
    public c(g gVar) {
        super(gVar, 4);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        a.f(4, bArr, i10);
        a.f(0, bArr, i10 + 2);
        return 4;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public d f1(d dVar, jcifs.internal.smb2.c<d> cVar) {
        return new d(dVar.b());
    }

    public int size() {
        return b.b1(68);
    }
}

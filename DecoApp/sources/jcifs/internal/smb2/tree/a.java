package jcifs.internal.smb2.tree;

import java.nio.charset.StandardCharsets;
import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import tl.d;
import tl.g;

public class a extends c<b> {

    /* renamed from: j1  reason: collision with root package name */
    private int f91582j1;

    /* renamed from: k1  reason: collision with root package name */
    private String f91583k1;

    public a(g gVar, String str) {
        super(gVar, 3);
        this.f91583k1 = str;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(9, bArr, i10);
        wl.a.f((long) this.f91582j1, bArr, i10 + 2);
        int i11 = i10 + 4;
        byte[] bytes = this.f91583k1.getBytes(StandardCharsets.UTF_16LE);
        wl.a.f((long) bytes.length, bArr, i11 + 2);
        int i12 = i11 + 4;
        wl.a.f((long) (i12 - H0()), bArr, i11);
        System.arraycopy(bytes, 0, bArr, i12, bytes.length);
        return (i12 + bytes.length) - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public b f1(d dVar, c<b> cVar) {
        return new b(dVar.b());
    }

    public int size() {
        return b.b1((this.f91583k1.length() * 2) + 72);
    }

    public boolean w0(b bVar) {
        bVar.a1(-1);
        return super.w0(bVar);
    }
}

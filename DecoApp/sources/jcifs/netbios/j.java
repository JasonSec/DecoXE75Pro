package jcifs.netbios;

import java.io.IOException;
import java.io.InputStream;
import tl.g;
import tl.q;

public class j extends l {

    /* renamed from: k  reason: collision with root package name */
    private b f91692k;

    /* renamed from: l  reason: collision with root package name */
    private b f91693l;

    j(g gVar) {
        this.f91692k = new b(gVar);
        this.f91693l = new b(gVar);
    }

    public j(g gVar, q qVar, q qVar2) {
        this.f91702a = 129;
        this.f91692k = new b(gVar, qVar);
        this.f91693l = new b(gVar, qVar2);
    }

    /* access modifiers changed from: package-private */
    public int f(InputStream inputStream, byte[] bArr, int i10) throws IOException {
        if (inputStream.read(bArr, i10, this.f91703b) == this.f91703b) {
            int e10 = this.f91692k.e(bArr, i10) + i10;
            return (e10 + this.f91693l.e(bArr, e10)) - i10;
        }
        throw new IOException("invalid session request wire format");
    }

    /* access modifiers changed from: package-private */
    public int l(byte[] bArr, int i10) {
        int g10 = this.f91692k.g(bArr, i10) + i10;
        return (g10 + this.f91693l.g(bArr, g10)) - i10;
    }
}

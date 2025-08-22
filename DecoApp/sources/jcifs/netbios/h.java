package jcifs.netbios;

import tl.g;

class h extends f {
    h(g gVar, b bVar) {
        super(gVar);
        this.f91662q = bVar;
        this.f91664s = 33;
        this.f91659n = false;
        this.f91661p = false;
    }

    /* access modifiers changed from: package-private */
    public int a(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: package-private */
    public int g(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: package-private */
    public int j(byte[] bArr, int i10) {
        b bVar = this.f91662q;
        int i11 = bVar.f91605c;
        bVar.f91605c = 0;
        int n10 = n(bArr, i10);
        this.f91662q.f91605c = i11;
        return n10;
    }

    /* access modifiers changed from: package-private */
    public int o(byte[] bArr, int i10) {
        return 0;
    }

    public String toString() {
        return new String("NodeStatusRequest[" + super.toString() + "]");
    }
}

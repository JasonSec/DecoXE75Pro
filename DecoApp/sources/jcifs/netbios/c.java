package jcifs.netbios;

import tl.g;

class c extends f {
    c(g gVar, b bVar) {
        super(gVar);
        this.f91662q = bVar;
        this.f91664s = 32;
    }

    /* access modifiers changed from: package-private */
    public int a(byte[] bArr, int i10) {
        return f(bArr, i10);
    }

    /* access modifiers changed from: package-private */
    public int g(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: package-private */
    public int j(byte[] bArr, int i10) {
        return n(bArr, i10);
    }

    /* access modifiers changed from: package-private */
    public int o(byte[] bArr, int i10) {
        return 0;
    }

    public String toString() {
        return new String("NameQueryRequest[" + super.toString() + "]");
    }
}

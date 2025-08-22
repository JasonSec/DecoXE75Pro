package jcifs.netbios;

import tl.g;

class d extends f {
    d(g gVar) {
        super(gVar);
        this.f91663r = new b(gVar);
    }

    /* access modifiers changed from: package-private */
    public int a(byte[] bArr, int i10) {
        return h(bArr, i10);
    }

    /* access modifiers changed from: package-private */
    public int g(byte[] bArr, int i10) {
        boolean z10 = false;
        if (this.f91650e != 0 || this.f91649d != 0) {
            return 0;
        }
        byte b10 = bArr[i10];
        if ((b10 & 128) == 128) {
            z10 = true;
        }
        int i11 = (b10 & 96) >> 5;
        int d10 = f.d(bArr, i10 + 2);
        if (d10 != 0) {
            this.f91647b[this.f91646a] = new g(this.f91663r, d10, z10, i11);
            return 6;
        }
        this.f91647b[this.f91646a] = null;
        return 6;
    }

    /* access modifiers changed from: package-private */
    public int j(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: package-private */
    public int o(byte[] bArr, int i10) {
        return 0;
    }

    public String toString() {
        return new String("NameQueryResponse[" + super.toString() + ",addrEntry=" + this.f91647b + "]");
    }
}

package jcifs.netbios;

import jcifs.util.f;
import tl.g;

class i extends f {
    private g W;
    private int X;
    private byte[] Y = new byte[6];
    private byte[] Z;

    /* renamed from: a0  reason: collision with root package name */
    g[] f91691a0;

    i(g gVar, g gVar2) {
        super(gVar);
        this.W = gVar2;
        this.f91663r = new b(gVar);
    }

    private int r(byte[] bArr, int i10) {
        byte[] bArr2 = bArr;
        this.f91691a0 = new g[this.X];
        String str = this.W.f91680a.f91604b;
        int i11 = i10;
        int i12 = 0;
        boolean z10 = false;
        while (i12 < this.X) {
            int i13 = i11 + 14;
            while (bArr2[i13] == 32) {
                i13--;
            }
            String c10 = f.c(bArr2, i11, (i13 - i11) + 1, this.f91671z);
            byte b10 = bArr2[i11 + 15] & 255;
            byte b11 = bArr2[i11 + 16];
            boolean z11 = (b11 & 128) == 128;
            int i14 = (b11 & 96) >> 5;
            boolean z12 = (b11 & 16) == 16;
            boolean z13 = (b11 & 8) == 8;
            boolean z14 = (b11 & 4) == 4;
            boolean z15 = (b11 & 2) == 2;
            if (!z10) {
                b bVar = this.W.f91680a;
                if (bVar.f91605c == b10 && (bVar.c() || this.W.f91680a.f91603a.equals(c10))) {
                    if (this.W.f91680a.c()) {
                        this.W.f91680a = new b(this.f91671z, c10, b10, str);
                    }
                    g gVar = this.W;
                    gVar.f91683d = z11;
                    gVar.f91682c = i14;
                    gVar.f91684e = z12;
                    gVar.f91685f = z13;
                    gVar.f91686g = z14;
                    gVar.f91687h = z15;
                    gVar.f91689j = this.Y;
                    gVar.f91688i = true;
                    this.f91691a0[i12] = gVar;
                    z10 = true;
                    i11 += 18;
                    i12++;
                    bArr2 = bArr;
                }
            }
            this.f91691a0[i12] = new g(new b(this.f91671z, c10, b10, str), this.W.f91681b, z11, i14, z12, z13, z14, z15, this.Y);
            i11 += 18;
            i12++;
            bArr2 = bArr;
        }
        return i11 - i10;
    }

    /* access modifiers changed from: package-private */
    public int a(byte[] bArr, int i10) {
        return h(bArr, i10);
    }

    /* access modifiers changed from: package-private */
    public int g(byte[] bArr, int i10) {
        byte b10 = bArr[i10];
        int i11 = (b10 & 255) * 18;
        int i12 = (this.f91669x - i11) - 1;
        int i13 = i10 + 1;
        this.X = b10 & 255;
        System.arraycopy(bArr, i11 + i13, this.Y, 0, 6);
        int r10 = i13 + r(bArr, i13);
        byte[] bArr2 = new byte[i12];
        this.Z = bArr2;
        System.arraycopy(bArr, r10, bArr2, 0, i12);
        return (r10 + i12) - i10;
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
        return new String("NodeStatusResponse[" + super.toString() + "]");
    }
}

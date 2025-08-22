package org.bouncycastle.pqc.crypto.xmss;

import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.pqc.crypto.xmss.g;
import org.bouncycastle.util.a;

final class h {

    /* renamed from: a  reason: collision with root package name */
    private final j f102005a;

    /* renamed from: b  reason: collision with root package name */
    private final e f102006b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f102007c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f102008d;

    h(j jVar) {
        if (jVar != null) {
            this.f102005a = jVar;
            int f10 = jVar.f();
            this.f102006b = new e(jVar.e(), f10);
            this.f102007c = new byte[f10];
            this.f102008d = new byte[f10];
            return;
        }
        throw new NullPointerException("params == null");
    }

    private byte[] a(byte[] bArr, int i10, int i11, g gVar) {
        int f10 = this.f102005a.f();
        if (bArr == null) {
            throw new NullPointerException("startHash == null");
        } else if (bArr.length != f10) {
            throw new IllegalArgumentException("startHash needs to be " + f10 + "bytes");
        } else if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        } else if (gVar.e() != null) {
            int i12 = i10 + i11;
            if (i12 > this.f102005a.g() - 1) {
                throw new IllegalArgumentException("max chain length must not be greater than w");
            } else if (i11 == 0) {
                return bArr;
            } else {
                byte[] a10 = a(bArr, i10, i11 - 1, gVar);
                g gVar2 = (g) ((g.b) ((g.b) ((g.b) new g.b().h(gVar.b())).i(gVar.c())).p(gVar.h()).n(gVar.f()).o(i12 - 1).g(0)).e();
                byte[] d10 = this.f102006b.d(this.f102008d, gVar2.e());
                byte[] d11 = this.f102006b.d(this.f102008d, ((g) ((g.b) ((g.b) ((g.b) new g.b().h(gVar2.b())).i(gVar2.c())).p(gVar2.h()).n(gVar2.f()).o(gVar2.g()).g(1)).e()).e());
                byte[] bArr2 = new byte[f10];
                for (int i13 = 0; i13 < f10; i13++) {
                    bArr2[i13] = (byte) (a10[i13] ^ d11[i13]);
                }
                return this.f102006b.a(d10, bArr2);
            }
        } else {
            throw new NullPointerException("otsHashAddress byte array == null");
        }
    }

    private List<Integer> b(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            throw new NullPointerException("msg == null");
        } else if (i10 == 4 || i10 == 16) {
            int q10 = k0.q(i10);
            if (i11 <= (bArr.length * 8) / q10) {
                ArrayList arrayList = new ArrayList();
                for (int i12 = 0; i12 < bArr.length; i12++) {
                    for (int i13 = 8 - q10; i13 >= 0; i13 -= q10) {
                        arrayList.add(Integer.valueOf((bArr[i12] >> i13) & (i10 - 1)));
                        if (arrayList.size() == i11) {
                            return arrayList;
                        }
                    }
                }
                return arrayList;
            }
            throw new IllegalArgumentException("outLength too big");
        } else {
            throw new IllegalArgumentException("w needs to be 4 or 16");
        }
    }

    private byte[] c(int i10) {
        if (i10 >= 0 && i10 < this.f102005a.a()) {
            return this.f102006b.d(this.f102007c, k0.t((long) i10, 32));
        }
        throw new IllegalArgumentException("index out of bounds");
    }

    /* access modifiers changed from: protected */
    public e d() {
        return this.f102006b;
    }

    /* access modifiers changed from: protected */
    public j e() {
        return this.f102005a;
    }

    /* access modifiers changed from: protected */
    public k f() {
        int a10 = this.f102005a.a();
        byte[][] bArr = new byte[a10][];
        for (int i10 = 0; i10 < a10; i10++) {
            bArr[i10] = c(i10);
        }
        return new k(this.f102005a, bArr);
    }

    /* access modifiers changed from: package-private */
    public l g(g gVar) {
        if (gVar != null) {
            byte[][] bArr = new byte[this.f102005a.a()][];
            for (int i10 = 0; i10 < this.f102005a.a(); i10++) {
                gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().h(gVar.b())).i(gVar.c())).p(gVar.h()).n(i10).o(gVar.g()).g(gVar.a())).e();
                bArr[i10] = a(c(i10), 0, this.f102005a.g() - 1, gVar);
            }
            return new l(this.f102005a, bArr);
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    /* access modifiers changed from: package-private */
    public l h(byte[] bArr, m mVar, g gVar) {
        if (bArr == null) {
            throw new NullPointerException("messageDigest == null");
        } else if (bArr.length != this.f102005a.f()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        } else if (mVar == null) {
            throw new NullPointerException("signature == null");
        } else if (gVar != null) {
            List<Integer> b10 = b(bArr, this.f102005a.g(), this.f102005a.b());
            int i10 = 0;
            for (int i11 = 0; i11 < this.f102005a.b(); i11++) {
                i10 += (this.f102005a.g() - 1) - b10.get(i11).intValue();
            }
            b10.addAll(b(k0.t((long) (i10 << (8 - ((this.f102005a.c() * k0.q(this.f102005a.g())) % 8))), (int) Math.ceil(((double) (this.f102005a.c() * k0.q(this.f102005a.g()))) / 8.0d)), this.f102005a.g(), this.f102005a.c()));
            byte[][] bArr2 = new byte[this.f102005a.a()][];
            for (int i12 = 0; i12 < this.f102005a.a(); i12++) {
                gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().h(gVar.b())).i(gVar.c())).p(gVar.h()).n(i12).o(gVar.g()).g(gVar.a())).e();
                bArr2[i12] = a(mVar.a()[i12], b10.get(i12).intValue(), (this.f102005a.g() - 1) - b10.get(i12).intValue(), gVar);
            }
            return new l(this.f102005a, bArr2);
        } else {
            throw new NullPointerException("otsHashAddress == null");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] i() {
        return a.p(this.f102008d);
    }

    /* access modifiers changed from: protected */
    public byte[] j() {
        return a.p(this.f102007c);
    }

    /* access modifiers changed from: protected */
    public byte[] k(byte[] bArr, g gVar) {
        return this.f102006b.d(bArr, ((g) ((g.b) ((g.b) new g.b().h(gVar.b())).i(gVar.c())).p(gVar.h()).e()).e());
    }

    /* access modifiers changed from: package-private */
    public void l(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        } else if (bArr.length != this.f102005a.f()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        } else if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        } else if (bArr2.length == this.f102005a.f()) {
            this.f102007c = bArr;
            this.f102008d = bArr2;
        } else {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
    }

    /* access modifiers changed from: package-private */
    public m m(byte[] bArr, g gVar) {
        if (bArr == null) {
            throw new NullPointerException("messageDigest == null");
        } else if (bArr.length != this.f102005a.f()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        } else if (gVar != null) {
            List<Integer> b10 = b(bArr, this.f102005a.g(), this.f102005a.b());
            int i10 = 0;
            for (int i11 = 0; i11 < this.f102005a.b(); i11++) {
                i10 += (this.f102005a.g() - 1) - b10.get(i11).intValue();
            }
            b10.addAll(b(k0.t((long) (i10 << (8 - ((this.f102005a.c() * k0.q(this.f102005a.g())) % 8))), (int) Math.ceil(((double) (this.f102005a.c() * k0.q(this.f102005a.g()))) / 8.0d)), this.f102005a.g(), this.f102005a.c()));
            byte[][] bArr2 = new byte[this.f102005a.a()][];
            for (int i12 = 0; i12 < this.f102005a.a(); i12++) {
                gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().h(gVar.b())).i(gVar.c())).p(gVar.h()).n(i12).o(gVar.g()).g(gVar.a())).e();
                bArr2[i12] = a(c(i12), 0, b10.get(i12).intValue(), gVar);
            }
            return new m(this.f102005a, bArr2);
        } else {
            throw new NullPointerException("otsHashAddress == null");
        }
    }
}

package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.pqc.crypto.rainbow.a;
import org.bouncycastle.pqc.crypto.rainbow.util.c;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f104536a;

    /* renamed from: b  reason: collision with root package name */
    private y f104537b;

    /* renamed from: c  reason: collision with root package name */
    private byte[][] f104538c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f104539d;

    /* renamed from: e  reason: collision with root package name */
    private byte[][] f104540e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f104541f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f104542g;

    /* renamed from: h  reason: collision with root package name */
    private a[] f104543h;

    private i(f0 f0Var) {
        f0 f0Var2 = f0Var;
        int i10 = 0;
        if (f0Var2.c0(0) instanceof t) {
            this.f104536a = t.Z(f0Var2.c0(0));
        } else {
            this.f104537b = y.e0(f0Var2.c0(0));
        }
        f0 f0Var3 = (f0) f0Var2.c0(1);
        this.f104538c = new byte[f0Var3.size()][];
        for (int i11 = 0; i11 < f0Var3.size(); i11++) {
            this.f104538c[i11] = ((z) f0Var3.c0(i11)).b0();
        }
        this.f104539d = ((z) ((f0) f0Var2.c0(2)).c0(0)).b0();
        f0 f0Var4 = (f0) f0Var2.c0(3);
        this.f104540e = new byte[f0Var4.size()][];
        for (int i12 = 0; i12 < f0Var4.size(); i12++) {
            this.f104540e[i12] = ((z) f0Var4.c0(i12)).b0();
        }
        this.f104541f = ((z) ((f0) f0Var2.c0(4)).c0(0)).b0();
        this.f104542g = ((z) ((f0) f0Var2.c0(5)).c0(0)).b0();
        f0 f0Var5 = (f0) f0Var2.c0(6);
        byte[][][][] bArr = new byte[f0Var5.size()][][][];
        byte[][][][] bArr2 = new byte[f0Var5.size()][][][];
        byte[][][] bArr3 = new byte[f0Var5.size()][][];
        byte[][] bArr4 = new byte[f0Var5.size()][];
        int i13 = 0;
        while (i13 < f0Var5.size()) {
            f0 f0Var6 = (f0) f0Var5.c0(i13);
            f0 f0Var7 = (f0) f0Var6.c0(i10);
            bArr[i13] = new byte[f0Var7.size()][][];
            for (int i14 = i10; i14 < f0Var7.size(); i14++) {
                f0 f0Var8 = (f0) f0Var7.c0(i14);
                bArr[i13][i14] = new byte[f0Var8.size()][];
                for (int i15 = 0; i15 < f0Var8.size(); i15++) {
                    bArr[i13][i14][i15] = ((z) f0Var8.c0(i15)).b0();
                }
            }
            f0 f0Var9 = (f0) f0Var6.c0(1);
            bArr2[i13] = new byte[f0Var9.size()][][];
            for (int i16 = 0; i16 < f0Var9.size(); i16++) {
                f0 f0Var10 = (f0) f0Var9.c0(i16);
                bArr2[i13][i16] = new byte[f0Var10.size()][];
                for (int i17 = 0; i17 < f0Var10.size(); i17++) {
                    bArr2[i13][i16][i17] = ((z) f0Var10.c0(i17)).b0();
                }
            }
            f0 f0Var11 = (f0) f0Var6.c0(2);
            bArr3[i13] = new byte[f0Var11.size()][];
            for (int i18 = 0; i18 < f0Var11.size(); i18++) {
                bArr3[i13][i18] = ((z) f0Var11.c0(i18)).b0();
            }
            bArr4[i13] = ((z) f0Var6.c0(3)).b0();
            i13++;
            i10 = 0;
        }
        int length = this.f104542g.length - 1;
        this.f104543h = new a[length];
        int i19 = 0;
        while (i19 < length) {
            byte[] bArr5 = this.f104542g;
            int i20 = i19 + 1;
            this.f104543h[i19] = new a(bArr5[i19], bArr5[i20], c.f(bArr[i19]), c.f(bArr2[i19]), c.d(bArr3[i19]), c.b(bArr4[i19]));
            i19 = i20;
        }
    }

    public i(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, a[] aVarArr) {
        this.f104536a = new t(1);
        this.f104538c = c.c(sArr);
        this.f104539d = c.a(sArr2);
        this.f104540e = c.c(sArr3);
        this.f104541f = c.a(sArr4);
        this.f104542g = c.h(iArr);
        this.f104543h = aVarArr;
    }

    public static i L(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public short[] J() {
        return c.b(this.f104539d);
    }

    public short[] K() {
        return c.b(this.f104541f);
    }

    public short[][] Q() {
        return c.d(this.f104538c);
    }

    public short[][] S() {
        return c.d(this.f104540e);
    }

    public a[] T() {
        return this.f104543h;
    }

    public t V() {
        return this.f104536a;
    }

    public int[] W() {
        return c.g(this.f104542g);
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i();
        h hVar = this.f104536a;
        if (hVar == null) {
            hVar = this.f104537b;
        }
        iVar.a(hVar);
        org.bouncycastle.asn1.i iVar2 = new org.bouncycastle.asn1.i();
        for (byte[] f2Var : this.f104538c) {
            iVar2.a(new f2(f2Var));
        }
        iVar.a(new j2(iVar2));
        org.bouncycastle.asn1.i iVar3 = new org.bouncycastle.asn1.i();
        iVar3.a(new f2(this.f104539d));
        iVar.a(new j2(iVar3));
        org.bouncycastle.asn1.i iVar4 = new org.bouncycastle.asn1.i();
        for (byte[] f2Var2 : this.f104540e) {
            iVar4.a(new f2(f2Var2));
        }
        iVar.a(new j2(iVar4));
        org.bouncycastle.asn1.i iVar5 = new org.bouncycastle.asn1.i();
        iVar5.a(new f2(this.f104541f));
        iVar.a(new j2(iVar5));
        org.bouncycastle.asn1.i iVar6 = new org.bouncycastle.asn1.i();
        iVar6.a(new f2(this.f104542g));
        iVar.a(new j2(iVar6));
        org.bouncycastle.asn1.i iVar7 = new org.bouncycastle.asn1.i();
        for (int i10 = 0; i10 < this.f104543h.length; i10++) {
            org.bouncycastle.asn1.i iVar8 = new org.bouncycastle.asn1.i();
            byte[][][] e10 = c.e(this.f104543h[i10].a());
            org.bouncycastle.asn1.i iVar9 = new org.bouncycastle.asn1.i();
            for (int i11 = 0; i11 < e10.length; i11++) {
                org.bouncycastle.asn1.i iVar10 = new org.bouncycastle.asn1.i();
                for (byte[] f2Var3 : e10[i11]) {
                    iVar10.a(new f2(f2Var3));
                }
                iVar9.a(new j2(iVar10));
            }
            iVar8.a(new j2(iVar9));
            byte[][][] e11 = c.e(this.f104543h[i10].b());
            org.bouncycastle.asn1.i iVar11 = new org.bouncycastle.asn1.i();
            for (int i12 = 0; i12 < e11.length; i12++) {
                org.bouncycastle.asn1.i iVar12 = new org.bouncycastle.asn1.i();
                for (byte[] f2Var4 : e11[i12]) {
                    iVar12.a(new f2(f2Var4));
                }
                iVar11.a(new j2(iVar12));
            }
            iVar8.a(new j2(iVar11));
            byte[][] c10 = c.c(this.f104543h[i10].d());
            org.bouncycastle.asn1.i iVar13 = new org.bouncycastle.asn1.i();
            for (byte[] f2Var5 : c10) {
                iVar13.a(new f2(f2Var5));
            }
            iVar8.a(new j2(iVar13));
            iVar8.a(new f2(c.a(this.f104543h[i10].c())));
            iVar7.a(new j2(iVar8));
        }
        iVar.a(new j2(iVar7));
        return new j2(iVar);
    }
}

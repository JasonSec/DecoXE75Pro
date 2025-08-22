package org.bouncycastle.pqc.crypto.gmss;

import ap.a;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import java.util.Vector;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.y;

public class c implements d {

    /* renamed from: u  reason: collision with root package name */
    public static final String f101298u = "1.3.6.1.4.1.8301.3.1.3.3";

    /* renamed from: g  reason: collision with root package name */
    private a f101299g;

    /* renamed from: h  reason: collision with root package name */
    private s f101300h;

    /* renamed from: i  reason: collision with root package name */
    private byte[][] f101301i;

    /* renamed from: j  reason: collision with root package name */
    private byte[][] f101302j;

    /* renamed from: k  reason: collision with root package name */
    private byte[][] f101303k;

    /* renamed from: l  reason: collision with root package name */
    private a f101304l;

    /* renamed from: m  reason: collision with root package name */
    private int f101305m;

    /* renamed from: n  reason: collision with root package name */
    private int f101306n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f101307o = false;

    /* renamed from: p  reason: collision with root package name */
    private f f101308p;

    /* renamed from: q  reason: collision with root package name */
    private int[] f101309q;

    /* renamed from: r  reason: collision with root package name */
    private int[] f101310r;

    /* renamed from: s  reason: collision with root package name */
    private int[] f101311s;

    /* renamed from: t  reason: collision with root package name */
    private b f101312t;

    public c(a aVar) {
        this.f101304l = aVar;
        s sVar = aVar.get();
        this.f101300h = sVar;
        this.f101305m = sVar.e();
        this.f101299g = new a(this.f101300h);
    }

    private org.bouncycastle.crypto.c c() {
        int i10;
        int i11;
        if (!this.f101307o) {
            h();
        }
        int i12 = this.f101306n;
        byte[][][] bArr = new byte[i12][][];
        byte[][][] bArr2 = new byte[(i12 - 1)][][];
        n[][] nVarArr = new n[i12][];
        n[][] nVarArr2 = new n[(i12 - 1)][];
        Vector[] vectorArr = new Vector[i12];
        Vector[] vectorArr2 = new Vector[(i12 - 1)];
        Vector[][] vectorArr3 = new Vector[i12][];
        int i13 = 1;
        Vector[][] vectorArr4 = new Vector[(i12 - 1)][];
        int i14 = 0;
        while (true) {
            i10 = this.f101306n;
            if (i14 >= i10) {
                break;
            }
            int i15 = this.f101309q[i14];
            int[] iArr = new int[2];
            iArr[1] = this.f101305m;
            iArr[0] = i15;
            bArr[i14] = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
            int i16 = this.f101309q[i14];
            nVarArr[i14] = new n[(i16 - this.f101311s[i14])];
            if (i14 > 0) {
                int i17 = i14 - 1;
                int[] iArr2 = new int[2];
                iArr2[1] = this.f101305m;
                iArr2[0] = i16;
                bArr2[i17] = (byte[][]) Array.newInstance(Byte.TYPE, iArr2);
                nVarArr2[i17] = new n[(this.f101309q[i14] - this.f101311s[i14])];
            }
            vectorArr[i14] = new Vector();
            if (i14 > 0) {
                vectorArr2[i14 - 1] = new Vector();
            }
            i14++;
        }
        int[] iArr3 = new int[2];
        iArr3[1] = this.f101305m;
        iArr3[0] = i10;
        byte[][] bArr3 = (byte[][]) Array.newInstance(Byte.TYPE, iArr3);
        int[] iArr4 = new int[2];
        iArr4[1] = this.f101305m;
        iArr4[0] = this.f101306n - 1;
        int i18 = this.f101306n;
        byte[][] bArr4 = (byte[][]) Array.newInstance(Byte.TYPE, iArr4);
        int[] iArr5 = new int[2];
        iArr5[1] = this.f101305m;
        iArr5[0] = i18;
        byte[][] bArr5 = (byte[][]) Array.newInstance(Byte.TYPE, iArr5);
        int i19 = 0;
        while (true) {
            i11 = this.f101306n;
            if (i19 >= i11) {
                break;
            }
            System.arraycopy(this.f101301i[i19], 0, bArr5[i19], 0, this.f101305m);
            i19++;
            i13 = 1;
        }
        n[][] nVarArr3 = nVarArr2;
        int[] iArr6 = new int[2];
        iArr6[i13] = this.f101305m;
        iArr6[0] = i11 - i13;
        this.f101303k = (byte[][]) Array.newInstance(Byte.TYPE, iArr6);
        int i20 = this.f101306n - i13;
        while (i20 >= 0) {
            i d10 = i20 == this.f101306n - i13 ? d((byte[]) null, vectorArr[i20], bArr5[i20], i20) : d(bArr3[i20 + 1], vectorArr[i20], bArr5[i20], i20);
            int i21 = 0;
            while (i21 < this.f101309q[i20]) {
                System.arraycopy(d10.a()[i21], 0, bArr[i20][i21], 0, this.f101305m);
                i21++;
                vectorArr = vectorArr;
            }
            vectorArr3[i20] = d10.b();
            nVarArr[i20] = d10.g();
            System.arraycopy(d10.c(), 0, bArr3[i20], 0, this.f101305m);
            i20--;
            vectorArr = vectorArr;
            i13 = 1;
        }
        Vector[] vectorArr5 = vectorArr;
        int i22 = this.f101306n - 2;
        while (i22 >= 0) {
            int i23 = i22 + 1;
            i e10 = e(vectorArr2[i22], bArr5[i23], i23);
            int i24 = 0;
            while (i24 < this.f101309q[i23]) {
                System.arraycopy(e10.a()[i24], 0, bArr2[i22][i24], 0, this.f101305m);
                i24++;
                vectorArr3 = vectorArr3;
            }
            vectorArr4[i22] = e10.b();
            nVarArr3[i22] = e10.g();
            System.arraycopy(e10.c(), 0, bArr4[i22], 0, this.f101305m);
            System.arraycopy(bArr5[i23], 0, this.f101302j[i22], 0, this.f101305m);
            i22--;
            vectorArr3 = vectorArr3;
        }
        return new org.bouncycastle.crypto.c((org.bouncycastle.crypto.params.c) new h(bArr3[0], this.f101308p), (org.bouncycastle.crypto.params.c) new g(this.f101301i, this.f101302j, bArr, bArr2, nVarArr, nVarArr3, vectorArr5, vectorArr2, vectorArr3, vectorArr4, bArr4, this.f101303k, this.f101308p, this.f101304l));
    }

    private i d(byte[] bArr, Vector vector, byte[] bArr2, int i10) {
        byte[] bArr3;
        int i11 = this.f101305m;
        byte[] bArr4 = new byte[i11];
        byte[] bArr5 = new byte[i11];
        byte[] c10 = this.f101299g.c(bArr2);
        i iVar = new i(this.f101309q[i10], this.f101311s[i10], this.f101304l);
        iVar.h(vector);
        if (i10 == this.f101306n - 1) {
            bArr3 = new ap.d(c10, this.f101304l.get(), this.f101310r[i10]).c();
        } else {
            this.f101303k[i10] = new ap.d(c10, this.f101304l.get(), this.f101310r[i10]).d(bArr);
            bArr3 = new ap.c(this.f101304l.get(), this.f101310r[i10]).a(bArr, this.f101303k[i10]);
        }
        iVar.j(bArr3);
        int i12 = 3;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            int i15 = this.f101309q[i10];
            if (i14 >= (1 << i15)) {
                break;
            }
            if (i14 == i12 && i13 < i15 - this.f101311s[i10]) {
                iVar.i(bArr2, i13);
                i12 *= 2;
                i13++;
            }
            iVar.j(new ap.d(this.f101299g.c(bArr2), this.f101304l.get(), this.f101310r[i10]).c());
            i14++;
        }
        if (iVar.l()) {
            return iVar;
        }
        System.err.println("Baum noch nicht fertig konstruiert!!!");
        return null;
    }

    private i e(Vector vector, byte[] bArr, int i10) {
        byte[] bArr2 = new byte[this.f101306n];
        i iVar = new i(this.f101309q[i10], this.f101311s[i10], this.f101304l);
        iVar.h(vector);
        int i11 = 3;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = this.f101309q[i10];
            if (i12 >= (1 << i14)) {
                break;
            }
            if (i12 == i11 && i13 < i14 - this.f101311s[i10]) {
                iVar.i(bArr, i13);
                i11 *= 2;
                i13++;
            }
            iVar.j(new ap.d(this.f101299g.c(bArr), this.f101304l.get(), this.f101310r[i10]).c());
            i12++;
        }
        if (iVar.l()) {
            return iVar;
        }
        System.err.println("N�chster Baum noch nicht fertig konstruiert!!!");
        return null;
    }

    private void h() {
        g(new b((SecureRandom) null, new f(4, new int[]{10, 10, 10, 10}, new int[]{3, 3, 3, 3}, new int[]{2, 2, 2, 2})));
    }

    public void a(y yVar) {
        g(yVar);
    }

    public org.bouncycastle.crypto.c b() {
        return c();
    }

    public void f(int i10, SecureRandom secureRandom) {
        b bVar;
        if (i10 <= 10) {
            bVar = new b(secureRandom, new f(1, new int[]{10}, new int[]{3}, new int[]{2}));
        } else {
            bVar = i10 <= 20 ? new b(secureRandom, new f(2, new int[]{10, 10}, new int[]{5, 4}, new int[]{2, 2})) : new b(secureRandom, new f(4, new int[]{10, 10, 10, 10}, new int[]{9, 9, 9, 3}, new int[]{2, 2, 2, 2}));
        }
        g(bVar);
    }

    public void g(y yVar) {
        b bVar = (b) yVar;
        this.f101312t = bVar;
        f fVar = new f(bVar.c().c(), this.f101312t.c().a(), this.f101312t.c().d(), this.f101312t.c().b());
        this.f101308p = fVar;
        this.f101306n = fVar.c();
        this.f101309q = this.f101308p.a();
        this.f101310r = this.f101308p.d();
        this.f101311s = this.f101308p.b();
        int i10 = this.f101306n;
        int[] iArr = new int[2];
        iArr[1] = this.f101305m;
        iArr[0] = i10;
        this.f101301i = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        int[] iArr2 = new int[2];
        iArr2[1] = this.f101305m;
        iArr2[0] = this.f101306n - 1;
        this.f101302j = (byte[][]) Array.newInstance(Byte.TYPE, iArr2);
        SecureRandom a10 = yVar.a();
        for (int i11 = 0; i11 < this.f101306n; i11++) {
            a10.nextBytes(this.f101301i[i11]);
            this.f101299g.c(this.f101301i[i11]);
        }
        this.f101307o = true;
    }
}

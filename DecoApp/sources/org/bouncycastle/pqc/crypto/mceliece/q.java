package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.a0;
import org.bouncycastle.pqc.math.linearalgebra.e;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.s;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;

public class q extends m {

    /* renamed from: c  reason: collision with root package name */
    private String f101604c;

    /* renamed from: d  reason: collision with root package name */
    private int f101605d;

    /* renamed from: e  reason: collision with root package name */
    private int f101606e;

    /* renamed from: f  reason: collision with root package name */
    private h f101607f;

    /* renamed from: g  reason: collision with root package name */
    private y f101608g;

    /* renamed from: h  reason: collision with root package name */
    private e f101609h;

    /* renamed from: i  reason: collision with root package name */
    private x f101610i;

    /* renamed from: j  reason: collision with root package name */
    private x f101611j;

    /* renamed from: k  reason: collision with root package name */
    private e f101612k;

    /* renamed from: l  reason: collision with root package name */
    private y[] f101613l;

    public q(int i10, int i11, h hVar, y yVar, x xVar, x xVar2, e eVar) {
        super(true, (o) null);
        this.f101606e = i11;
        this.f101605d = i10;
        this.f101607f = hVar;
        this.f101608g = yVar;
        this.f101609h = eVar;
        this.f101610i = xVar;
        this.f101611j = xVar2;
        this.f101612k = s.b(hVar, yVar);
        this.f101613l = new a0(hVar, yVar).c();
    }

    public q(int i10, int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[][] bArr7) {
        super(true, (o) null);
        this.f101605d = i10;
        this.f101606e = i11;
        h hVar = new h(bArr);
        this.f101607f = hVar;
        this.f101608g = new y(hVar, bArr2);
        this.f101609h = new e(bArr3);
        this.f101610i = new x(bArr4);
        this.f101611j = new x(bArr5);
        this.f101612k = new e(bArr6);
        this.f101613l = new y[bArr7.length];
        for (int i12 = 0; i12 < bArr7.length; i12++) {
            this.f101613l[i12] = new y(this.f101607f, bArr7[i12]);
        }
    }

    public h g() {
        return this.f101607f;
    }

    public y h() {
        return this.f101608g;
    }

    public e i() {
        return this.f101612k;
    }

    public int j() {
        return this.f101606e;
    }

    public int k() {
        return this.f101605d;
    }

    public x l() {
        return this.f101610i;
    }

    public x m() {
        return this.f101611j;
    }

    public y[] n() {
        return this.f101613l;
    }

    public e o() {
        return this.f101609h;
    }
}

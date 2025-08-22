package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.a0;
import org.bouncycastle.pqc.math.linearalgebra.e;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.s;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;

public class g extends d {

    /* renamed from: c  reason: collision with root package name */
    private int f101541c;

    /* renamed from: d  reason: collision with root package name */
    private int f101542d;

    /* renamed from: e  reason: collision with root package name */
    private h f101543e;

    /* renamed from: f  reason: collision with root package name */
    private y f101544f;

    /* renamed from: g  reason: collision with root package name */
    private x f101545g;

    /* renamed from: h  reason: collision with root package name */
    private e f101546h;

    /* renamed from: i  reason: collision with root package name */
    private y[] f101547i;

    public g(int i10, int i11, h hVar, y yVar, e eVar, x xVar, String str) {
        super(true, str);
        this.f101541c = i10;
        this.f101542d = i11;
        this.f101543e = hVar;
        this.f101544f = yVar;
        this.f101546h = eVar;
        this.f101545g = xVar;
        this.f101547i = new a0(hVar, yVar).c();
    }

    public g(int i10, int i11, h hVar, y yVar, x xVar, String str) {
        this(i10, i11, hVar, yVar, s.b(hVar, yVar), xVar, str);
    }

    public h g() {
        return this.f101543e;
    }

    public y h() {
        return this.f101544f;
    }

    public e i() {
        return this.f101546h;
    }

    public int j() {
        return this.f101542d;
    }

    public int k() {
        return this.f101541c;
    }

    public x l() {
        return this.f101545g;
    }

    public y[] m() {
        return this.f101547i;
    }

    public int n() {
        return this.f101544f.n();
    }
}

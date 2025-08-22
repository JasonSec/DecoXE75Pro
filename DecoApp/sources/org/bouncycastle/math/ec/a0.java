package org.bouncycastle.math.ec;

public class a0 implements q {

    /* renamed from: a  reason: collision with root package name */
    volatile int f99831a = 4;

    /* renamed from: b  reason: collision with root package name */
    protected int f99832b = -1;

    /* renamed from: c  reason: collision with root package name */
    protected i[] f99833c = null;

    /* renamed from: d  reason: collision with root package name */
    protected i[] f99834d = null;

    /* renamed from: e  reason: collision with root package name */
    protected i f99835e = null;

    /* renamed from: f  reason: collision with root package name */
    protected int f99836f = -1;

    /* access modifiers changed from: package-private */
    public int a() {
        int i10 = this.f99831a;
        if (i10 <= 0) {
            return i10;
        }
        int i11 = i10 - 1;
        this.f99831a = i11;
        return i11;
    }

    public int b() {
        return this.f99832b;
    }

    public i[] c() {
        return this.f99833c;
    }

    public i[] d() {
        return this.f99834d;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f99831a;
    }

    public i f() {
        return this.f99835e;
    }

    public int g() {
        return this.f99836f;
    }

    public boolean h() {
        return this.f99831a <= 0;
    }

    public void i(int i10) {
        this.f99832b = i10;
    }

    public void j(i[] iVarArr) {
        this.f99833c = iVarArr;
    }

    public void k(i[] iVarArr) {
        this.f99834d = iVarArr;
    }

    /* access modifiers changed from: package-private */
    public void l(int i10) {
        this.f99831a = i10;
    }

    public void m(i iVar) {
        this.f99835e = iVar;
    }

    public void n(int i10) {
        this.f99836f = i10;
    }
}

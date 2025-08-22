package com.scwang.smart.refresh.layout.constant;

public class a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f28014c;

    /* renamed from: d  reason: collision with root package name */
    public static final a f28015d;

    /* renamed from: e  reason: collision with root package name */
    public static final a f28016e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f28017f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f28018g;

    /* renamed from: h  reason: collision with root package name */
    public static final a f28019h;

    /* renamed from: i  reason: collision with root package name */
    public static final a f28020i;

    /* renamed from: j  reason: collision with root package name */
    public static final a f28021j;

    /* renamed from: k  reason: collision with root package name */
    public static final a f28022k;

    /* renamed from: l  reason: collision with root package name */
    public static final a f28023l;

    /* renamed from: m  reason: collision with root package name */
    public static final a f28024m;

    /* renamed from: n  reason: collision with root package name */
    public static final a f28025n;

    /* renamed from: o  reason: collision with root package name */
    public static final a[] f28026o;

    /* renamed from: a  reason: collision with root package name */
    public final int f28027a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f28028b;

    static {
        a aVar = new a(0, false);
        f28014c = aVar;
        a aVar2 = new a(1, true);
        f28015d = aVar2;
        a aVar3 = new a(2, false);
        f28016e = aVar3;
        a aVar4 = new a(3, true);
        f28017f = aVar4;
        a aVar5 = new a(4, false);
        f28018g = aVar5;
        a aVar6 = new a(5, true);
        f28019h = aVar6;
        a aVar7 = new a(6, false);
        f28020i = aVar7;
        a aVar8 = new a(7, true);
        f28021j = aVar8;
        a aVar9 = new a(8, false);
        f28022k = aVar9;
        a aVar10 = new a(9, true);
        f28023l = aVar10;
        a aVar11 = new a(10, false);
        f28024m = aVar11;
        a aVar12 = new a(10, true);
        f28025n = aVar12;
        f28026o = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12};
    }

    private a(int i10, boolean z10) {
        this.f28027a = i10;
        this.f28028b = z10;
    }

    public boolean a(a aVar) {
        int i10 = this.f28027a;
        int i11 = aVar.f28027a;
        return i10 < i11 || ((!this.f28028b || f28023l == this) && i10 == i11);
    }

    public a b() {
        return !this.f28028b ? f28026o[this.f28027a + 1] : this;
    }

    public a c() {
        if (!this.f28028b) {
            return this;
        }
        a aVar = f28026o[this.f28027a - 1];
        return !aVar.f28028b ? aVar : f28014c;
    }
}

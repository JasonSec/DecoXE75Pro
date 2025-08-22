package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class b {

    /* renamed from: a  reason: collision with root package name */
    int f21550a = Integer.MAX_VALUE;

    /* renamed from: b  reason: collision with root package name */
    int f21551b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    int f21552c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    int f21553d = Integer.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    int f21554e;

    /* renamed from: f  reason: collision with root package name */
    int f21555f;

    /* renamed from: g  reason: collision with root package name */
    int f21556g;

    /* renamed from: h  reason: collision with root package name */
    int f21557h;

    /* renamed from: i  reason: collision with root package name */
    int f21558i;

    /* renamed from: j  reason: collision with root package name */
    float f21559j;

    /* renamed from: k  reason: collision with root package name */
    float f21560k;

    /* renamed from: l  reason: collision with root package name */
    int f21561l;

    /* renamed from: m  reason: collision with root package name */
    int f21562m;

    /* renamed from: n  reason: collision with root package name */
    List<Integer> f21563n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    int f21564o;

    /* renamed from: p  reason: collision with root package name */
    int f21565p;

    /* renamed from: q  reason: collision with root package name */
    boolean f21566q;

    /* renamed from: r  reason: collision with root package name */
    boolean f21567r;

    b() {
    }

    public int a() {
        return this.f21556g;
    }

    public int b() {
        return this.f21564o;
    }

    public int c() {
        return this.f21557h;
    }

    public int d() {
        return this.f21557h - this.f21558i;
    }

    public int e() {
        return this.f21554e;
    }

    public float f() {
        return this.f21559j;
    }

    public float g() {
        return this.f21560k;
    }

    /* access modifiers changed from: package-private */
    public void h(View view, int i10, int i11, int i12, int i13) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f21550a = Math.min(this.f21550a, (view.getLeft() - flexItem.J2()) - i10);
        this.f21551b = Math.min(this.f21551b, (view.getTop() - flexItem.C()) - i11);
        this.f21552c = Math.max(this.f21552c, view.getRight() + flexItem.C3() + i12);
        this.f21553d = Math.max(this.f21553d, view.getBottom() + flexItem.F2() + i13);
    }
}

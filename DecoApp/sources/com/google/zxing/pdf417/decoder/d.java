package com.google.zxing.pdf417.decoder;

import com.amazon.identity.auth.device.datastore.a;

final class d {

    /* renamed from: f  reason: collision with root package name */
    private static final int f27430f = -1;

    /* renamed from: a  reason: collision with root package name */
    private final int f27431a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27432b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27433c;

    /* renamed from: d  reason: collision with root package name */
    private final int f27434d;

    /* renamed from: e  reason: collision with root package name */
    private int f27435e = -1;

    d(int i10, int i11, int i12, int i13) {
        this.f27431a = i10;
        this.f27432b = i11;
        this.f27433c = i12;
        this.f27434d = i13;
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f27433c;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f27432b;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f27435e;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f27431a;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f27434d;
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f27432b - this.f27431a;
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        return h(this.f27435e);
    }

    /* access modifiers changed from: package-private */
    public boolean h(int i10) {
        return i10 != -1 && this.f27433c == (i10 % 3) * 3;
    }

    /* access modifiers changed from: package-private */
    public void i(int i10) {
        this.f27435e = i10;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        this.f27435e = ((this.f27434d / 30) * 3) + (this.f27433c / 3);
    }

    public String toString() {
        return this.f27435e + a.f17691i + this.f27434d;
    }
}

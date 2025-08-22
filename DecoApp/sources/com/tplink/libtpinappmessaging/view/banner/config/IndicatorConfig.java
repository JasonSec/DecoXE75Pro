package com.tplink.libtpinappmessaging.view.banner.config;

import androidx.annotation.ColorInt;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class IndicatorConfig {

    /* renamed from: a  reason: collision with root package name */
    private int f55849a;

    /* renamed from: b  reason: collision with root package name */
    private int f55850b;

    /* renamed from: c  reason: collision with root package name */
    private int f55851c = 1;

    /* renamed from: d  reason: collision with root package name */
    private int f55852d = ed.a.f66058i;

    /* renamed from: e  reason: collision with root package name */
    private int f55853e = ed.a.f66056g;

    /* renamed from: f  reason: collision with root package name */
    private int f55854f = ed.a.f66057h;
    @ColorInt

    /* renamed from: g  reason: collision with root package name */
    private int f55855g = ed.a.f66054e;
    @ColorInt

    /* renamed from: h  reason: collision with root package name */
    private int f55856h = ed.a.f66055f;

    /* renamed from: i  reason: collision with root package name */
    private int f55857i = ed.a.f66061l;

    /* renamed from: j  reason: collision with root package name */
    private int f55858j = ed.a.f66060k;

    /* renamed from: k  reason: collision with root package name */
    private a f55859k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f55860l = true;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
        public static final int CENTER = 1;
        public static final int LEFT = 0;
        public static final int RIGHT = 2;
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f55861a;

        /* renamed from: b  reason: collision with root package name */
        public int f55862b;

        /* renamed from: c  reason: collision with root package name */
        public int f55863c;

        /* renamed from: d  reason: collision with root package name */
        public int f55864d;

        public a() {
            this(ed.a.f66059j);
        }

        public a(int i10) {
            this(i10, i10, i10, i10);
        }

        public a(int i10, int i11, int i12, int i13) {
            this.f55861a = i10;
            this.f55862b = i11;
            this.f55863c = i12;
            this.f55864d = i13;
        }
    }

    public int a() {
        return this.f55850b;
    }

    public int b() {
        return this.f55851c;
    }

    public int c() {
        return this.f55858j;
    }

    public int d() {
        return this.f55849a;
    }

    public int e() {
        return this.f55852d;
    }

    public a f() {
        if (this.f55859k == null) {
            s(new a());
        }
        return this.f55859k;
    }

    public int g() {
        return this.f55855g;
    }

    public int h() {
        return this.f55853e;
    }

    public int i() {
        return this.f55857i;
    }

    public int j() {
        return this.f55856h;
    }

    public int k() {
        return this.f55854f;
    }

    public boolean l() {
        return this.f55860l;
    }

    public IndicatorConfig m(boolean z10) {
        this.f55860l = z10;
        return this;
    }

    public IndicatorConfig n(int i10) {
        this.f55850b = i10;
        return this;
    }

    public IndicatorConfig o(int i10) {
        this.f55851c = i10;
        return this;
    }

    public IndicatorConfig p(int i10) {
        this.f55858j = i10;
        return this;
    }

    public IndicatorConfig q(int i10) {
        this.f55849a = i10;
        return this;
    }

    public IndicatorConfig r(int i10) {
        this.f55852d = i10;
        return this;
    }

    public IndicatorConfig s(a aVar) {
        this.f55859k = aVar;
        return this;
    }

    public IndicatorConfig t(int i10) {
        this.f55855g = i10;
        return this;
    }

    public IndicatorConfig u(int i10) {
        this.f55853e = i10;
        return this;
    }

    public IndicatorConfig v(int i10) {
        this.f55857i = i10;
        return this;
    }

    public IndicatorConfig w(int i10) {
        this.f55856h = i10;
        return this;
    }

    public IndicatorConfig x(int i10) {
        this.f55854f = i10;
        return this;
    }
}

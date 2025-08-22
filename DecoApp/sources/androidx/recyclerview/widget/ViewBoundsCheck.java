package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

class ViewBoundsCheck {

    /* renamed from: c  reason: collision with root package name */
    static final int f13285c = 1;

    /* renamed from: d  reason: collision with root package name */
    static final int f13286d = 2;

    /* renamed from: e  reason: collision with root package name */
    static final int f13287e = 4;

    /* renamed from: f  reason: collision with root package name */
    static final int f13288f = 0;

    /* renamed from: g  reason: collision with root package name */
    static final int f13289g = 1;

    /* renamed from: h  reason: collision with root package name */
    static final int f13290h = 2;

    /* renamed from: i  reason: collision with root package name */
    static final int f13291i = 4;

    /* renamed from: j  reason: collision with root package name */
    static final int f13292j = 4;

    /* renamed from: k  reason: collision with root package name */
    static final int f13293k = 16;

    /* renamed from: l  reason: collision with root package name */
    static final int f13294l = 32;

    /* renamed from: m  reason: collision with root package name */
    static final int f13295m = 64;

    /* renamed from: n  reason: collision with root package name */
    static final int f13296n = 8;

    /* renamed from: o  reason: collision with root package name */
    static final int f13297o = 256;

    /* renamed from: p  reason: collision with root package name */
    static final int f13298p = 512;

    /* renamed from: q  reason: collision with root package name */
    static final int f13299q = 1024;

    /* renamed from: r  reason: collision with root package name */
    static final int f13300r = 12;

    /* renamed from: s  reason: collision with root package name */
    static final int f13301s = 4096;

    /* renamed from: t  reason: collision with root package name */
    static final int f13302t = 8192;

    /* renamed from: u  reason: collision with root package name */
    static final int f13303u = 16384;

    /* renamed from: v  reason: collision with root package name */
    static final int f13304v = 7;

    /* renamed from: a  reason: collision with root package name */
    final b f13305a;

    /* renamed from: b  reason: collision with root package name */
    a f13306b = new a();

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f13307a = 0;

        /* renamed from: b  reason: collision with root package name */
        int f13308b;

        /* renamed from: c  reason: collision with root package name */
        int f13309c;

        /* renamed from: d  reason: collision with root package name */
        int f13310d;

        /* renamed from: e  reason: collision with root package name */
        int f13311e;

        a() {
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            this.f13307a = i10 | this.f13307a;
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            int i10 = this.f13307a;
            if ((i10 & 7) != 0 && (i10 & (c(this.f13310d, this.f13308b) << 0)) == 0) {
                return false;
            }
            int i11 = this.f13307a;
            if ((i11 & 112) != 0 && (i11 & (c(this.f13310d, this.f13309c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f13307a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f13311e, this.f13308b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f13307a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f13311e, this.f13309c) << 12)) != 0;
        }

        /* access modifiers changed from: package-private */
        public int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.f13307a = 0;
        }

        /* access modifiers changed from: package-private */
        public void e(int i10, int i11, int i12, int i13) {
            this.f13308b = i10;
            this.f13309c = i11;
            this.f13310d = i12;
            this.f13311e = i13;
        }
    }

    interface b {
        View a(int i10);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    ViewBoundsCheck(b bVar) {
        this.f13305a = bVar;
    }

    /* access modifiers changed from: package-private */
    public View a(int i10, int i11, int i12, int i13) {
        int c10 = this.f13305a.c();
        int d10 = this.f13305a.d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View a10 = this.f13305a.a(i10);
            this.f13306b.e(c10, d10, this.f13305a.b(a10), this.f13305a.e(a10));
            if (i12 != 0) {
                this.f13306b.d();
                this.f13306b.a(i12);
                if (this.f13306b.b()) {
                    return a10;
                }
            }
            if (i13 != 0) {
                this.f13306b.d();
                this.f13306b.a(i13);
                if (this.f13306b.b()) {
                    view = a10;
                }
            }
            i10 += i14;
        }
        return view;
    }

    /* access modifiers changed from: package-private */
    public boolean b(View view, int i10) {
        this.f13306b.e(this.f13305a.c(), this.f13305a.d(), this.f13305a.b(view), this.f13305a.e(view));
        if (i10 == 0) {
            return false;
        }
        this.f13306b.d();
        this.f13306b.a(i10);
        return this.f13306b.b();
    }
}

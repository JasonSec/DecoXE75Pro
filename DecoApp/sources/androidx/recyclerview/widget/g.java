package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

class g {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f13427d = false;

    /* renamed from: e  reason: collision with root package name */
    private static final String f13428e = "ChildrenHelper";

    /* renamed from: a  reason: collision with root package name */
    final b f13429a;

    /* renamed from: b  reason: collision with root package name */
    final a f13430b = new a();

    /* renamed from: c  reason: collision with root package name */
    final List<View> f13431c = new ArrayList();

    static class a {

        /* renamed from: c  reason: collision with root package name */
        static final int f13432c = 64;

        /* renamed from: d  reason: collision with root package name */
        static final long f13433d = Long.MIN_VALUE;

        /* renamed from: a  reason: collision with root package name */
        long f13434a = 0;

        /* renamed from: b  reason: collision with root package name */
        a f13435b;

        a() {
        }

        private void c() {
            if (this.f13435b == null) {
                this.f13435b = new a();
            }
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            if (i10 >= 64) {
                a aVar = this.f13435b;
                if (aVar != null) {
                    aVar.a(i10 - 64);
                    return;
                }
                return;
            }
            this.f13434a &= ~(1 << i10);
        }

        /* access modifiers changed from: package-private */
        public int b(int i10) {
            a aVar = this.f13435b;
            return aVar == null ? i10 >= 64 ? Long.bitCount(this.f13434a) : Long.bitCount(this.f13434a & ((1 << i10) - 1)) : i10 < 64 ? Long.bitCount(this.f13434a & ((1 << i10) - 1)) : aVar.b(i10 - 64) + Long.bitCount(this.f13434a);
        }

        /* access modifiers changed from: package-private */
        public boolean d(int i10) {
            if (i10 < 64) {
                return (this.f13434a & (1 << i10)) != 0;
            }
            c();
            return this.f13435b.d(i10 - 64);
        }

        /* access modifiers changed from: package-private */
        public void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f13435b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f13434a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f13434a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f13435b != null) {
                c();
                this.f13435b.e(0, z11);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f13435b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f13434a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f13434a = j12;
            long j13 = j10 - 1;
            this.f13434a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f13435b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f13435b.f(0);
            }
            return z10;
        }

        /* access modifiers changed from: package-private */
        public void g() {
            this.f13434a = 0;
            a aVar = this.f13435b;
            if (aVar != null) {
                aVar.g();
            }
        }

        /* access modifiers changed from: package-private */
        public void h(int i10) {
            if (i10 >= 64) {
                c();
                this.f13435b.h(i10 - 64);
                return;
            }
            this.f13434a |= 1 << i10;
        }

        public String toString() {
            if (this.f13435b == null) {
                return Long.toBinaryString(this.f13434a);
            }
            return this.f13435b.toString() + "xx" + Long.toBinaryString(this.f13434a);
        }
    }

    interface b {
        View a(int i10);

        void addView(View view, int i10);

        void b(View view);

        int c();

        RecyclerView.a0 d(View view);

        void e(int i10);

        int f(View view);

        void g(View view);

        void h(View view, int i10, ViewGroup.LayoutParams layoutParams);

        void removeAllViews();

        void removeViewAt(int i10);
    }

    g(b bVar) {
        this.f13429a = bVar;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int c10 = this.f13429a.c();
        int i11 = i10;
        while (i11 < c10) {
            int b10 = i10 - (i11 - this.f13430b.b(i11));
            if (b10 == 0) {
                while (this.f13430b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += b10;
        }
        return -1;
    }

    private void l(View view) {
        this.f13431c.add(view);
        this.f13429a.b(view);
    }

    private boolean t(View view) {
        if (!this.f13431c.remove(view)) {
            return false;
        }
        this.f13429a.g(view);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void a(View view, int i10, boolean z10) {
        int c10 = i10 < 0 ? this.f13429a.c() : h(i10);
        this.f13430b.e(c10, z10);
        if (z10) {
            l(view);
        }
        this.f13429a.addView(view, c10);
    }

    /* access modifiers changed from: package-private */
    public void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    /* access modifiers changed from: package-private */
    public void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int c10 = i10 < 0 ? this.f13429a.c() : h(i10);
        this.f13430b.e(c10, z10);
        if (z10) {
            l(view);
        }
        this.f13429a.h(view, c10, layoutParams);
    }

    /* access modifiers changed from: package-private */
    public void d(int i10) {
        int h10 = h(i10);
        this.f13430b.f(h10);
        this.f13429a.e(h10);
    }

    /* access modifiers changed from: package-private */
    public View e(int i10) {
        int size = this.f13431c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f13431c.get(i11);
            RecyclerView.a0 d10 = this.f13429a.d(view);
            if (d10.p() == i10 && !d10.y() && !d10.A()) {
                return view;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public View f(int i10) {
        return this.f13429a.a(h(i10));
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f13429a.c() - this.f13431c.size();
    }

    /* access modifiers changed from: package-private */
    public View i(int i10) {
        return this.f13429a.a(i10);
    }

    /* access modifiers changed from: package-private */
    public int j() {
        return this.f13429a.c();
    }

    /* access modifiers changed from: package-private */
    public void k(View view) {
        int f10 = this.f13429a.f(view);
        if (f10 >= 0) {
            this.f13430b.h(f10);
            l(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* access modifiers changed from: package-private */
    public int m(View view) {
        int f10 = this.f13429a.f(view);
        if (f10 != -1 && !this.f13430b.d(f10)) {
            return f10 - this.f13430b.b(f10);
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public boolean n(View view) {
        return this.f13431c.contains(view);
    }

    /* access modifiers changed from: package-private */
    public void o() {
        this.f13430b.g();
        for (int size = this.f13431c.size() - 1; size >= 0; size--) {
            this.f13429a.g(this.f13431c.get(size));
            this.f13431c.remove(size);
        }
        this.f13429a.removeAllViews();
    }

    /* access modifiers changed from: package-private */
    public void p(View view) {
        int f10 = this.f13429a.f(view);
        if (f10 >= 0) {
            if (this.f13430b.f(f10)) {
                t(view);
            }
            this.f13429a.removeViewAt(f10);
        }
    }

    /* access modifiers changed from: package-private */
    public void q(int i10) {
        int h10 = h(i10);
        View a10 = this.f13429a.a(h10);
        if (a10 != null) {
            if (this.f13430b.f(h10)) {
                t(a10);
            }
            this.f13429a.removeViewAt(h10);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean r(View view) {
        int f10 = this.f13429a.f(view);
        if (f10 == -1) {
            t(view);
            return true;
        } else if (!this.f13430b.d(f10)) {
            return false;
        } else {
            this.f13430b.f(f10);
            t(view);
            this.f13429a.removeViewAt(f10);
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public void s(View view) {
        int f10 = this.f13429a.f(view);
        if (f10 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f13430b.d(f10)) {
            this.f13430b.a(f10);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f13430b.toString() + ", hidden list:" + this.f13431c.size();
    }
}

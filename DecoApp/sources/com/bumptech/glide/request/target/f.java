package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.i;
import com.bumptech.glide.request.e;
import com.bumptech.glide.util.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class f<T extends View, Z> implements p<Z> {

    /* renamed from: f  reason: collision with root package name */
    private static final String f19727f = "CustomViewTarget";
    @IdRes

    /* renamed from: g  reason: collision with root package name */
    private static final int f19728g = i.h.glide_custom_view_target_tag;

    /* renamed from: a  reason: collision with root package name */
    private final b f19729a;

    /* renamed from: b  reason: collision with root package name */
    protected final T f19730b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnAttachStateChangeListener f19731c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f19732d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f19733e;

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        public void onViewAttachedToWindow(View view) {
            f.this.p();
        }

        public void onViewDetachedFromWindow(View view) {
            f.this.o();
        }
    }

    @VisibleForTesting
    static final class b {

        /* renamed from: e  reason: collision with root package name */
        private static final int f19735e = 0;
        @VisibleForTesting
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        static Integer f19736f;

        /* renamed from: a  reason: collision with root package name */
        private final View f19737a;

        /* renamed from: b  reason: collision with root package name */
        private final List<o> f19738b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        boolean f19739c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private a f19740d;

        private static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a  reason: collision with root package name */
            private final WeakReference<b> f19741a;

            a(@NonNull b bVar) {
                this.f19741a = new WeakReference<>(bVar);
            }

            public boolean onPreDraw() {
                if (Log.isLoggable(f.f19727f, 2)) {
                    Log.v(f.f19727f, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f19741a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        b(@NonNull View view) {
            this.f19737a = view;
        }

        private static int c(@NonNull Context context) {
            if (f19736f == null) {
                Display defaultDisplay = ((WindowManager) m.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f19736f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f19736f.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f19739c && this.f19737a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f19737a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable(f.f19727f, 4)) {
                Log.i(f.f19727f, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f19737a.getContext());
        }

        private int f() {
            int paddingTop = this.f19737a.getPaddingTop() + this.f19737a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f19737a.getLayoutParams();
            return e(this.f19737a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f19737a.getPaddingLeft() + this.f19737a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f19737a.getLayoutParams();
            return e(this.f19737a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it2 = new ArrayList(this.f19738b).iterator();
            while (it2.hasNext()) {
                ((o) it2.next()).e(i10, i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (!this.f19738b.isEmpty()) {
                int g10 = g();
                int f10 = f();
                if (i(g10, f10)) {
                    j(g10, f10);
                    b();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            ViewTreeObserver viewTreeObserver = this.f19737a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f19740d);
            }
            this.f19740d = null;
            this.f19738b.clear();
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull o oVar) {
            int g10 = g();
            int f10 = f();
            if (i(g10, f10)) {
                oVar.e(g10, f10);
                return;
            }
            if (!this.f19738b.contains(oVar)) {
                this.f19738b.add(oVar);
            }
            if (this.f19740d == null) {
                ViewTreeObserver viewTreeObserver = this.f19737a.getViewTreeObserver();
                a aVar = new a(this);
                this.f19740d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* access modifiers changed from: package-private */
        public void k(@NonNull o oVar) {
            this.f19738b.remove(oVar);
        }
    }

    public f(@NonNull T t10) {
        this.f19730b = (View) m.d(t10);
        this.f19729a = new b(t10);
    }

    @Nullable
    private Object c() {
        return this.f19730b.getTag(f19728g);
    }

    private void e() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f19731c;
        if (onAttachStateChangeListener != null && !this.f19733e) {
            this.f19730b.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f19733e = true;
        }
    }

    private void f() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f19731c;
        if (onAttachStateChangeListener != null && this.f19733e) {
            this.f19730b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f19733e = false;
        }
    }

    private void r(@Nullable Object obj) {
        this.f19730b.setTag(f19728g, obj);
    }

    public final void a(@NonNull o oVar) {
        this.f19729a.k(oVar);
    }

    @NonNull
    public final f<T, Z> b() {
        if (this.f19731c != null) {
            return this;
        }
        this.f19731c = new a();
        e();
        return this;
    }

    @NonNull
    public final T d() {
        return this.f19730b;
    }

    /* access modifiers changed from: protected */
    public abstract void g(@Nullable Drawable drawable);

    public final void h(@Nullable Drawable drawable) {
        e();
        l(drawable);
    }

    @Nullable
    public final e i() {
        Object c10 = c();
        if (c10 == null) {
            return null;
        }
        if (c10 instanceof e) {
            return (e) c10;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    public final void j(@Nullable Drawable drawable) {
        this.f19729a.b();
        g(drawable);
        if (!this.f19732d) {
            f();
        }
    }

    /* access modifiers changed from: protected */
    public void l(@Nullable Drawable drawable) {
    }

    public final void m(@Nullable e eVar) {
        r(eVar);
    }

    /* access modifiers changed from: package-private */
    public final void o() {
        e i10 = i();
        if (i10 != null) {
            this.f19732d = true;
            i10.clear();
            this.f19732d = false;
        }
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    /* access modifiers changed from: package-private */
    public final void p() {
        e i10 = i();
        if (i10 != null && i10.f()) {
            i10.d();
        }
    }

    public final void q(@NonNull o oVar) {
        this.f19729a.d(oVar);
    }

    @Deprecated
    public final f<T, Z> s(@IdRes int i10) {
        return this;
    }

    @NonNull
    public final f<T, Z> t() {
        this.f19729a.f19739c = true;
        return this;
    }

    public String toString() {
        return "Target for: " + this.f19730b;
    }
}

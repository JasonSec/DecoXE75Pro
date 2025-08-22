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
import androidx.annotation.CallSuper;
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

@Deprecated
public abstract class r<T extends View, Z> extends b<Z> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f19764g = "ViewTarget";

    /* renamed from: h  reason: collision with root package name */
    private static boolean f19765h;

    /* renamed from: i  reason: collision with root package name */
    private static int f19766i = i.h.glide_custom_view_target_tag;

    /* renamed from: b  reason: collision with root package name */
    protected final T f19767b;

    /* renamed from: c  reason: collision with root package name */
    private final b f19768c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnAttachStateChangeListener f19769d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f19770e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f19771f;

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        public void onViewAttachedToWindow(View view) {
            r.this.o();
        }

        public void onViewDetachedFromWindow(View view) {
            r.this.l();
        }
    }

    @VisibleForTesting
    static final class b {

        /* renamed from: e  reason: collision with root package name */
        private static final int f19773e = 0;
        @VisibleForTesting
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        static Integer f19774f;

        /* renamed from: a  reason: collision with root package name */
        private final View f19775a;

        /* renamed from: b  reason: collision with root package name */
        private final List<o> f19776b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        boolean f19777c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private a f19778d;

        private static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a  reason: collision with root package name */
            private final WeakReference<b> f19779a;

            a(@NonNull b bVar) {
                this.f19779a = new WeakReference<>(bVar);
            }

            public boolean onPreDraw() {
                if (Log.isLoggable(r.f19764g, 2)) {
                    Log.v(r.f19764g, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f19779a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        b(@NonNull View view) {
            this.f19775a = view;
        }

        private static int c(@NonNull Context context) {
            if (f19774f == null) {
                Display defaultDisplay = ((WindowManager) m.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f19774f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f19774f.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f19777c && this.f19775a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f19775a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable(r.f19764g, 4)) {
                Log.i(r.f19764g, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f19775a.getContext());
        }

        private int f() {
            int paddingTop = this.f19775a.getPaddingTop() + this.f19775a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f19775a.getLayoutParams();
            return e(this.f19775a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f19775a.getPaddingLeft() + this.f19775a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f19775a.getLayoutParams();
            return e(this.f19775a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it2 = new ArrayList(this.f19776b).iterator();
            while (it2.hasNext()) {
                ((o) it2.next()).e(i10, i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (!this.f19776b.isEmpty()) {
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
            ViewTreeObserver viewTreeObserver = this.f19775a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f19778d);
            }
            this.f19778d = null;
            this.f19776b.clear();
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull o oVar) {
            int g10 = g();
            int f10 = f();
            if (i(g10, f10)) {
                oVar.e(g10, f10);
                return;
            }
            if (!this.f19776b.contains(oVar)) {
                this.f19776b.add(oVar);
            }
            if (this.f19778d == null) {
                ViewTreeObserver viewTreeObserver = this.f19775a.getViewTreeObserver();
                a aVar = new a(this);
                this.f19778d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* access modifiers changed from: package-private */
        public void k(@NonNull o oVar) {
            this.f19776b.remove(oVar);
        }
    }

    public r(@NonNull T t10) {
        this.f19767b = (View) m.d(t10);
        this.f19768c = new b(t10);
    }

    @Deprecated
    public r(@NonNull T t10, boolean z10) {
        this(t10);
        if (z10) {
            s();
        }
    }

    @Nullable
    private Object e() {
        return this.f19767b.getTag(f19766i);
    }

    private void f() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f19769d;
        if (onAttachStateChangeListener != null && !this.f19771f) {
            this.f19767b.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f19771f = true;
        }
    }

    private void g() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f19769d;
        if (onAttachStateChangeListener != null && this.f19771f) {
            this.f19767b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f19771f = false;
        }
    }

    private void p(@Nullable Object obj) {
        f19765h = true;
        this.f19767b.setTag(f19766i, obj);
    }

    @Deprecated
    public static void r(int i10) {
        if (!f19765h) {
            f19766i = i10;
            return;
        }
        throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
    }

    @CallSuper
    public void a(@NonNull o oVar) {
        this.f19768c.k(oVar);
    }

    @NonNull
    public final r<T, Z> d() {
        if (this.f19769d != null) {
            return this;
        }
        this.f19769d = new a();
        f();
        return this;
    }

    @NonNull
    public T getView() {
        return this.f19767b;
    }

    @CallSuper
    public void h(@Nullable Drawable drawable) {
        super.h(drawable);
        f();
    }

    @Nullable
    public e i() {
        Object e10 = e();
        if (e10 == null) {
            return null;
        }
        if (e10 instanceof e) {
            return (e) e10;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @CallSuper
    public void j(@Nullable Drawable drawable) {
        super.j(drawable);
        this.f19768c.b();
        if (!this.f19770e) {
            g();
        }
    }

    /* access modifiers changed from: package-private */
    public void l() {
        e i10 = i();
        if (i10 != null) {
            this.f19770e = true;
            i10.clear();
            this.f19770e = false;
        }
    }

    public void m(@Nullable e eVar) {
        p(eVar);
    }

    /* access modifiers changed from: package-private */
    public void o() {
        e i10 = i();
        if (i10 != null && i10.f()) {
            i10.d();
        }
    }

    @CallSuper
    public void q(@NonNull o oVar) {
        this.f19768c.d(oVar);
    }

    @NonNull
    public final r<T, Z> s() {
        this.f19768c.f19777c = true;
        return this;
    }

    public String toString() {
        return "Target for: " + this.f19767b;
    }
}

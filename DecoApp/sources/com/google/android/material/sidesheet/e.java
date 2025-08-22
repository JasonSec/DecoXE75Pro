package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.k;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import com.google.android.material.sidesheet.b;
import sb.c;
import sb.d;
import v2.a;

abstract class e<C extends b> extends k {

    /* renamed from: m  reason: collision with root package name */
    private static final int f24857m = a.h.coordinator;

    /* renamed from: n  reason: collision with root package name */
    private static final int f24858n = a.h.touch_outside;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Sheet<C> f24859e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private FrameLayout f24860f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private FrameLayout f24861g;

    /* renamed from: h  reason: collision with root package name */
    boolean f24862h;

    /* renamed from: i  reason: collision with root package name */
    boolean f24863i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f24864j = true;

    /* renamed from: k  reason: collision with root package name */
    private boolean f24865k;

    /* renamed from: l  reason: collision with root package name */
    private c f24866l;

    class a extends androidx.core.view.a {
        a() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            boolean z10;
            super.C(view, f0Var);
            if (e.this.f24863i) {
                f0Var.a(1048576);
                z10 = true;
            } else {
                z10 = false;
            }
            f0Var.g1(z10);
        }

        public boolean F(View view, int i10, Bundle bundle) {
            if (i10 == 1048576) {
                e eVar = e.this;
                if (eVar.f24863i) {
                    eVar.cancel();
                    return true;
                }
            }
            return super.F(view, i10, bundle);
        }
    }

    e(@NonNull Context context, @StyleRes int i10, @AttrRes int i11, @StyleRes int i12) {
        super(context, v(context, i10, i11, i12));
        k(1);
    }

    private View A(int i10, @Nullable View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        n();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) q().findViewById(f24857m);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, coordinatorLayout, false);
        }
        FrameLayout t10 = t();
        t10.removeAllViews();
        if (layoutParams == null) {
            t10.addView(view);
        } else {
            t10.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(f24858n).setOnClickListener(new d(this));
        ViewCompat.B1(t(), new a());
        return this.f24860f;
    }

    private void n() {
        if (this.f24860f == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), s(), (ViewGroup) null);
            this.f24860f = frameLayout;
            FrameLayout frameLayout2 = (FrameLayout) frameLayout.findViewById(r());
            this.f24861g = frameLayout2;
            Sheet<C> p10 = p(frameLayout2);
            this.f24859e = p10;
            m(p10);
        }
    }

    @NonNull
    private FrameLayout q() {
        if (this.f24860f == null) {
            n();
        }
        return this.f24860f;
    }

    @NonNull
    private FrameLayout t() {
        if (this.f24861g == null) {
            n();
        }
        return this.f24861g;
    }

    private static int v(@NonNull Context context, @StyleRes int i10, @AttrRes int i11, @StyleRes int i12) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(i11, typedValue, true) ? typedValue.resourceId : i12;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(View view) {
        if (this.f24866l == null) {
            this.f24866l = new c();
        }
        if (!this.f24866l.b(d.b("com/google/android/material/sidesheet/SheetDialog", "lambda$wrapInSheet$0", new Object[]{view})) && this.f24863i && isShowing() && z()) {
            cancel();
        }
    }

    private boolean z() {
        if (!this.f24865k) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
            this.f24864j = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.f24865k = true;
        }
        return this.f24864j;
    }

    public void cancel() {
        Sheet o10 = o();
        if (!this.f24862h || o10.getState() == 5) {
            super.cancel();
        } else {
            o10.b(5);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void m(Sheet<C> sheet);

    /* access modifiers changed from: package-private */
    @NonNull
    public Sheet<C> o() {
        if (this.f24859e == null) {
            n();
        }
        return this.f24859e;
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        Sheet<C> sheet = this.f24859e;
        if (sheet != null && sheet.getState() == 5) {
            this.f24859e.b(u());
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Sheet<C> p(@NonNull FrameLayout frameLayout);

    /* access modifiers changed from: package-private */
    @IdRes
    public abstract int r();

    /* access modifiers changed from: package-private */
    @LayoutRes
    public abstract int s();

    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.f24863i != z10) {
            this.f24863i = z10;
        }
    }

    public void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f24863i) {
            this.f24863i = true;
        }
        this.f24864j = z10;
        this.f24865k = true;
    }

    public void setContentView(@LayoutRes int i10) {
        super.setContentView(A(i10, (View) null, (ViewGroup.LayoutParams) null));
    }

    public void setContentView(@Nullable View view) {
        super.setContentView(A(0, view, (ViewGroup.LayoutParams) null));
    }

    public void setContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.setContentView(A(0, view, layoutParams));
    }

    /* access modifiers changed from: package-private */
    public abstract int u();

    public boolean w() {
        return this.f24862h;
    }

    public void y(boolean z10) {
        this.f24862h = z10;
    }
}

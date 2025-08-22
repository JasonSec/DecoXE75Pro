package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.k;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.o1;
import androidx.core.view.t3;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.color.n;
import com.google.android.material.shape.MaterialShapeDrawable;
import v2.a;

public class a extends k {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BottomSheetBehavior<FrameLayout> f22949e;

    /* renamed from: f  reason: collision with root package name */
    private FrameLayout f22950f;

    /* renamed from: g  reason: collision with root package name */
    private CoordinatorLayout f22951g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public FrameLayout f22952h;

    /* renamed from: i  reason: collision with root package name */
    boolean f22953i;

    /* renamed from: j  reason: collision with root package name */
    boolean f22954j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f22955k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f22956l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public f f22957m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f22958n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private BottomSheetBehavior.f f22959o;

    /* renamed from: com.google.android.material.bottomsheet.a$a  reason: collision with other inner class name */
    class C0256a implements o1 {
        C0256a() {
        }

        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            if (a.this.f22957m != null) {
                a.this.f22949e.P0(a.this.f22957m);
            }
            if (windowInsetsCompat != null) {
                a aVar = a.this;
                f unused = aVar.f22957m = new f(aVar.f22952h, windowInsetsCompat, (C0256a) null);
                a.this.f22957m.e(a.this.getWindow());
                a.this.f22949e.d0(a.this.f22957m);
            }
            return windowInsetsCompat;
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f22962b;

        b() {
        }

        public void onClick(View view) {
            if (this.f22962b == null) {
                this.f22962b = new sb.c();
            }
            if (!this.f22962b.b(sb.d.b("com/google/android/material/bottomsheet/BottomSheetDialog$2", "onClick", new Object[]{view}))) {
                a aVar = a.this;
                if (aVar.f22954j && aVar.isShowing() && a.this.w()) {
                    a.this.cancel();
                }
            }
        }
    }

    class c extends androidx.core.view.a {
        c() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            boolean z10;
            super.C(view, f0Var);
            if (a.this.f22954j) {
                f0Var.a(1048576);
                z10 = true;
            } else {
                z10 = false;
            }
            f0Var.g1(z10);
        }

        public boolean F(View view, int i10, Bundle bundle) {
            if (i10 == 1048576) {
                a aVar = a.this;
                if (aVar.f22954j) {
                    aVar.cancel();
                    return true;
                }
            }
            return super.F(view, i10, bundle);
        }
    }

    class d implements View.OnTouchListener {
        d() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class e extends BottomSheetBehavior.f {
        e() {
        }

        public void b(@NonNull View view, float f10) {
        }

        public void c(@NonNull View view, int i10) {
            if (i10 == 5) {
                a.this.cancel();
            }
        }
    }

    private static class f extends BottomSheetBehavior.f {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final Boolean f22966a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final WindowInsetsCompat f22967b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Window f22968c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f22969d;

        private f(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            Boolean bool;
            int color;
            this.f22967b = windowInsetsCompat;
            MaterialShapeDrawable x02 = BottomSheetBehavior.r0(view).x0();
            ColorStateList y10 = x02 != null ? x02.y() : ViewCompat.N(view);
            if (y10 != null) {
                color = y10.getDefaultColor();
            } else if (view.getBackground() instanceof ColorDrawable) {
                color = ((ColorDrawable) view.getBackground()).getColor();
            } else {
                bool = null;
                this.f22966a = bool;
            }
            bool = Boolean.valueOf(n.m(color));
            this.f22966a = bool;
        }

        /* synthetic */ f(View view, WindowInsetsCompat windowInsetsCompat, C0256a aVar) {
            this(view, windowInsetsCompat);
        }

        private void d(View view) {
            if (view.getTop() < this.f22967b.r()) {
                Window window = this.f22968c;
                if (window != null) {
                    Boolean bool = this.f22966a;
                    com.google.android.material.internal.e.g(window, bool == null ? this.f22969d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.f22967b.r() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            } else if (view.getTop() != 0) {
                Window window2 = this.f22968c;
                if (window2 != null) {
                    com.google.android.material.internal.e.g(window2, this.f22969d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        /* access modifiers changed from: package-private */
        public void a(@NonNull View view) {
            d(view);
        }

        public void b(@NonNull View view, float f10) {
            d(view);
        }

        public void c(@NonNull View view, int i10) {
            d(view);
        }

        /* access modifiers changed from: package-private */
        public void e(@Nullable Window window) {
            if (this.f22968c != window) {
                this.f22968c = window;
                if (window != null) {
                    this.f22969d = t3.a(window, window.getDecorView()).f();
                }
            }
        }
    }

    public a(@NonNull Context context) {
        this(context, 0);
        this.f22958n = getContext().getTheme().obtainStyledAttributes(new int[]{a.c.enableEdgeToEdge}).getBoolean(0, false);
    }

    public a(@NonNull Context context, @StyleRes int i10) {
        super(context, i(context, i10));
        this.f22954j = true;
        this.f22955k = true;
        this.f22959o = new e();
        k(1);
        this.f22958n = getContext().getTheme().obtainStyledAttributes(new int[]{a.c.enableEdgeToEdge}).getBoolean(0, false);
    }

    protected a(@NonNull Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z10, onCancelListener);
        this.f22954j = true;
        this.f22955k = true;
        this.f22959o = new e();
        k(1);
        this.f22954j = z10;
        this.f22958n = getContext().getTheme().obtainStyledAttributes(new int[]{a.c.enableEdgeToEdge}).getBoolean(0, false);
    }

    private static int i(@NonNull Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(a.c.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : a.n.Theme_Design_Light_BottomSheetDialog;
    }

    private FrameLayout p() {
        if (this.f22950f == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), a.k.design_bottom_sheet_dialog, (ViewGroup) null);
            this.f22950f = frameLayout;
            this.f22951g = (CoordinatorLayout) frameLayout.findViewById(a.h.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f22950f.findViewById(a.h.design_bottom_sheet);
            this.f22952h = frameLayout2;
            BottomSheetBehavior<FrameLayout> r02 = BottomSheetBehavior.r0(frameLayout2);
            this.f22949e = r02;
            r02.d0(this.f22959o);
            this.f22949e.c1(this.f22954j);
        }
        return this.f22950f;
    }

    @Deprecated
    public static void v(@NonNull View view, boolean z10) {
        int systemUiVisibility = view.getSystemUiVisibility();
        view.setSystemUiVisibility(z10 ? systemUiVisibility | 8192 : systemUiVisibility & -8193);
    }

    private View x(int i10, @Nullable View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        p();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f22950f.findViewById(a.h.coordinator);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, coordinatorLayout, false);
        }
        if (this.f22958n) {
            ViewCompat.a2(this.f22952h, new C0256a());
        }
        this.f22952h.removeAllViews();
        FrameLayout frameLayout = this.f22952h;
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(a.h.touch_outside).setOnClickListener(new b());
        ViewCompat.B1(this.f22952h, new c());
        this.f22952h.setOnTouchListener(new d());
        return this.f22950f;
    }

    public void cancel() {
        BottomSheetBehavior<FrameLayout> q10 = q();
        if (!this.f22953i || q10.getState() == 5) {
            super.cancel();
        } else {
            q10.b(5);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.f22958n && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f22950f;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.f22951g;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            t3.c(window, !z10);
            f fVar = this.f22957m;
            if (fVar != null) {
                fVar.e(window);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    public void onDetachedFromWindow() {
        f fVar = this.f22957m;
        if (fVar != null) {
            fVar.e((Window) null);
        }
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f22949e;
        if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 5) {
            this.f22949e.b(4);
        }
    }

    @NonNull
    public BottomSheetBehavior<FrameLayout> q() {
        if (this.f22949e == null) {
            p();
        }
        return this.f22949e;
    }

    public boolean r() {
        return this.f22953i;
    }

    public boolean s() {
        return this.f22958n;
    }

    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.f22954j != z10) {
            this.f22954j = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f22949e;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.c1(z10);
            }
        }
    }

    public void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f22954j) {
            this.f22954j = true;
        }
        this.f22955k = z10;
        this.f22956l = true;
    }

    public void setContentView(@LayoutRes int i10) {
        super.setContentView(x(i10, (View) null, (ViewGroup.LayoutParams) null));
    }

    public void setContentView(View view) {
        super.setContentView(x(0, view, (ViewGroup.LayoutParams) null));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(x(0, view, layoutParams));
    }

    /* access modifiers changed from: package-private */
    public void t() {
        this.f22949e.P0(this.f22959o);
    }

    public void u(boolean z10) {
        this.f22953i = z10;
    }

    /* access modifiers changed from: package-private */
    public boolean w() {
        if (!this.f22956l) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
            this.f22955k = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.f22956l = true;
        }
        return this.f22955k;
    }
}

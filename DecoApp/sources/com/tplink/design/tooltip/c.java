package com.tplink.design.tooltip;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.i3;

public class c implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: k  reason: collision with root package name */
    private static final String f46898k = "TooltipCompatHandler";

    /* renamed from: l  reason: collision with root package name */
    private static final long f46899l = 2500;

    /* renamed from: m  reason: collision with root package name */
    private static final long f46900m = 15000;

    /* renamed from: n  reason: collision with root package name */
    private static final long f46901n = 3000;

    /* renamed from: o  reason: collision with root package name */
    private static c f46902o;

    /* renamed from: p  reason: collision with root package name */
    private static c f46903p;

    /* renamed from: a  reason: collision with root package name */
    private final View f46904a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f46905b;

    /* renamed from: c  reason: collision with root package name */
    private final int f46906c;

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f46907d = new a(this);

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f46908e = new b(this);

    /* renamed from: f  reason: collision with root package name */
    private int f46909f;

    /* renamed from: g  reason: collision with root package name */
    private int f46910g;

    /* renamed from: h  reason: collision with root package name */
    private e f46911h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f46912i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f46913j;

    private c(View view, CharSequence charSequence) {
        this.f46904a = view;
        this.f46905b = charSequence;
        this.f46906c = i3.c(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f46904a.removeCallbacks(this.f46907d);
    }

    private void c() {
        this.f46913j = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        i(false);
    }

    private void f() {
        this.f46904a.postDelayed(this.f46907d, (long) ViewConfiguration.getLongPressTimeout());
    }

    private static void g(c cVar) {
        c cVar2 = f46902o;
        if (cVar2 != null) {
            cVar2.b();
        }
        f46902o = cVar;
        if (cVar != null) {
            cVar.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        if (view != null) {
            c cVar = f46902o;
            if (cVar != null && cVar.f46904a == view) {
                g((c) null);
            }
            if (TextUtils.isEmpty(charSequence)) {
                c cVar2 = f46903p;
                if (cVar2 != null && cVar2.f46904a == view) {
                    cVar2.d();
                }
                view.setOnLongClickListener((View.OnLongClickListener) null);
                view.setLongClickable(false);
                view.setOnHoverListener((View.OnHoverListener) null);
                return;
            }
            new c(view, charSequence);
        }
    }

    private boolean j(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f46913j && Math.abs(x10 - this.f46909f) <= this.f46906c && Math.abs(y10 - this.f46910g) <= this.f46906c) {
            return false;
        }
        this.f46909f = x10;
        this.f46910g = y10;
        this.f46913j = false;
        return true;
    }

    /* access modifiers changed from: package-private */
    public void d() {
        if (f46903p == this) {
            f46903p = null;
            e eVar = this.f46911h;
            if (eVar != null) {
                eVar.e();
                this.f46911h = null;
                c();
                this.f46904a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e(f46898k, "sActiveHandler.mPopup == null");
            }
        }
        if (f46902o == this) {
            g((c) null);
        }
        this.f46904a.removeCallbacks(this.f46908e);
    }

    /* access modifiers changed from: package-private */
    public void i(boolean z10) {
        if (ViewCompat.O0(this.f46904a)) {
            g((c) null);
            c cVar = f46903p;
            if (cVar != null) {
                cVar.d();
            }
            f46903p = this;
            this.f46912i = z10;
            e eVar = new e(this.f46904a.getContext());
            this.f46911h = eVar;
            eVar.h(this.f46904a, this.f46909f, this.f46910g, this.f46912i, this.f46905b);
            this.f46904a.addOnAttachStateChangeListener(this);
            if (!this.f46912i) {
                int C0 = ViewCompat.C0(this.f46904a) & 1;
                ViewConfiguration.getLongPressTimeout();
            }
            this.f46904a.removeCallbacks(this.f46908e);
        }
    }

    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f46911h != null && this.f46912i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f46904a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f46904a.isEnabled() && this.f46911h == null && j(motionEvent)) {
            g(this);
        }
        return false;
    }

    public boolean onLongClick(View view) {
        this.f46909f = view.getWidth() / 2;
        this.f46910g = view.getHeight() / 2;
        i(true);
        return true;
    }

    public void onViewAttachedToWindow(View view) {
    }

    public void onViewDetachedFromWindow(View view) {
        d();
    }
}

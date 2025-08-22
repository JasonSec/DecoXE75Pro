package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.i3;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class m1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: k  reason: collision with root package name */
    private static final String f1535k = "TooltipCompatHandler";

    /* renamed from: l  reason: collision with root package name */
    private static final long f1536l = 2500;

    /* renamed from: m  reason: collision with root package name */
    private static final long f1537m = 15000;

    /* renamed from: n  reason: collision with root package name */
    private static final long f1538n = 3000;

    /* renamed from: o  reason: collision with root package name */
    private static m1 f1539o;

    /* renamed from: p  reason: collision with root package name */
    private static m1 f1540p;

    /* renamed from: a  reason: collision with root package name */
    private final View f1541a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f1542b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1543c;

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f1544d = new k1(this);

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f1545e = new l1(this);

    /* renamed from: f  reason: collision with root package name */
    private int f1546f;

    /* renamed from: g  reason: collision with root package name */
    private int f1547g;

    /* renamed from: h  reason: collision with root package name */
    private n1 f1548h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1549i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1550j;

    private m1(View view, CharSequence charSequence) {
        this.f1541a = view;
        this.f1542b = charSequence;
        this.f1543c = i3.c(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f1541a.removeCallbacks(this.f1544d);
    }

    private void c() {
        this.f1550j = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        i(false);
    }

    private void f() {
        this.f1541a.postDelayed(this.f1544d, (long) ViewConfiguration.getLongPressTimeout());
    }

    private static void g(m1 m1Var) {
        m1 m1Var2 = f1539o;
        if (m1Var2 != null) {
            m1Var2.b();
        }
        f1539o = m1Var;
        if (m1Var != null) {
            m1Var.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        m1 m1Var = f1539o;
        if (m1Var != null && m1Var.f1541a == view) {
            g((m1) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            m1 m1Var2 = f1540p;
            if (m1Var2 != null && m1Var2.f1541a == view) {
                m1Var2.d();
            }
            view.setOnLongClickListener((View.OnLongClickListener) null);
            view.setLongClickable(false);
            view.setOnHoverListener((View.OnHoverListener) null);
            return;
        }
        new m1(view, charSequence);
    }

    private boolean j(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f1550j && Math.abs(x10 - this.f1546f) <= this.f1543c && Math.abs(y10 - this.f1547g) <= this.f1543c) {
            return false;
        }
        this.f1546f = x10;
        this.f1547g = y10;
        this.f1550j = false;
        return true;
    }

    /* access modifiers changed from: package-private */
    public void d() {
        if (f1540p == this) {
            f1540p = null;
            n1 n1Var = this.f1548h;
            if (n1Var != null) {
                n1Var.c();
                this.f1548h = null;
                c();
                this.f1541a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e(f1535k, "sActiveHandler.mPopup == null");
            }
        }
        if (f1539o == this) {
            g((m1) null);
        }
        this.f1541a.removeCallbacks(this.f1545e);
    }

    /* access modifiers changed from: package-private */
    public void i(boolean z10) {
        long j10;
        long j11;
        long j12;
        if (ViewCompat.O0(this.f1541a)) {
            g((m1) null);
            m1 m1Var = f1540p;
            if (m1Var != null) {
                m1Var.d();
            }
            f1540p = this;
            this.f1549i = z10;
            n1 n1Var = new n1(this.f1541a.getContext());
            this.f1548h = n1Var;
            n1Var.e(this.f1541a, this.f1546f, this.f1547g, this.f1549i, this.f1542b);
            this.f1541a.addOnAttachStateChangeListener(this);
            if (this.f1549i) {
                j10 = f1536l;
            } else {
                if ((ViewCompat.C0(this.f1541a) & 1) == 1) {
                    j12 = (long) ViewConfiguration.getLongPressTimeout();
                    j11 = f1538n;
                } else {
                    j12 = (long) ViewConfiguration.getLongPressTimeout();
                    j11 = 15000;
                }
                j10 = j11 - j12;
            }
            this.f1541a.removeCallbacks(this.f1545e);
            this.f1541a.postDelayed(this.f1545e, j10);
        }
    }

    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1548h != null && this.f1549i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1541a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f1541a.isEnabled() && this.f1548h == null && j(motionEvent)) {
            g(this);
        }
        return false;
    }

    public boolean onLongClick(View view) {
        this.f1546f = view.getWidth() / 2;
        this.f1547g = view.getHeight() / 2;
        i(true);
        return true;
    }

    public void onViewAttachedToWindow(View view) {
    }

    public void onViewDetachedFromWindow(View view) {
        d();
    }
}

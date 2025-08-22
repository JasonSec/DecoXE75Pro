package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.p3;
import androidx.core.view.q3;
import d.a;

abstract class a extends ViewGroup {

    /* renamed from: i  reason: collision with root package name */
    private static final int f1357i = 200;

    /* renamed from: a  reason: collision with root package name */
    protected final b f1358a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f1359b;

    /* renamed from: c  reason: collision with root package name */
    protected ActionMenuView f1360c;

    /* renamed from: d  reason: collision with root package name */
    protected ActionMenuPresenter f1361d;

    /* renamed from: e  reason: collision with root package name */
    protected int f1362e;

    /* renamed from: f  reason: collision with root package name */
    protected p3 f1363f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1364g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1365h;

    /* renamed from: androidx.appcompat.widget.a$a  reason: collision with other inner class name */
    class C0013a implements Runnable {
        C0013a() {
        }

        public void run() {
            a.this.o();
        }
    }

    protected class b implements q3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1367a = false;

        /* renamed from: b  reason: collision with root package name */
        int f1368b;

        protected b() {
        }

        public void a(View view) {
            this.f1367a = true;
        }

        public void b(View view) {
            if (!this.f1367a) {
                a aVar = a.this;
                aVar.f1363f = null;
                a.super.setVisibility(this.f1368b);
            }
        }

        public void c(View view) {
            a.super.setVisibility(0);
            this.f1367a = false;
        }

        public b d(p3 p3Var, int i10) {
            a.this.f1363f = p3Var;
            this.f1368b = i10;
            return this;
        }
    }

    a(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1358a = new b();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(a.b.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f1359b = context;
        } else {
            this.f1359b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int k(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    public void c(int i10) {
        n(i10, 200).y();
    }

    public boolean d() {
        return i() && getVisibility() == 0;
    }

    public void e() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
        }
    }

    public boolean f() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.E();
        }
        return false;
    }

    public boolean g() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.G();
        }
        return false;
    }

    public int getAnimatedVisibility() {
        return this.f1363f != null ? this.f1358a.f1368b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1362e;
    }

    public boolean h() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.H();
        }
        return false;
    }

    public boolean i() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        return actionMenuPresenter != null && actionMenuPresenter.I();
    }

    /* access modifiers changed from: protected */
    public int j(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    /* access modifiers changed from: protected */
    public int l(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public void m() {
        post(new C0013a());
    }

    public p3 n(int i10, long j10) {
        p3 b10;
        p3 p3Var = this.f1363f;
        if (p3Var != null) {
            p3Var.d();
        }
        if (i10 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            b10 = ViewCompat.g(this).b(1.0f);
        } else {
            b10 = ViewCompat.g(this).b(0.0f);
        }
        b10.s(j10);
        b10.u(this.f1358a.d(b10, i10));
        return b10;
    }

    public boolean o() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.Q();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, a.m.ActionBar, a.b.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(a.m.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.J(configuration);
        }
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1365h = false;
        }
        if (!this.f1365h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1365h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1365h = false;
        }
        return true;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1364g = false;
        }
        if (!this.f1364g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1364g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1364g = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f1362e = i10;
        requestLayout();
    }

    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            p3 p3Var = this.f1363f;
            if (p3Var != null) {
                p3Var.d();
            }
            super.setVisibility(i10);
        }
    }
}

package com.google.android.material.navigationrail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.e1;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.j0;
import com.google.android.material.navigation.NavigationBarView;
import v2.a;

public class NavigationRailView extends NavigationBarView {

    /* renamed from: p  reason: collision with root package name */
    static final int f24303p = 49;

    /* renamed from: q  reason: collision with root package name */
    static final int f24304q = 7;

    /* renamed from: r  reason: collision with root package name */
    private static final int f24305r = 49;

    /* renamed from: s  reason: collision with root package name */
    static final int f24306s = -1;

    /* renamed from: l  reason: collision with root package name */
    private final int f24307l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private View f24308m;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public Boolean f24309n;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public Boolean f24310o;

    class a implements j0.e {
        a() {
        }

        @NonNull
        public WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull j0.f fVar) {
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.t(navigationRailView.f24309n)) {
                fVar.f24126b += windowInsetsCompat.f(WindowInsetsCompat.Type.i()).f8997b;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.t(navigationRailView2.f24310o)) {
                fVar.f24128d += windowInsetsCompat.f(WindowInsetsCompat.Type.i()).f8999d;
            }
            boolean z10 = true;
            if (ViewCompat.Z(view) != 1) {
                z10 = false;
            }
            int p10 = windowInsetsCompat.p();
            int q10 = windowInsetsCompat.q();
            int i10 = fVar.f24125a;
            if (z10) {
                p10 = q10;
            }
            fVar.f24125a = i10 + p10;
            fVar.a(view);
            return windowInsetsCompat;
        }
    }

    public NavigationRailView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public NavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.navigationRailStyle);
    }

    public NavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, a.n.Widget_MaterialComponents_NavigationRailView);
    }

    public NavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f24309n = null;
        this.f24310o = null;
        this.f24307l = getResources().getDimensionPixelSize(a.f.mtrl_navigation_rail_margin);
        e1 l10 = b0.l(getContext(), attributeSet, a.o.NavigationRailView, i10, i11, new int[0]);
        int u10 = l10.u(a.o.NavigationRailView_headerLayout, 0);
        if (u10 != 0) {
            m(u10);
        }
        setMenuGravity(l10.o(a.o.NavigationRailView_menuGravity, 49));
        int i12 = a.o.NavigationRailView_itemMinHeight;
        if (l10.C(i12)) {
            setItemMinimumHeight(l10.g(i12, -1));
        }
        int i13 = a.o.NavigationRailView_paddingTopSystemWindowInsets;
        if (l10.C(i13)) {
            this.f24309n = Boolean.valueOf(l10.a(i13, false));
        }
        int i14 = a.o.NavigationRailView_paddingBottomSystemWindowInsets;
        if (l10.C(i14)) {
            this.f24310o = Boolean.valueOf(l10.a(i14, false));
        }
        l10.I();
        o();
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    private void o() {
        j0.f(this, new a());
    }

    private boolean q() {
        View view = this.f24308m;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    private int r(int i10) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    /* access modifiers changed from: private */
    public boolean t(Boolean bool) {
        return bool != null ? bool.booleanValue() : ViewCompat.U(this);
    }

    @Nullable
    public View getHeaderView() {
        return this.f24308m;
    }

    public int getItemMinimumHeight() {
        return ((NavigationRailMenuView) getMenuView()).getItemMinimumHeight();
    }

    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    public void m(@LayoutRes int i10) {
        n(LayoutInflater.from(getContext()).inflate(i10, this, false));
    }

    public void n(@NonNull View view) {
        s();
        this.f24308m = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.f24307l;
        addView(view, 0, layoutParams);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        NavigationRailMenuView navigationRailMenuView = getNavigationRailMenuView();
        int i14 = 0;
        if (q()) {
            int bottom = this.f24308m.getBottom() + this.f24307l;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i14 = bottom - top;
            }
        } else if (navigationRailMenuView.t()) {
            i14 = this.f24307l;
        }
        if (i14 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i14, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i14);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int r10 = r(i10);
        super.onMeasure(r10, i11);
        if (q()) {
            measureChild(getNavigationRailMenuView(), r10, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.f24308m.getMeasuredHeight()) - this.f24307l, Integer.MIN_VALUE));
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: p */
    public NavigationRailMenuView d(@NonNull Context context) {
        return new NavigationRailMenuView(context);
    }

    public void s() {
        View view = this.f24308m;
        if (view != null) {
            removeView(view);
            this.f24308m = null;
        }
    }

    public void setItemMinimumHeight(@Px int i10) {
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i10);
    }

    public void setMenuGravity(int i10) {
        getNavigationRailMenuView().setMenuGravity(i10);
    }
}

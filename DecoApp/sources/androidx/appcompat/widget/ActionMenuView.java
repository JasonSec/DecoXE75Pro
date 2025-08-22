package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.LinearLayoutCompat;

public class ActionMenuView extends LinearLayoutCompat implements f.b, n {
    private static final String P = "ActionMenuView";
    static final int Q = 56;
    static final int S = 4;
    private f B;
    private Context C;
    private int D;
    private boolean E;
    private ActionMenuPresenter F;
    private m.a G;
    f.a H;
    private boolean I;
    private int J;
    private int K;
    private int L;
    e M;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface a {
        boolean a();

        boolean c();
    }

    private static class b implements m.a {
        b() {
        }

        public void b(@NonNull f fVar, boolean z10) {
        }

        public boolean c(@NonNull f fVar) {
            return false;
        }
    }

    public static class c extends LinearLayoutCompat.a {
        @ViewDebug.ExportedProperty

        /* renamed from: a  reason: collision with root package name */
        public boolean f983a;
        @ViewDebug.ExportedProperty

        /* renamed from: b  reason: collision with root package name */
        public int f984b;
        @ViewDebug.ExportedProperty

        /* renamed from: c  reason: collision with root package name */
        public int f985c;
        @ViewDebug.ExportedProperty

        /* renamed from: d  reason: collision with root package name */
        public boolean f986d;
        @ViewDebug.ExportedProperty

        /* renamed from: e  reason: collision with root package name */
        public boolean f987e;

        /* renamed from: f  reason: collision with root package name */
        boolean f988f;

        public c(int i10, int i11) {
            super(i10, i11);
            this.f983a = false;
        }

        c(int i10, int i11, boolean z10) {
            super(i10, i11);
            this.f983a = z10;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super((ViewGroup.LayoutParams) cVar);
            this.f983a = cVar.f983a;
        }
    }

    private class d implements f.a {
        d() {
        }

        public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            e eVar = ActionMenuView.this.M;
            return eVar != null && eVar.onMenuItemClick(menuItem);
        }

        public void b(@NonNull f fVar) {
            f.a aVar = ActionMenuView.this.H;
            if (aVar != null) {
                aVar.b(fVar);
            }
        }
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ActionMenuView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.K = (int) (56.0f * f10);
        this.L = (int) (f10 * 4.0f);
        this.C = context;
        this.D = 0;
    }

    static int O(View view, int i10, int i11, int i12, int i13) {
        int i14;
        c cVar = (c) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12) - i13, View.MeasureSpec.getMode(i12));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z10 = true;
        boolean z11 = actionMenuItemView != null && actionMenuItemView.v();
        if (i11 > 0) {
            i14 = 2;
            if (!z11 || i11 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i11 * i10, Integer.MIN_VALUE), makeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i15 = measuredWidth / i10;
                if (measuredWidth % i10 != 0) {
                    i15++;
                }
                if (!z11 || i15 >= 2) {
                    i14 = i15;
                }
                if (cVar.f983a || !z11) {
                    z10 = false;
                }
                cVar.f986d = z10;
                cVar.f984b = i14;
                view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), makeMeasureSpec);
                return i14;
            }
        }
        i14 = 0;
        z10 = false;
        cVar.f986d = z10;
        cVar.f984b = i14;
        view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), makeMeasureSpec);
        return i14;
    }

    private void P(int i10, int i11) {
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        boolean z11;
        boolean z12;
        int i16;
        boolean z13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int i17 = size - paddingLeft;
        int i18 = this.K;
        int i19 = i17 / i18;
        int i20 = i17 % i18;
        if (i19 == 0) {
            setMeasuredDimension(i17, 0);
            return;
        }
        int i21 = i18 + (i20 / i19);
        int childCount = getChildCount();
        int i22 = 0;
        int i23 = 0;
        boolean z14 = false;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        long j10 = 0;
        while (i23 < childCount) {
            View childAt = getChildAt(i23);
            int i27 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z15 = childAt instanceof ActionMenuItemView;
                int i28 = i24 + 1;
                if (z15) {
                    int i29 = this.L;
                    i16 = i28;
                    z13 = false;
                    childAt.setPadding(i29, 0, i29, 0);
                } else {
                    i16 = i28;
                    z13 = false;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f988f = z13;
                cVar.f985c = z13 ? 1 : 0;
                cVar.f984b = z13;
                cVar.f986d = z13;
                cVar.leftMargin = z13;
                cVar.rightMargin = z13;
                cVar.f987e = z15 && ((ActionMenuItemView) childAt).v();
                int O = O(childAt, i21, cVar.f983a ? 1 : i19, childMeasureSpec, paddingTop);
                i25 = Math.max(i25, O);
                if (cVar.f986d) {
                    i26++;
                }
                if (cVar.f983a) {
                    z14 = true;
                }
                i19 -= O;
                i22 = Math.max(i22, childAt.getMeasuredHeight());
                if (O == 1) {
                    j10 |= (long) (1 << i23);
                    i22 = i22;
                } else {
                    int i30 = i22;
                }
                i24 = i16;
            }
            i23++;
            size2 = i27;
        }
        int i31 = size2;
        boolean z16 = z14 && i24 == 2;
        boolean z17 = false;
        while (true) {
            if (i26 <= 0 || i19 <= 0) {
                i14 = mode;
                i12 = i17;
                z10 = z17;
                i13 = i22;
            } else {
                int i32 = Integer.MAX_VALUE;
                int i33 = 0;
                int i34 = 0;
                long j11 = 0;
                while (i34 < childCount) {
                    boolean z18 = z17;
                    c cVar2 = (c) getChildAt(i34).getLayoutParams();
                    int i35 = i22;
                    if (cVar2.f986d) {
                        int i36 = cVar2.f984b;
                        if (i36 < i32) {
                            j11 = 1 << i34;
                            i32 = i36;
                            i33 = 1;
                        } else if (i36 == i32) {
                            i33++;
                            j11 |= 1 << i34;
                        }
                    }
                    i34++;
                    i22 = i35;
                    z17 = z18;
                }
                z10 = z17;
                i13 = i22;
                j10 |= j11;
                if (i33 > i19) {
                    i14 = mode;
                    i12 = i17;
                    break;
                }
                int i37 = i32 + 1;
                int i38 = 0;
                while (i38 < childCount) {
                    View childAt2 = getChildAt(i38);
                    c cVar3 = (c) childAt2.getLayoutParams();
                    int i39 = i17;
                    int i40 = mode;
                    long j12 = (long) (1 << i38);
                    if ((j11 & j12) == 0) {
                        if (cVar3.f984b == i37) {
                            j10 |= j12;
                        }
                        z12 = z16;
                    } else {
                        if (!z16 || !cVar3.f987e || i19 != 1) {
                            z12 = z16;
                        } else {
                            int i41 = this.L;
                            z12 = z16;
                            childAt2.setPadding(i41 + i21, 0, i41, 0);
                        }
                        cVar3.f984b++;
                        cVar3.f988f = true;
                        i19--;
                    }
                    i38++;
                    mode = i40;
                    i17 = i39;
                    z16 = z12;
                }
                i22 = i13;
                z17 = true;
            }
        }
        boolean z19 = !z14 && i24 == 1;
        if (i19 <= 0 || j10 == 0 || (i19 >= i24 - 1 && !z19 && i25 <= 1)) {
            i15 = 0;
            z11 = z10;
        } else {
            float bitCount = (float) Long.bitCount(j10);
            if (!z19) {
                i15 = 0;
                if ((j10 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f987e) {
                    bitCount -= 0.5f;
                }
                int i42 = childCount - 1;
                if ((j10 & ((long) (1 << i42))) != 0 && !((c) getChildAt(i42).getLayoutParams()).f987e) {
                    bitCount -= 0.5f;
                }
            } else {
                i15 = 0;
            }
            int i43 = bitCount > 0.0f ? (int) (((float) (i19 * i21)) / bitCount) : i15;
            z11 = z10;
            for (int i44 = i15; i44 < childCount; i44++) {
                if ((j10 & ((long) (1 << i44))) != 0) {
                    View childAt3 = getChildAt(i44);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f985c = i43;
                        cVar4.f988f = true;
                        if (i44 == 0 && !cVar4.f987e) {
                            cVar4.leftMargin = (-i43) / 2;
                        }
                        z11 = true;
                    } else if (cVar4.f983a) {
                        cVar4.f985c = i43;
                        cVar4.f988f = true;
                        cVar4.rightMargin = (-i43) / 2;
                        z11 = true;
                    } else {
                        if (i44 != 0) {
                            cVar4.leftMargin = i43 / 2;
                        }
                        if (i44 != childCount - 1) {
                            cVar4.rightMargin = i43 / 2;
                        }
                    }
                }
            }
        }
        if (z11) {
            for (int i45 = i15; i45 < childCount; i45++) {
                View childAt4 = getChildAt(i45);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f988f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f984b * i21) + cVar5.f985c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i12, i14 != 1073741824 ? i13 : i31);
    }

    public void E() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: F */
    public c n() {
        c cVar = new c(-2, -2);
        cVar.gravity = 16;
        return cVar;
    }

    /* renamed from: G */
    public c o(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    /* renamed from: H */
    public c p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return n();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (cVar.gravity <= 0) {
            cVar.gravity = 16;
        }
        return cVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public c I() {
        c F2 = n();
        F2.f983a = true;
        return F2;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean J(int i10) {
        boolean z10 = false;
        if (i10 == 0) {
            return false;
        }
        View childAt = getChildAt(i10 - 1);
        View childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof a)) {
            z10 = false | ((a) childAt).a();
        }
        return (i10 <= 0 || !(childAt2 instanceof a)) ? z10 : z10 | ((a) childAt2).c();
    }

    public boolean K() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        return actionMenuPresenter != null && actionMenuPresenter.E();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean L() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        return actionMenuPresenter != null && actionMenuPresenter.G();
    }

    public boolean M() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        return actionMenuPresenter != null && actionMenuPresenter.H();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean N() {
        return this.E;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public f Q() {
        return this.B;
    }

    public boolean R() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        return actionMenuPresenter != null && actionMenuPresenter.Q();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(f fVar) {
        this.B = fVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean c(i iVar) {
        return this.B.O(iVar, 0);
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.B == null) {
            Context context = getContext();
            f fVar = new f(context);
            this.B = fVar;
            fVar.X(new d());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.F = actionMenuPresenter;
            actionMenuPresenter.O(true);
            ActionMenuPresenter actionMenuPresenter2 = this.F;
            m.a aVar = this.G;
            if (aVar == null) {
                aVar = new b();
            }
            actionMenuPresenter2.d(aVar);
            this.B.c(this.F, this.C);
            this.F.M(this);
        }
        return this.B;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        getMenu();
        return this.F.D();
    }

    public int getPopupTheme() {
        return this.D;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getWindowAnimations() {
        return 0;
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.F;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.i(false);
            if (this.F.H()) {
                this.F.E();
                this.F.Q();
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        E();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        if (!this.I) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i16 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i17 = i12 - i10;
        int paddingRight = (i17 - getPaddingRight()) - getPaddingLeft();
        boolean b10 = p1.b(this);
        int i18 = 0;
        int i19 = 0;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f983a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (J(i20)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b10) {
                        i14 = getPaddingLeft() + cVar.leftMargin;
                        i15 = i14 + measuredWidth;
                    } else {
                        i15 = (getWidth() - getPaddingRight()) - cVar.rightMargin;
                        i14 = i15 - measuredWidth;
                    }
                    int i21 = i16 - (measuredHeight / 2);
                    childAt.layout(i14, i21, i15, measuredHeight + i21);
                    paddingRight -= measuredWidth;
                    i18 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + cVar.leftMargin) + cVar.rightMargin;
                    J(i20);
                    i19++;
                }
            }
        }
        if (childCount == 1 && i18 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i22 = (i17 / 2) - (measuredWidth2 / 2);
            int i23 = i16 - (measuredHeight2 / 2);
            childAt2.layout(i22, i23, measuredWidth2 + i22, measuredHeight2 + i23);
            return;
        }
        int i24 = i19 - (i18 ^ 1);
        int max = Math.max(0, i24 > 0 ? paddingRight / i24 : 0);
        if (b10) {
            int width = getWidth() - getPaddingRight();
            for (int i25 = 0; i25 < childCount; i25++) {
                View childAt3 = getChildAt(i25);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f983a) {
                    int i26 = width - cVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i27 = i16 - (measuredHeight3 / 2);
                    childAt3.layout(i26 - measuredWidth3, i27, i26, measuredHeight3 + i27);
                    width = i26 - ((measuredWidth3 + cVar2.leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt4 = getChildAt(i28);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f983a) {
                int i29 = paddingLeft + cVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i30 = i16 - (measuredHeight4 / 2);
                childAt4.layout(i29, i30, i29 + measuredWidth4, measuredHeight4 + i30);
                paddingLeft = i29 + measuredWidth4 + cVar3.rightMargin + max;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        f fVar;
        boolean z10 = this.I;
        boolean z11 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.I = z11;
        if (z10 != z11) {
            this.J = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (!(!this.I || (fVar = this.B) == null || size == this.J)) {
            this.J = size;
            fVar.N(true);
        }
        int childCount = getChildCount();
        if (!this.I || childCount <= 0) {
            for (int i12 = 0; i12 < childCount; i12++) {
                c cVar = (c) getChildAt(i12).getLayoutParams();
                cVar.rightMargin = 0;
                cVar.leftMargin = 0;
            }
            super.onMeasure(i10, i11);
            return;
        }
        P(i10, i11);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setExpandedActionViewsExclusive(boolean z10) {
        this.F.K(z10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setMenuCallbacks(m.a aVar, f.a aVar2) {
        this.G = aVar;
        this.H = aVar2;
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.M = eVar;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        getMenu();
        this.F.N(drawable);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setOverflowReserved(boolean z10) {
        this.E = z10;
    }

    public void setPopupTheme(@StyleRes int i10) {
        if (this.D != i10) {
            this.D = i10;
            if (i10 == 0) {
                this.C = getContext();
            } else {
                this.C = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.F = actionMenuPresenter;
        actionMenuPresenter.M(this);
    }
}

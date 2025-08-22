package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.b;
import androidx.core.view.ViewCompat;
import androidx.core.view.p3;
import d.a;
import sb.c;
import sb.d;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ActionBarContextView extends a {

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f913j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f914k;

    /* renamed from: l  reason: collision with root package name */
    private View f915l;

    /* renamed from: m  reason: collision with root package name */
    private View f916m;

    /* renamed from: n  reason: collision with root package name */
    private View f917n;

    /* renamed from: o  reason: collision with root package name */
    private LinearLayout f918o;

    /* renamed from: p  reason: collision with root package name */
    private TextView f919p;

    /* renamed from: q  reason: collision with root package name */
    private TextView f920q;

    /* renamed from: r  reason: collision with root package name */
    private int f921r;

    /* renamed from: s  reason: collision with root package name */
    private int f922s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f923t;

    /* renamed from: u  reason: collision with root package name */
    private int f924u;

    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f925a;

        /* renamed from: c  reason: collision with root package name */
        private c f927c;

        a(b bVar) {
            this.f925a = bVar;
        }

        public void onClick(View view) {
            if (this.f927c == null) {
                this.f927c = new c();
            }
            if (!this.f927c.b(d.b("androidx/appcompat/widget/ActionBarContextView$1", "onClick", new Object[]{view}))) {
                this.f925a.c();
            }
        }
    }

    public ActionBarContextView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.b.actionModeStyle);
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        e1 G = e1.G(context, attributeSet, a.m.ActionMode, i10, 0);
        ViewCompat.I1(this, G.h(a.m.ActionMode_background));
        this.f921r = G.u(a.m.ActionMode_titleTextStyle, 0);
        this.f922s = G.u(a.m.ActionMode_subtitleTextStyle, 0);
        this.f1362e = G.q(a.m.ActionMode_height, 0);
        this.f924u = G.u(a.m.ActionMode_closeItemLayout, a.j.abc_action_mode_close_item_material);
        G.I();
    }

    private void r() {
        if (this.f918o == null) {
            LayoutInflater.from(getContext()).inflate(a.j.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f918o = linearLayout;
            this.f919p = (TextView) linearLayout.findViewById(a.g.action_bar_title);
            this.f920q = (TextView) this.f918o.findViewById(a.g.action_bar_subtitle);
            if (this.f921r != 0) {
                this.f919p.setTextAppearance(getContext(), this.f921r);
            }
            if (this.f922s != 0) {
                this.f920q.setTextAppearance(getContext(), this.f922s);
            }
        }
        this.f919p.setText(this.f913j);
        this.f920q.setText(this.f914k);
        boolean z10 = !TextUtils.isEmpty(this.f913j);
        boolean z11 = !TextUtils.isEmpty(this.f914k);
        int i10 = 0;
        this.f920q.setVisibility(z11 ? 0 : 8);
        LinearLayout linearLayout2 = this.f918o;
        if (!z10 && !z11) {
            i10 = 8;
        }
        linearLayout2.setVisibility(i10);
        if (this.f918o.getParent() == null) {
            addView(this.f918o);
        }
    }

    public /* bridge */ /* synthetic */ void c(int i10) {
        super.c(i10);
    }

    public /* bridge */ /* synthetic */ boolean d() {
        return super.d();
    }

    public /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    public boolean f() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.E();
        }
        return false;
    }

    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f914k;
    }

    public CharSequence getTitle() {
        return this.f913j;
    }

    public boolean h() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.H();
        }
        return false;
    }

    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    public /* bridge */ /* synthetic */ void m() {
        super.m();
    }

    public /* bridge */ /* synthetic */ p3 n(int i10, long j10) {
        return super.n(i10, j10);
    }

    public boolean o() {
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.Q();
        }
        return false;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f1361d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.E();
            this.f1361d.F();
        }
    }

    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean b10 = p1.b(this);
        int paddingRight = b10 ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f915l;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f915l.getLayoutParams();
            int i14 = b10 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = b10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int k10 = a.k(paddingRight, i14, b10);
            paddingRight = a.k(k10 + l(this.f915l, k10, paddingTop, paddingTop2, b10), i15, b10);
        }
        int i16 = paddingRight;
        LinearLayout linearLayout = this.f918o;
        if (!(linearLayout == null || this.f917n != null || linearLayout.getVisibility() == 8)) {
            i16 += l(this.f918o, i16, paddingTop, paddingTop2, b10);
        }
        int i17 = i16;
        View view2 = this.f917n;
        if (view2 != null) {
            l(view2, i17, paddingTop, paddingTop2, b10);
        }
        int paddingLeft = b10 ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1360c;
        if (actionMenuView != null) {
            l(actionMenuView, paddingLeft, paddingTop, paddingTop2, !b10);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12 = 1073741824;
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i11) != 0) {
            int size = View.MeasureSpec.getSize(i10);
            int i13 = this.f1362e;
            if (i13 <= 0) {
                i13 = View.MeasureSpec.getSize(i11);
            }
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i14 = i13 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE);
            View view = this.f915l;
            if (view != null) {
                int j10 = j(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f915l.getLayoutParams();
                paddingLeft = j10 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f1360c;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = j(this.f1360c, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f918o;
            if (linearLayout != null && this.f917n == null) {
                if (this.f923t) {
                    this.f918o.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f918o.getMeasuredWidth();
                    boolean z10 = measuredWidth <= paddingLeft;
                    if (z10) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f918o.setVisibility(z10 ? 0 : 8);
                } else {
                    paddingLeft = j(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f917n;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i15 = layoutParams.width;
                int i16 = i15 != -2 ? 1073741824 : Integer.MIN_VALUE;
                if (i15 >= 0) {
                    paddingLeft = Math.min(i15, paddingLeft);
                }
                int i17 = layoutParams.height;
                if (i17 == -2) {
                    i12 = Integer.MIN_VALUE;
                }
                if (i17 >= 0) {
                    i14 = Math.min(i17, i14);
                }
                this.f917n.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i16), View.MeasureSpec.makeMeasureSpec(i14, i12));
            }
            if (this.f1362e <= 0) {
                int childCount = getChildCount();
                int i18 = 0;
                for (int i19 = 0; i19 < childCount; i19++) {
                    int measuredHeight = getChildAt(i19).getMeasuredHeight() + paddingTop;
                    if (measuredHeight > i18) {
                        i18 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i18);
                return;
            }
            setMeasuredDimension(size, i13);
        } else {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
    }

    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void p() {
        if (this.f915l == null) {
            t();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void q(androidx.appcompat.view.b r4) {
        /*
            r3 = this;
            android.view.View r0 = r3.f915l
            if (r0 != 0) goto L_0x0019
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r3.f924u
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r3, r2)
            r3.f915l = r0
        L_0x0015:
            r3.addView(r0)
            goto L_0x0022
        L_0x0019:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L_0x0022
            android.view.View r0 = r3.f915l
            goto L_0x0015
        L_0x0022:
            android.view.View r0 = r3.f915l
            int r1 = d.a.g.action_mode_close_button
            android.view.View r0 = r0.findViewById(r1)
            r3.f916m = r0
            androidx.appcompat.widget.ActionBarContextView$a r1 = new androidx.appcompat.widget.ActionBarContextView$a
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            android.view.Menu r4 = r4.e()
            androidx.appcompat.view.menu.f r4 = (androidx.appcompat.view.menu.f) r4
            androidx.appcompat.widget.ActionMenuPresenter r0 = r3.f1361d
            if (r0 == 0) goto L_0x0041
            r0.B()
        L_0x0041:
            androidx.appcompat.widget.ActionMenuPresenter r0 = new androidx.appcompat.widget.ActionMenuPresenter
            android.content.Context r1 = r3.getContext()
            r0.<init>(r1)
            r3.f1361d = r0
            r1 = 1
            r0.O(r1)
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r2 = -1
            r0.<init>(r1, r2)
            androidx.appcompat.widget.ActionMenuPresenter r1 = r3.f1361d
            android.content.Context r2 = r3.f1359b
            r4.c(r1, r2)
            androidx.appcompat.widget.ActionMenuPresenter r4 = r3.f1361d
            androidx.appcompat.view.menu.n r4 = r4.g(r3)
            androidx.appcompat.widget.ActionMenuView r4 = (androidx.appcompat.widget.ActionMenuView) r4
            r3.f1360c = r4
            r1 = 0
            androidx.core.view.ViewCompat.I1(r4, r1)
            androidx.appcompat.widget.ActionMenuView r4 = r3.f1360c
            r3.addView(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContextView.q(androidx.appcompat.view.b):void");
    }

    public boolean s() {
        return this.f923t;
    }

    public void setContentHeight(int i10) {
        this.f1362e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f917n;
        if (view2 != null) {
            removeView(view2);
        }
        this.f917n = view;
        if (!(view == null || (linearLayout = this.f918o) == null)) {
            removeView(linearLayout);
            this.f918o = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f914k = charSequence;
        r();
    }

    public void setTitle(CharSequence charSequence) {
        this.f913j = charSequence;
        r();
        ViewCompat.E1(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f923t) {
            requestLayout();
        }
        this.f923t = z10;
    }

    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void t() {
        removeAllViews();
        this.f917n = null;
        this.f1360c = null;
        this.f1361d = null;
        View view = this.f916m;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) null);
        }
    }
}

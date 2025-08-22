package com.google.android.material.search;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.b;
import androidx.core.view.i0;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.color.n;
import com.google.android.material.internal.c0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.j;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import v2.a;

public class SearchBar extends Toolbar {
    private static final int G5 = 53;
    private static final String M5 = "http://schemas.android.com/apk/res-auto";
    private static final int S4 = a.n.Widget_Material3_SearchBar;
    private boolean E3;
    /* access modifiers changed from: private */
    @Nullable
    public final AccessibilityManager E4;
    private MaterialShapeDrawable M3;
    /* access modifiers changed from: private */
    public final b.e M4;
    @Nullable
    private Integer O2;
    private final boolean V1;
    @Nullable
    private Drawable V2;

    /* renamed from: b2  reason: collision with root package name */
    private final boolean f24500b2;

    /* renamed from: i2  reason: collision with root package name */
    private final i f24501i2;

    /* renamed from: v2  reason: collision with root package name */
    private final Drawable f24502v2;

    /* renamed from: w2  reason: collision with root package name */
    private final boolean f24503w2;

    /* renamed from: w3  reason: collision with root package name */
    private int f24504w3;

    /* renamed from: x2  reason: collision with root package name */
    private final boolean f24505x2;

    /* renamed from: y1  reason: collision with root package name */
    private final TextView f24506y1;
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private View f24507y2;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        String f24508c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f24508c = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f24508c);
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* renamed from: m  reason: collision with root package name */
        private boolean f24509m = false;

        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        private void f0(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        /* access modifiers changed from: protected */
        public boolean a0() {
            return true;
        }

        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            boolean l10 = super.l(coordinatorLayout, view, view2);
            if (!this.f24509m && (view2 instanceof AppBarLayout)) {
                this.f24509m = true;
                f0((AppBarLayout) view2);
            }
            return l10;
        }
    }

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        public void onViewAttachedToWindow(View view) {
            androidx.core.view.accessibility.b.b(SearchBar.this.E4, SearchBar.this.M4);
        }

        public void onViewDetachedFromWindow(View view) {
            androidx.core.view.accessibility.b.g(SearchBar.this.E4, SearchBar.this.M4);
        }
    }

    public static abstract class b {
        public void a() {
        }

        public void b() {
        }
    }

    public SearchBar(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SearchBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialSearchBarStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SearchBar(@androidx.annotation.NonNull android.content.Context r10, @androidx.annotation.Nullable android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            int r6 = S4
            android.content.Context r10 = d3.a.c(r10, r11, r12, r6)
            r9.<init>(r10, r11, r12)
            r10 = -1
            r9.f24504w3 = r10
            com.google.android.material.search.a r0 = new com.google.android.material.search.a
            r0.<init>(r9)
            r9.M4 = r0
            android.content.Context r7 = r9.getContext()
            r9.E0(r11)
            int r0 = v2.a.g.ic_search_black_24
            android.graphics.drawable.Drawable r0 = e.a.b(r7, r0)
            r9.f24502v2 = r0
            com.google.android.material.search.i r0 = new com.google.android.material.search.i
            r0.<init>()
            r9.f24501i2 = r0
            int[] r2 = v2.a.o.SearchBar
            r8 = 0
            int[] r5 = new int[r8]
            r0 = r7
            r1 = r11
            r3 = r12
            r4 = r6
            android.content.res.TypedArray r0 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            com.google.android.material.shape.n$b r11 = com.google.android.material.shape.n.e(r7, r11, r12, r6)
            com.google.android.material.shape.n r11 = r11.m()
            int r12 = v2.a.o.SearchBar_elevation
            r1 = 0
            float r12 = r0.getDimension(r12, r1)
            int r1 = v2.a.o.SearchBar_defaultMarginsEnabled
            r2 = 1
            boolean r1 = r0.getBoolean(r1, r2)
            r9.f24500b2 = r1
            int r1 = v2.a.o.SearchBar_defaultScrollFlagsEnabled
            boolean r1 = r0.getBoolean(r1, r2)
            r9.E3 = r1
            int r1 = v2.a.o.SearchBar_hideNavigationIcon
            boolean r1 = r0.getBoolean(r1, r8)
            int r3 = v2.a.o.SearchBar_forceDefaultNavigationOnClickListener
            boolean r3 = r0.getBoolean(r3, r8)
            r9.f24505x2 = r3
            int r3 = v2.a.o.SearchBar_tintNavigationIcon
            boolean r3 = r0.getBoolean(r3, r2)
            r9.f24503w2 = r3
            int r3 = v2.a.o.SearchBar_navigationIconTint
            boolean r4 = r0.hasValue(r3)
            if (r4 == 0) goto L_0x007e
            int r3 = r0.getColor(r3, r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r9.O2 = r3
        L_0x007e:
            int r3 = v2.a.o.SearchBar_android_textAppearance
            int r10 = r0.getResourceId(r3, r10)
            int r3 = v2.a.o.SearchBar_android_text
            java.lang.String r3 = r0.getString(r3)
            int r4 = v2.a.o.SearchBar_android_hint
            java.lang.String r4 = r0.getString(r4)
            int r5 = v2.a.o.SearchBar_strokeWidth
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r0.getDimension(r5, r6)
            int r6 = v2.a.o.SearchBar_strokeColor
            int r6 = r0.getColor(r6, r8)
            r0.recycle()
            if (r1 != 0) goto L_0x00a6
            r9.k0()
        L_0x00a6:
            r9.setClickable(r2)
            r9.setFocusable(r2)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r7)
            int r1 = v2.a.k.mtrl_search_bar
            r0.inflate(r1, r9)
            r9.V1 = r2
            int r0 = v2.a.h.search_bar_text_view
            android.view.View r0 = r9.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r9.f24506y1 = r0
            androidx.core.view.ViewCompat.N1(r9, r12)
            r9.l0(r10, r3, r4)
            r9.j0(r11, r12, r5, r6)
            android.content.Context r10 = r9.getContext()
            java.lang.String r11 = "accessibility"
            java.lang.Object r10 = r10.getSystemService(r11)
            android.view.accessibility.AccessibilityManager r10 = (android.view.accessibility.AccessibilityManager) r10
            r9.E4 = r10
            r9.B0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void A0() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.E3) {
                if (layoutParams.c() == 0) {
                    layoutParams.h(53);
                }
            } else if (layoutParams.c() == 53) {
                layoutParams.h(0);
            }
        }
    }

    private void B0() {
        AccessibilityManager accessibilityManager = this.E4;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && this.E4.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new a());
        }
    }

    private void E0(@Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue(M5, "title") != null) {
                throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
            } else if (attributeSet.getAttributeValue(M5, "subtitle") != null) {
                throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
            }
        }
    }

    private int d0(int i10, int i11) {
        return i10 == 0 ? i11 : i10;
    }

    private ColorStateList i0(@ColorInt int i10, @ColorInt int i11) {
        int[][] iArr = {new int[]{16842919}, new int[]{16842908}, new int[0]};
        int n10 = n.n(i10, i11);
        return new ColorStateList(iArr, new int[]{n10, n10, i10});
    }

    private void j0(com.google.android.material.shape.n nVar, float f10, float f11, @ColorInt int i10) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(nVar);
        this.M3 = materialShapeDrawable;
        materialShapeDrawable.Z(getContext());
        this.M3.n0(f10);
        if (f11 >= 0.0f) {
            this.M3.D0(f11, i10);
        }
        int d10 = n.d(this, a.c.colorSurface);
        int d11 = n.d(this, a.c.colorControlHighlight);
        this.M3.o0(ColorStateList.valueOf(d10));
        ColorStateList valueOf = ColorStateList.valueOf(d11);
        MaterialShapeDrawable materialShapeDrawable2 = this.M3;
        ViewCompat.I1(this, new RippleDrawable(valueOf, materialShapeDrawable2, materialShapeDrawable2));
    }

    private void k0() {
        setNavigationIcon(getNavigationIcon() == null ? this.f24502v2 : getNavigationIcon());
        setNavigationIconDecorative(true);
    }

    private void l0(@StyleRes int i10, String str, String str2) {
        if (i10 != -1) {
            TextViewCompat.E(this.f24506y1, i10);
        }
        setText((CharSequence) str);
        setHint((CharSequence) str2);
        if (getNavigationIcon() == null) {
            i0.h((ViewGroup.MarginLayoutParams) this.f24506y1.getLayoutParams(), getResources().getDimensionPixelSize(a.f.m3_searchbar_text_margin_start_no_navigation_icon));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(boolean z10) {
        setFocusableInTouchMode(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0() {
        this.f24501i2.J(this);
    }

    private void s0() {
        View view = this.f24507y2;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
            int i10 = measuredWidth2 + measuredWidth;
            int measuredHeight = this.f24507y2.getMeasuredHeight();
            int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
            t0(this.f24507y2, measuredWidth2, measuredHeight2, i10, measuredHeight2 + measuredHeight);
        }
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton e10 = c0.e(this);
        if (e10 != null) {
            e10.setClickable(!z10);
            e10.setFocusable(!z10);
            Drawable background = e10.getBackground();
            if (background != null) {
                this.V2 = background;
            }
            e10.setBackgroundDrawable(z10 ? null : this.V2);
        }
    }

    private void t0(View view, int i10, int i11, int i12, int i13) {
        if (ViewCompat.Z(this) == 1) {
            view.layout(getMeasuredWidth() - i12, i11, getMeasuredWidth() - i10, i13);
        } else {
            view.layout(i10, i11, i12, i13);
        }
    }

    @Nullable
    private Drawable u0(@Nullable Drawable drawable) {
        int i10;
        if (!this.f24503w2 || drawable == null) {
            return drawable;
        }
        Integer num = this.O2;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = n.d(this, drawable == this.f24502v2 ? a.c.colorOnSurfaceVariant : a.c.colorOnSurface);
        }
        Drawable r10 = d.r(drawable.mutate());
        d.n(r10, i10);
        return r10;
    }

    private void v0(int i10, int i11) {
        View view = this.f24507y2;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    private void z0() {
        if (this.f24500b2 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(a.f.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(a.f.m3_searchbar_margin_vertical);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = d0(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = d0(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = d0(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = d0(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    public void C0() {
        post(new b(this));
    }

    public void D0() {
        this.f24501i2.K(this);
    }

    public void V(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        this.f24501i2.h(animatorListenerAdapter);
    }

    public void W(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        this.f24501i2.i(animatorListenerAdapter);
    }

    public void X(@NonNull b bVar) {
        this.f24501i2.j(bVar);
    }

    public void Y() {
        this.f24506y1.setText("");
    }

    @CanIgnoreReturnValue
    public boolean Z(@NonNull View view) {
        return a0(view, (AppBarLayout) null);
    }

    @CanIgnoreReturnValue
    public boolean a0(@NonNull View view, @Nullable AppBarLayout appBarLayout) {
        return b0(view, appBarLayout, false);
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.V1 && this.f24507y2 == null && !(view instanceof ActionMenuView)) {
            this.f24507y2 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    @CanIgnoreReturnValue
    public boolean b0(@NonNull View view, @Nullable AppBarLayout appBarLayout, boolean z10) {
        if ((view.getVisibility() != 0 || m0()) && !o0()) {
            return false;
        }
        this.f24501i2.H(this, view, appBarLayout, z10);
        return true;
    }

    @CanIgnoreReturnValue
    public boolean f0(@NonNull View view) {
        return g0(view, (AppBarLayout) null);
    }

    @CanIgnoreReturnValue
    public boolean g0(@NonNull View view, @Nullable AppBarLayout appBarLayout) {
        return h0(view, appBarLayout, false);
    }

    @Nullable
    public View getCenterView() {
        return this.f24507y2;
    }

    /* access modifiers changed from: package-private */
    public float getCompatElevation() {
        MaterialShapeDrawable materialShapeDrawable = this.M3;
        return materialShapeDrawable != null ? materialShapeDrawable.x() : ViewCompat.R(this);
    }

    public float getCornerSize() {
        return this.M3.S();
    }

    @Nullable
    public CharSequence getHint() {
        return this.f24506y1.getHint();
    }

    /* access modifiers changed from: package-private */
    public int getMenuResId() {
        return this.f24504w3;
    }

    @ColorInt
    public int getStrokeColor() {
        return this.M3.N().getDefaultColor();
    }

    @Dimension
    public float getStrokeWidth() {
        return this.M3.Q();
    }

    @Nullable
    public CharSequence getText() {
        return this.f24506y1.getText();
    }

    @NonNull
    public TextView getTextView() {
        return this.f24506y1;
    }

    @CanIgnoreReturnValue
    public boolean h0(@NonNull View view, @Nullable AppBarLayout appBarLayout, boolean z10) {
        if ((view.getVisibility() == 0 || o0()) && !m0()) {
            return false;
        }
        this.f24501i2.I(this, view, appBarLayout, z10);
        return true;
    }

    public boolean m0() {
        return this.f24501i2.x();
    }

    public boolean n0() {
        return this.E3;
    }

    public boolean o0() {
        return this.f24501i2.y();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.M3);
        z0();
        A0();
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        CharSequence text = getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(isEmpty);
        }
        if (isEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        s0();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        v0(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        setText((CharSequence) savedState.f24508c);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.f24508c = text == null ? null : text.toString();
        return savedState;
    }

    public boolean p0() {
        return this.f24501i2.z();
    }

    public void setCenterView(@Nullable View view) {
        View view2 = this.f24507y2;
        if (view2 != null) {
            removeView(view2);
            this.f24507y2 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.E3 = z10;
        A0();
    }

    @RequiresApi(21)
    public void setElevation(float f10) {
        super.setElevation(f10);
        MaterialShapeDrawable materialShapeDrawable = this.M3;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.n0(f10);
        }
    }

    public void setHint(@StringRes int i10) {
        this.f24506y1.setHint(i10);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.f24506y1.setHint(charSequence);
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(u0(drawable));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (!this.f24505x2) {
            super.setNavigationOnClickListener(onClickListener);
            setNavigationIconDecorative(onClickListener == null);
        }
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        this.f24501i2.G(z10);
    }

    public void setStrokeColor(@ColorInt int i10) {
        if (getStrokeColor() != i10) {
            this.M3.F0(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(@Dimension float f10) {
        if (getStrokeWidth() != f10) {
            this.M3.I0(f10);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(@StringRes int i10) {
        this.f24506y1.setText(i10);
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.f24506y1.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
    }

    public boolean w0(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        return this.f24501i2.D(animatorListenerAdapter);
    }

    public void x(@MenuRes int i10) {
        super.x(i10);
        this.f24504w3 = i10;
    }

    public boolean x0(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        return this.f24501i2.E(animatorListenerAdapter);
    }

    public boolean y0(@NonNull b bVar) {
        return this.f24501i2.F(bVar);
    }
}

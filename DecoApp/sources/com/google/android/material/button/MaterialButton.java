package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.shape.j;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import v2.a;

public class MaterialButton extends AppCompatButton implements Checkable, r {
    private static final int A = a.n.Widget_MaterialComponents_Button;

    /* renamed from: r  reason: collision with root package name */
    private static final int[] f22975r = {16842911};

    /* renamed from: s  reason: collision with root package name */
    private static final int[] f22976s = {16842912};

    /* renamed from: t  reason: collision with root package name */
    public static final int f22977t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f22978u = 2;

    /* renamed from: v  reason: collision with root package name */
    public static final int f22979v = 3;

    /* renamed from: w  reason: collision with root package name */
    public static final int f22980w = 4;

    /* renamed from: x  reason: collision with root package name */
    public static final int f22981x = 16;

    /* renamed from: y  reason: collision with root package name */
    public static final int f22982y = 32;

    /* renamed from: z  reason: collision with root package name */
    private static final String f22983z = "MaterialButton";
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final a f22984d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final LinkedHashSet<a> f22985e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private b f22986f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private PorterDuff.Mode f22987g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private ColorStateList f22988h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Drawable f22989i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f22990j;
    @Px

    /* renamed from: k  reason: collision with root package name */
    private int f22991k;
    @Px

    /* renamed from: l  reason: collision with root package name */
    private int f22992l;
    @Px

    /* renamed from: m  reason: collision with root package name */
    private int f22993m;
    @Px

    /* renamed from: n  reason: collision with root package name */
    private int f22994n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f22995o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f22996p;

    /* renamed from: q  reason: collision with root package name */
    private int f22997q;

    @Retention(RetentionPolicy.SOURCE)
    public @interface IconGravity {
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        boolean f22998c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @NonNull
            /* renamed from: a */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @NonNull
            /* renamed from: b */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @NonNull
            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            c(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void c(@NonNull Parcel parcel) {
            boolean z10 = true;
            if (parcel.readInt() != 1) {
                z10 = false;
            }
            this.f22998c = z10;
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f22998c ? 1 : 0);
        }
    }

    public interface a {
        void a(MaterialButton materialButton, boolean z10);
    }

    interface b {
        void a(MaterialButton materialButton, boolean z10);
    }

    public MaterialButton(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialButtonStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialButton(@androidx.annotation.NonNull android.content.Context r9, @androidx.annotation.Nullable android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            int r6 = A
            android.content.Context r9 = d3.a.c(r9, r10, r11, r6)
            r8.<init>(r9, r10, r11)
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f22985e = r9
            r9 = 0
            r8.f22995o = r9
            r8.f22996p = r9
            android.content.Context r7 = r8.getContext()
            int[] r2 = v2.a.o.MaterialButton
            int[] r5 = new int[r9]
            r0 = r7
            r1 = r10
            r3 = r11
            r4 = r6
            android.content.res.TypedArray r0 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r1 = v2.a.o.MaterialButton_iconPadding
            int r1 = r0.getDimensionPixelSize(r1, r9)
            r8.f22994n = r1
            int r1 = v2.a.o.MaterialButton_iconTintMode
            r2 = -1
            int r1 = r0.getInt(r1, r2)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r1 = com.google.android.material.internal.j0.r(r1, r2)
            r8.f22987g = r1
            android.content.Context r1 = r8.getContext()
            int r2 = v2.a.o.MaterialButton_iconTint
            android.content.res.ColorStateList r1 = com.google.android.material.resources.c.a(r1, r0, r2)
            r8.f22988h = r1
            android.content.Context r1 = r8.getContext()
            int r2 = v2.a.o.MaterialButton_icon
            android.graphics.drawable.Drawable r1 = com.google.android.material.resources.c.e(r1, r0, r2)
            r8.f22989i = r1
            int r1 = v2.a.o.MaterialButton_iconGravity
            r2 = 1
            int r1 = r0.getInteger(r1, r2)
            r8.f22997q = r1
            int r1 = v2.a.o.MaterialButton_iconSize
            int r1 = r0.getDimensionPixelSize(r1, r9)
            r8.f22991k = r1
            com.google.android.material.shape.n$b r10 = com.google.android.material.shape.n.e(r7, r10, r11, r6)
            com.google.android.material.shape.n r10 = r10.m()
            com.google.android.material.button.a r11 = new com.google.android.material.button.a
            r11.<init>(r8, r10)
            r8.f22984d = r11
            r11.r(r0)
            r0.recycle()
            int r10 = r8.f22994n
            r8.setCompoundDrawablePadding(r10)
            android.graphics.drawable.Drawable r10 = r8.f22989i
            if (r10 == 0) goto L_0x0084
            r9 = r2
        L_0x0084:
            r8.m(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private boolean e() {
        int i10 = this.f22997q;
        return i10 == 3 || i10 == 4;
    }

    private boolean f() {
        int i10 = this.f22997q;
        return i10 == 1 || i10 == 2;
    }

    private boolean g() {
        int i10 = this.f22997q;
        return i10 == 16 || i10 == 32;
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & d0.f9816d;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            f10 = Math.max(f10, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil((double) f10);
    }

    private boolean h() {
        return ViewCompat.Z(this) == 1;
    }

    private boolean j() {
        a aVar = this.f22984d;
        return aVar != null && !aVar.o();
    }

    private void l() {
        if (f()) {
            TextViewCompat.w(this, this.f22989i, (Drawable) null, (Drawable) null, (Drawable) null);
        } else if (e()) {
            TextViewCompat.w(this, (Drawable) null, (Drawable) null, this.f22989i, (Drawable) null);
        } else if (g()) {
            TextViewCompat.w(this, (Drawable) null, this.f22989i, (Drawable) null, (Drawable) null);
        }
    }

    private void m(boolean z10) {
        Drawable drawable = this.f22989i;
        boolean z11 = true;
        if (drawable != null) {
            Drawable mutate = d.r(drawable).mutate();
            this.f22989i = mutate;
            d.o(mutate, this.f22988h);
            PorterDuff.Mode mode = this.f22987g;
            if (mode != null) {
                d.p(this.f22989i, mode);
            }
            int i10 = this.f22991k;
            if (i10 == 0) {
                i10 = this.f22989i.getIntrinsicWidth();
            }
            int i11 = this.f22991k;
            if (i11 == 0) {
                i11 = this.f22989i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f22989i;
            int i12 = this.f22992l;
            int i13 = this.f22993m;
            drawable2.setBounds(i12, i13, i10 + i12, i11 + i13);
            this.f22989i.setVisible(true, z10);
        }
        if (z10) {
            l();
            return;
        }
        Drawable[] h10 = TextViewCompat.h(this);
        Drawable drawable3 = h10[0];
        Drawable drawable4 = h10[1];
        Drawable drawable5 = h10[2];
        if ((!f() || drawable3 == this.f22989i) && ((!e() || drawable5 == this.f22989i) && (!g() || drawable4 == this.f22989i))) {
            z11 = false;
        }
        if (z11) {
            l();
        }
    }

    private void n(int i10, int i11) {
        if (this.f22989i != null && getLayout() != null) {
            if (f() || e()) {
                this.f22993m = 0;
                Layout.Alignment actualTextAlignment = getActualTextAlignment();
                int i12 = this.f22997q;
                boolean z10 = true;
                if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
                    this.f22992l = 0;
                } else {
                    int i13 = this.f22991k;
                    if (i13 == 0) {
                        i13 = this.f22989i.getIntrinsicWidth();
                    }
                    int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - ViewCompat.j0(this)) - i13) - this.f22994n) - ViewCompat.k0(this);
                    if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
                        textLayoutWidth /= 2;
                    }
                    boolean h10 = h();
                    if (this.f22997q != 4) {
                        z10 = false;
                    }
                    if (h10 != z10) {
                        textLayoutWidth = -textLayoutWidth;
                    }
                    if (this.f22992l != textLayoutWidth) {
                        this.f22992l = textLayoutWidth;
                        m(false);
                        return;
                    }
                    return;
                }
            } else if (g()) {
                this.f22992l = 0;
                if (this.f22997q == 16) {
                    this.f22993m = 0;
                } else {
                    int i14 = this.f22991k;
                    if (i14 == 0) {
                        i14 = this.f22989i.getIntrinsicHeight();
                    }
                    int max = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - i14) - this.f22994n) - getPaddingBottom()) / 2);
                    if (this.f22993m != max) {
                        this.f22993m = max;
                        m(false);
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
            m(false);
        }
    }

    public void a(@NonNull a aVar) {
        this.f22985e.add(aVar);
    }

    public void c() {
        this.f22985e.clear();
    }

    public boolean d() {
        a aVar = this.f22984d;
        return aVar != null && aVar.p();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.f22990j)) {
            return this.f22990j;
        }
        return (d() ? CompoundButton.class : Button.class).getName();
    }

    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Px
    public int getCornerRadius() {
        if (j()) {
            return this.f22984d.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f22989i;
    }

    public int getIconGravity() {
        return this.f22997q;
    }

    @Px
    public int getIconPadding() {
        return this.f22994n;
    }

    @Px
    public int getIconSize() {
        return this.f22991k;
    }

    public ColorStateList getIconTint() {
        return this.f22988h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f22987g;
    }

    @Dimension
    public int getInsetBottom() {
        return this.f22984d.c();
    }

    @Dimension
    public int getInsetTop() {
        return this.f22984d.d();
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (j()) {
            return this.f22984d.h();
        }
        return null;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        if (j()) {
            return this.f22984d.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (j()) {
            return this.f22984d.j();
        }
        return null;
    }

    @Px
    public int getStrokeWidth() {
        if (j()) {
            return this.f22984d.k();
        }
        return 0;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ColorStateList getSupportBackgroundTintList() {
        return j() ? this.f22984d.l() : super.getSupportBackgroundTintList();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return j() ? this.f22984d.m() : super.getSupportBackgroundTintMode();
    }

    public boolean i() {
        return this.f22984d.q();
    }

    public boolean isChecked() {
        return this.f22995o;
    }

    public void k(@NonNull a aVar) {
        this.f22985e.remove(aVar);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (j()) {
            j.f(this, this.f22984d.f());
        }
    }

    /* access modifiers changed from: protected */
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (d()) {
            View.mergeDrawableStates(onCreateDrawableState, f22975r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f22976s);
        }
        return onCreateDrawableState;
    }

    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(d());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        n(getMeasuredWidth(), getMeasuredHeight());
    }

    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        setChecked(savedState.f22998c);
    }

    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22998c = this.f22995o;
        return savedState;
    }

    /* access modifiers changed from: protected */
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        n(getMeasuredWidth(), getMeasuredHeight());
    }

    public boolean performClick() {
        if (this.f22984d.q()) {
            toggle();
        }
        return super.performClick();
    }

    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f22989i != null) {
            if (this.f22989i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void setA11yClassName(@Nullable String str) {
        this.f22990j = str;
    }

    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundColor(@ColorInt int i10) {
        if (j()) {
            this.f22984d.s(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (j()) {
            if (drawable != getBackground()) {
                Log.w(f22983z, "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f22984d.t();
            } else {
                getBackground().setState(drawable.getState());
                return;
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        setBackgroundDrawable(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (j()) {
            this.f22984d.u(z10);
        }
    }

    public void setChecked(boolean z10) {
        if (d() && isEnabled() && this.f22995o != z10) {
            this.f22995o = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).p(this, this.f22995o);
            }
            if (!this.f22996p) {
                this.f22996p = true;
                Iterator<a> it2 = this.f22985e.iterator();
                while (it2.hasNext()) {
                    it2.next().a(this, this.f22995o);
                }
                this.f22996p = false;
            }
        }
    }

    public void setCornerRadius(@Px int i10) {
        if (j()) {
            this.f22984d.v(i10);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i10) {
        if (j()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @RequiresApi(21)
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (j()) {
            this.f22984d.f().n0(f10);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.f22989i != drawable) {
            this.f22989i = drawable;
            m(true);
            n(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f22997q != i10) {
            this.f22997q = i10;
            n(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@Px int i10) {
        if (this.f22994n != i10) {
            this.f22994n = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(@DrawableRes int i10) {
        setIcon(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public void setIconSize(@Px int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f22991k != i10) {
            this.f22991k = i10;
            m(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f22988h != colorStateList) {
            this.f22988h = colorStateList;
            m(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f22987g != mode) {
            this.f22987g = mode;
            m(false);
        }
    }

    public void setIconTintResource(@ColorRes int i10) {
        setIconTint(e.a.a(getContext(), i10));
    }

    public void setInsetBottom(@Dimension int i10) {
        this.f22984d.w(i10);
    }

    public void setInsetTop(@Dimension int i10) {
        this.f22984d.x(i10);
    }

    /* access modifiers changed from: package-private */
    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    /* access modifiers changed from: package-private */
    public void setOnPressedChangeListenerInternal(@Nullable b bVar) {
        this.f22986f = bVar;
    }

    public void setPressed(boolean z10) {
        b bVar = this.f22986f;
        if (bVar != null) {
            bVar.a(this, z10);
        }
        super.setPressed(z10);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (j()) {
            this.f22984d.y(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i10) {
        if (j()) {
            setRippleColor(e.a.a(getContext(), i10));
        }
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        if (j()) {
            this.f22984d.z(nVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    /* access modifiers changed from: package-private */
    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (j()) {
            this.f22984d.A(z10);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (j()) {
            this.f22984d.B(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i10) {
        if (j()) {
            setStrokeColor(e.a.a(getContext(), i10));
        }
    }

    public void setStrokeWidth(@Px int i10) {
        if (j()) {
            this.f22984d.C(i10);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i10) {
        if (j()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (j()) {
            this.f22984d.D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (j()) {
            this.f22984d.E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @RequiresApi(17)
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        n(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f22984d.F(z10);
    }

    public void toggle() {
        setChecked(!this.f22995o);
    }
}

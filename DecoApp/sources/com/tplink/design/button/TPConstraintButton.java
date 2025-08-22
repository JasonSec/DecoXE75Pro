package com.tplink.design.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.j;
import com.google.android.material.shape.n;
import e.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import yb.b;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010O\u001a\u00020L\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010T\u0012\b\b\u0002\u0010V\u001a\u00020\u0015\u0012\b\b\u0002\u0010W\u001a\u00020\u0015¢\u0006\u0004\bX\u0010YJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0012\u0010\u001c\u001a\u00020\b2\b\b\u0001\u0010\u001b\u001a\u00020\u0015H\u0016J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0018\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0014J0\u0010&\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015H\u0014J\b\u0010'\u001a\u00020\bH\u0014J\u0010\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016J\u0010\u0010+\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\b\u0010,\u001a\u0004\u0018\u00010\rJ\u0010\u0010-\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\b\u0010.\u001a\u0004\u0018\u00010\u0011J\u0010\u0010/\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\u0010\u00101\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010\rJ\u0012\u00103\u001a\u00020\b2\b\b\u0001\u00102\u001a\u00020\u0015H\u0016J\b\u00104\u001a\u0004\u0018\u00010\rJ\u0010\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010\rJ\u0012\u00108\u001a\u00020\b2\b\b\u0001\u00107\u001a\u00020\u0015H\u0016J\b\u00109\u001a\u0004\u0018\u00010\rJ\u0010\u0010;\u001a\u00020\b2\b\b\u0001\u0010:\u001a\u00020\u0015J\u0010\u0010=\u001a\u00020\b2\b\b\u0001\u0010<\u001a\u00020\u0015J\b\u0010>\u001a\u00020\u0015H\u0007J\u0010\u0010@\u001a\u00020\b2\b\b\u0001\u0010?\u001a\u00020\u0015J\u0010\u0010B\u001a\u00020\b2\b\b\u0001\u0010A\u001a\u00020\u0015J\b\u0010C\u001a\u00020\u0015H\u0007J\u0010\u0010E\u001a\u00020\b2\b\b\u0001\u0010D\u001a\u00020\u0015J\b\u0010F\u001a\u00020\u0015H\u0007J\u0010\u0010H\u001a\u00020\b2\b\b\u0001\u0010G\u001a\u00020\u0015J\b\u0010I\u001a\u00020\u0015H\u0007J\b\u0010K\u001a\u0004\u0018\u00010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006Z"}, d2 = {"Lcom/tplink/design/button/TPConstraintButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "getA11yClassName", "", "F", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Lkotlin/d1;", "onInitializeAccessibilityNodeInfo", "Landroid/view/accessibility/AccessibilityEvent;", "event", "onInitializeAccessibilityEvent", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "getBackgroundTintList", "Landroid/graphics/PorterDuff$Mode;", "tintMode", "setBackgroundTintMode", "getBackgroundTintMode", "", "color", "setBackgroundColor", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "backgroundResourceId", "setBackgroundResource", "setBackgroundDrawable", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "changed", "left", "top", "right", "bottom", "onLayout", "onAttachedToWindow", "", "elevation", "setElevation", "setSupportBackgroundTintList", "getSupportBackgroundTintList", "setSupportBackgroundTintMode", "getSupportBackgroundTintMode", "setInternalBackground", "rippleColor", "setRippleColor", "rippleColorResourceId", "setRippleColorResource", "getRippleColor", "strokeColor", "setStrokeColor", "strokeColorResourceId", "setStrokeColorResource", "getStrokeColor", "strokeWidth", "setStrokeWidth", "strokeWidthResourceId", "setStrokeWidthResource", "getStrokeWidth", "cornerRadius", "setCornerRadius", "cornerRadiusResourceId", "setCornerRadiusResource", "getCornerRadius", "insetBottom", "setInsetBottom", "getInsetBottom", "insetTop", "setInsetTop", "getInsetTop", "Lcom/google/android/material/shape/n;", "getShapeAppearanceModel", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "Lcom/tplink/design/button/a;", "J", "Lcom/tplink/design/button/a;", "constraintButtonHelper", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public abstract class TPConstraintButton extends ConstraintLayout {
    @NotNull
    private Context I;
    @Nullable
    private a J;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPConstraintButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPConstraintButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPConstraintButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPConstraintButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.I = context;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.I = context2;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPConstraintButton, i10, i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…    defStyleRes\n        )");
        n m10 = n.e(getContext(), attributeSet, i10, i11).m();
        f0.o(m10, "builder(getContext(), at…ttr, defStyleRes).build()");
        a aVar = new a(this, m10);
        this.J = aVar;
        aVar.p(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPConstraintButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_Button : i11);
    }

    private final boolean F() {
        a aVar = this.J;
        if (aVar != null) {
            f0.m(aVar);
            if (!aVar.o()) {
                return true;
            }
        }
        return false;
    }

    private final String getA11yClassName() {
        String name = Button.class.getName();
        f0.o(name, "Button::class.java.name");
        return name;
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
    public final int getCornerRadius() {
        a aVar;
        if (!F() || (aVar = this.J) == null) {
            return 0;
        }
        return aVar.b();
    }

    @Dimension
    public final int getInsetBottom() {
        a aVar = this.J;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    @Dimension
    public final int getInsetTop() {
        a aVar = this.J;
        if (aVar != null) {
            return aVar.d();
        }
        return 0;
    }

    @Nullable
    public final ColorStateList getRippleColor() {
        a aVar;
        if (!F() || (aVar = this.J) == null) {
            return null;
        }
        return aVar.h();
    }

    @Nullable
    public final n getShapeAppearanceModel() {
        a aVar = this.J;
        if (aVar != null) {
            return aVar.i();
        }
        return null;
    }

    @Nullable
    public final ColorStateList getStrokeColor() {
        a aVar;
        if (!F() || (aVar = this.J) == null) {
            return null;
        }
        return aVar.j();
    }

    @Px
    public final int getStrokeWidth() {
        a aVar;
        if (!F() || (aVar = this.J) == null) {
            return 0;
        }
        return aVar.k();
    }

    @Nullable
    public final ColorStateList getSupportBackgroundTintList() {
        if (!F()) {
            return super.getBackgroundTintList();
        }
        a aVar = this.J;
        if (aVar != null) {
            return aVar.l();
        }
        return null;
    }

    @Nullable
    public final PorterDuff.Mode getSupportBackgroundTintMode() {
        if (!F()) {
            return super.getBackgroundTintMode();
        }
        a aVar = this.J;
        if (aVar != null) {
            return aVar.m();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (F()) {
            a aVar = this.J;
            f0.m(aVar);
            MaterialShapeDrawable f10 = aVar.f();
            f0.m(f10);
            j.f(this, f10);
        }
    }

    public void onInitializeAccessibilityEvent(@Nullable AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent != null) {
            accessibilityEvent.setClassName(getA11yClassName());
        }
    }

    public void onInitializeAccessibilityNodeInfo(@Nullable AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setClassName(getA11yClassName());
        }
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setClickable(isClickable());
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        a aVar = this.J;
        if (aVar != null) {
            aVar.F(View.MeasureSpec.getMode(i10));
        }
    }

    public void setBackground(@NotNull Drawable drawable) {
        f0.p(drawable, "background");
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundColor(int i10) {
        if (F()) {
            a aVar = this.J;
            if (aVar != null) {
                aVar.q(i10);
                return;
            }
            return;
        }
        super.setBackgroundColor(i10);
    }

    public void setBackgroundDrawable(@NotNull Drawable drawable) {
        f0.p(drawable, "background");
        if (F()) {
            if (drawable != getBackground()) {
                a aVar = this.J;
                if (aVar != null) {
                    aVar.r();
                }
            } else {
                getBackground().setState(drawable.getState());
                return;
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        Drawable b10 = i10 != 0 ? a.b(this.I, i10) : null;
        f0.m(b10);
        setBackgroundDrawable(b10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public final void setCornerRadius(@Px int i10) {
        a aVar;
        if (F() && (aVar = this.J) != null) {
            aVar.s(i10);
        }
    }

    public final void setCornerRadiusResource(@DimenRes int i10) {
        if (F()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setElevation(float f10) {
        super.setElevation(f10);
        if (F()) {
            a aVar = this.J;
            MaterialShapeDrawable f11 = aVar != null ? aVar.f() : null;
            if (f11 != null) {
                f11.n0(f10);
            }
        }
    }

    public final void setInsetBottom(@Dimension int i10) {
        a aVar = this.J;
        if (aVar != null) {
            aVar.t(i10);
        }
    }

    public final void setInsetTop(@Dimension int i10) {
        a aVar = this.J;
        if (aVar != null) {
            aVar.u(i10);
        }
    }

    public final void setInternalBackground(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public final void setRippleColor(@Nullable ColorStateList colorStateList) {
        a aVar;
        if (F() && (aVar = this.J) != null) {
            aVar.v(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i10) {
        if (F()) {
            setRippleColor(a.a(this.I, i10));
        }
    }

    public final void setStrokeColor(@Nullable ColorStateList colorStateList) {
        a aVar;
        if (F() && (aVar = this.J) != null) {
            aVar.x(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i10) {
        if (F()) {
            setStrokeColor(a.a(this.I, i10));
        }
    }

    public final void setStrokeWidth(@Px int i10) {
        a aVar;
        if (F() && (aVar = this.J) != null) {
            aVar.y(i10);
        }
    }

    public final void setStrokeWidthResource(@DimenRes int i10) {
        if (F()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    public final void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (F()) {
            a aVar = this.J;
            if (aVar != null) {
                aVar.z(colorStateList);
                return;
            }
            return;
        }
        super.setBackgroundTintList(colorStateList);
    }

    public final void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (F()) {
            a aVar = this.J;
            if (aVar != null) {
                aVar.A(mode);
                return;
            }
            return;
        }
        super.setBackgroundTintMode(mode);
    }
}

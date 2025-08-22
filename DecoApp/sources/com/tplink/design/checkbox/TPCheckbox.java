package com.tplink.design.checkbox;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.DrawableRes;
import androidx.core.app.NotificationCompat;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.tplink.design.extentions.TPDesignCompoundButtonHelper;
import e.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import yb.b;
import yb.d;
import yb.h;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u00105\u001a\u000204\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00108\u001a\u00020\u0018¢\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0014J\b\u0010\u0006\u001a\u00020\u0003H\u0014J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0014J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\fJ\u0012\u0010\u001a\u001a\u00020\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0016J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010 \u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0018H\u0016J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0018H\u0016J\b\u0010$\u001a\u00020\u0018H\u0016J\b\u0010%\u001a\u00020\u0018H\u0016R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R$\u00103\u001a\u0004\u0018\u00010,8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006;"}, d2 = {"Lcom/tplink/design/checkbox/TPCheckbox;", "Lcom/google/android/material/checkbox/MaterialCheckBox;", "Lyb/d;", "Lkotlin/d1;", "v", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "performClick", "checked", "setChecked", "enabled", "setEnabled", "w", "loading", "setStateLoading", "loadingEnable", "setLoadingEnable", "", "resId", "setLoadingDrawableResource", "Landroid/graphics/drawable/Drawable;", "loadingDrawable", "setLoadingDrawable", "Lcom/tplink/design/extentions/b;", "listener", "setOnUserCheckedChangeListener", "resid", "setBackgroundResource", "setBackgroundResourceHighContrast", "getBackgroundResourceHighContrast", "getBackgroundResourceByMode", "Lyb/h;", "G", "Lkotlin/p;", "getBackgroundHelper", "()Lyb/h;", "backgroundHelper", "Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "H", "Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "getDesignCompoundButtonHelper", "()Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "setDesignCompoundButtonHelper", "(Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;)V", "designCompoundButtonHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPCheckbox extends MaterialCheckBox implements d {
    @NotNull
    private final p G;
    @Nullable
    private TPDesignCompoundButtonHelper H;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCheckbox(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCheckbox(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCheckbox(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(b.a(context, attributeSet, i10, 0), attributeSet, i10);
        f0.p(context, "context");
        this.G = r.a(new TPCheckbox$backgroundHelper$2(this));
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = new TPDesignCompoundButtonHelper(this);
        this.H = tPDesignCompoundButtonHelper;
        tPDesignCompoundButtonHelper.q(attributeSet, i10);
        h.d(getBackgroundHelper(), attributeSet, i10, 0, 4, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPCheckbox(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.checkboxStyle : i10);
    }

    private final h getBackgroundHelper() {
        return (h) this.G.getValue();
    }

    private final void v() {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.n();
        }
    }

    public int getBackgroundResourceByMode() {
        return getBackgroundHelper().a();
    }

    public int getBackgroundResourceHighContrast() {
        return getBackgroundHelper().b();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final TPDesignCompoundButtonHelper getDesignCompoundButtonHelper() {
        return this.H;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.r();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.s();
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        if (isEnabled()) {
            TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
            if (tPDesignCompoundButtonHelper != null) {
                tPDesignCompoundButtonHelper.C();
            }
            super.onDraw(canvas);
            TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper2 = this.H;
            if (tPDesignCompoundButtonHelper2 != null) {
                tPDesignCompoundButtonHelper2.c(canvas);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    public boolean onTouchEvent(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, NotificationCompat.f8192u0);
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.o(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean performClick() {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null && tPDesignCompoundButtonHelper.p()) {
            return false;
        }
        v();
        return super.performClick();
    }

    public void setBackgroundResource(int i10) {
        getBackgroundHelper().e(i10);
        super.setBackgroundResource(getBackgroundHelper().a());
    }

    public void setBackgroundResourceHighContrast(int i10) {
        getBackgroundHelper().f(i10);
        super.setBackgroundResource(getBackgroundHelper().a());
    }

    public void setChecked(boolean z10) {
        boolean isChecked = isChecked();
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        boolean f10 = tPDesignCompoundButtonHelper != null ? tPDesignCompoundButtonHelper.f() : false;
        super.setChecked(z10);
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper2 = this.H;
        if (tPDesignCompoundButtonHelper2 != null) {
            tPDesignCompoundButtonHelper2.t(isChecked, f10, z10);
        }
    }

    /* access modifiers changed from: protected */
    public final void setDesignCompoundButtonHelper(@Nullable TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper) {
        this.H = tPDesignCompoundButtonHelper;
    }

    public void setEnabled(boolean z10) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper;
        super.setEnabled(z10);
        if (!z10 && (tPDesignCompoundButtonHelper = this.H) != null) {
            tPDesignCompoundButtonHelper.z(false);
        }
    }

    public void setLoadingDrawable(@Nullable Drawable drawable) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.u(drawable);
        }
    }

    public void setLoadingDrawableResource(@DrawableRes int i10) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.u(a.b(getContext(), i10));
        }
    }

    public final void setLoadingEnable(boolean z10) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.v(z10);
        }
    }

    public final void setOnUserCheckedChangeListener(@Nullable com.tplink.design.extentions.b bVar) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.w(bVar);
        }
    }

    public final void setStateLoading(boolean z10) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.z(z10);
        }
    }

    public final boolean w() {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.H;
        if (tPDesignCompoundButtonHelper != null) {
            return tPDesignCompoundButtonHelper.p();
        }
        return false;
    }
}

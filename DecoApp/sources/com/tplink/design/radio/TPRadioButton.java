package com.tplink.design.radio;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.tplink.design.extentions.TPDesignCompoundButtonHelper;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010,\u001a\u00020\u001d¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0014J\b\u0010\u0005\u001a\u00020\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000bJ\u0012\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0016R$\u0010'\u001a\u0004\u0018\u00010 8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006/"}, d2 = {"Lcom/tplink/design/radio/TPRadioButton;", "Lcom/google/android/material/radiobutton/MaterialRadioButton;", "Lkotlin/d1;", "c", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "performClick", "checked", "setChecked", "enabled", "setEnabled", "d", "loading", "setStateLoading", "loadingEnable", "setLoadingEnable", "Landroid/graphics/drawable/Drawable;", "loadingDrawable", "setLoadingDrawable", "Lcom/tplink/design/extentions/b;", "listener", "setOnUserCheckedChangeListener", "", "resId", "setLoadingDrawableResource", "Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "i", "Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "getDesignCompoundButtonHelper", "()Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "setDesignCompoundButtonHelper", "(Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;)V", "designCompoundButtonHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPRadioButton extends MaterialRadioButton {
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private TPDesignCompoundButtonHelper f46628i;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPRadioButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPRadioButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPRadioButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = new TPDesignCompoundButtonHelper(this);
        this.f46628i = tPDesignCompoundButtonHelper;
        tPDesignCompoundButtonHelper.q(attributeSet, i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPRadioButton(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.radioButtonStyle : i10);
    }

    private final void c() {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.n();
        }
    }

    public final boolean d() {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            return tPDesignCompoundButtonHelper.p();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final TPDesignCompoundButtonHelper getDesignCompoundButtonHelper() {
        return this.f46628i;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.r();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.s();
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        if (isEnabled()) {
            TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
            if (tPDesignCompoundButtonHelper != null) {
                tPDesignCompoundButtonHelper.C();
            }
            super.onDraw(canvas);
            TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper2 = this.f46628i;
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
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.o(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean performClick() {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null && tPDesignCompoundButtonHelper.p()) {
            return false;
        }
        c();
        return super.performClick();
    }

    public void setChecked(boolean z10) {
        boolean isChecked = isChecked();
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        boolean f10 = tPDesignCompoundButtonHelper != null ? tPDesignCompoundButtonHelper.f() : false;
        super.setChecked(z10);
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper2 = this.f46628i;
        if (tPDesignCompoundButtonHelper2 != null) {
            tPDesignCompoundButtonHelper2.t(isChecked, f10, z10);
        }
    }

    /* access modifiers changed from: protected */
    public final void setDesignCompoundButtonHelper(@Nullable TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper) {
        this.f46628i = tPDesignCompoundButtonHelper;
    }

    public void setEnabled(boolean z10) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper;
        super.setEnabled(z10);
        if (!z10 && (tPDesignCompoundButtonHelper = this.f46628i) != null) {
            tPDesignCompoundButtonHelper.z(false);
        }
    }

    public void setLoadingDrawable(@Nullable Drawable drawable) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.u(drawable);
        }
    }

    public void setLoadingDrawableResource(int i10) {
    }

    public final void setLoadingEnable(boolean z10) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.v(z10);
        }
    }

    public final void setOnUserCheckedChangeListener(@Nullable com.tplink.design.extentions.b bVar) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.w(bVar);
        }
    }

    public final void setStateLoading(boolean z10) {
        TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper = this.f46628i;
        if (tPDesignCompoundButtonHelper != null) {
            tPDesignCompoundButtonHelper.z(z10);
        }
    }
}

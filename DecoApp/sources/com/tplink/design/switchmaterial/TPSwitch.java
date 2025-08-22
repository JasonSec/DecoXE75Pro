package com.tplink.design.switchmaterial;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.DrawableRes;
import com.google.android.material.color.n;
import com.google.android.material.internal.j0;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.tplink.design.extentions.e;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 72\u00020\u0001:\u00018B'\b\u0007\u0012\u0006\u00101\u001a\u000200\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020 ¢\u0006\u0004\b5\u00106J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0014J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0006\u0010\u0015\u001a\u00020\u000eJ\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000eJ\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000eJ\u0012\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0012\u0010\"\u001a\u00020\u00062\b\b\u0001\u0010!\u001a\u00020 H\u0016J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u000eH\u0016R$\u0010,\u001a\u0004\u0018\u00010%8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00069"}, d2 = {"Lcom/tplink/design/switchmaterial/TPSwitch;", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "Landroid/content/res/ColorStateList;", "getCustomThemeColorsThumbTintList", "Lz2/a;", "getElevationOverlayProviderInternal", "Lkotlin/d1;", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "performClick", "checked", "setChecked", "enabled", "setEnabled", "r", "loading", "setStateLoading", "loadingEnable", "setLoadingEnable", "Landroid/graphics/drawable/Drawable;", "loadingDrawable", "setLoadingDrawable", "Lcom/tplink/design/extentions/b;", "listener", "setOnUserCheckedChangeListener", "", "resId", "setLoadingDrawableResource", "useMaterialThemeColors", "setUseMaterialThemeColors", "Lcom/tplink/design/extentions/e;", "E4", "Lcom/tplink/design/extentions/e;", "getSwitchHelper", "()Lcom/tplink/design/extentions/e;", "setSwitchHelper", "(Lcom/tplink/design/extentions/e;)V", "switchHelper", "M4", "Landroid/content/res/ColorStateList;", "customThemeColorsThumbTintList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "S4", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPSwitch extends SwitchMaterial {
    @NotNull
    @Deprecated
    private static final int[][] G5 = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    @NotNull
    private static final a S4 = new a((u) null);
    @Nullable
    private e E4;
    @Nullable
    private ColorStateList M4;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/tplink/design/switchmaterial/TPSwitch$a;", "", "", "", "ENABLED_CHECKED_STATES", "[[I", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSwitch(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSwitch(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSwitch(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        e eVar = new e(this);
        this.E4 = eVar;
        eVar.q(attributeSet, i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSwitch(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.switchStyle : i10);
    }

    @SuppressLint({"RestrictedApi"})
    private final ColorStateList getCustomThemeColorsThumbTintList() {
        if (this.M4 == null) {
            int d10 = n.d(this, b.c.colorOnPrimary);
            int d11 = n.d(this, b.c.colorControlActivated);
            float dimension = getResources().getDimension(b.f.mtrl_switch_thumb_elevation);
            z2.a elevationOverlayProviderInternal = getElevationOverlayProviderInternal();
            if (elevationOverlayProviderInternal != null && elevationOverlayProviderInternal.l()) {
                dimension += j0.n(this);
            }
            int e10 = elevationOverlayProviderInternal != null ? elevationOverlayProviderInternal.e(d10, dimension) : d10;
            int[][] iArr = G5;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = n.o(d10, d11, 1.0f);
            iArr2[1] = e10;
            iArr2[2] = n.o(d10, d11, 0.38f);
            iArr2[3] = e10;
            this.M4 = new ColorStateList(iArr, iArr2);
        }
        return this.M4;
    }

    private final z2.a getElevationOverlayProviderInternal() {
        try {
            return (z2.a) SwitchMaterial.class.getDeclaredField("y2").get(this);
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final e getSwitchHelper() {
        return this.E4;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        boolean z10 = getThumbTintList() == null;
        super.onAttachedToWindow();
        if (q() && z10) {
            setThumbTintList(getCustomThemeColorsThumbTintList());
        }
        e eVar = this.E4;
        if (eVar != null) {
            eVar.r();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        e eVar = this.E4;
        if (eVar != null) {
            eVar.s();
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        if (isEnabled()) {
            e eVar = this.E4;
            if (eVar != null) {
                eVar.C();
            }
            super.onDraw(canvas);
            e eVar2 = this.E4;
            if (eVar2 != null) {
                eVar2.c(canvas);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    public boolean onTouchEvent(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, "ev");
        e eVar = this.E4;
        if (eVar != null) {
            eVar.o(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean performClick() {
        e eVar = this.E4;
        if (eVar != null && eVar.p()) {
            return false;
        }
        e eVar2 = this.E4;
        if (eVar2 != null) {
            eVar2.n();
        }
        return super.performClick();
    }

    public final boolean r() {
        e eVar = this.E4;
        if (eVar != null) {
            return eVar.p();
        }
        return false;
    }

    public void setChecked(boolean z10) {
        boolean isChecked = isChecked();
        e eVar = this.E4;
        boolean f10 = eVar != null ? eVar.f() : false;
        super.setChecked(z10);
        e eVar2 = this.E4;
        if (eVar2 != null) {
            eVar2.t(isChecked, f10, z10);
        }
    }

    public void setEnabled(boolean z10) {
        e eVar;
        super.setEnabled(z10);
        if (!z10 && (eVar = this.E4) != null) {
            eVar.z(false);
        }
    }

    public void setLoadingDrawable(@Nullable Drawable drawable) {
        e eVar = this.E4;
        if (eVar != null) {
            eVar.u(drawable);
        }
    }

    public void setLoadingDrawableResource(@DrawableRes int i10) {
        setLoadingDrawable(e.a.b(getContext(), i10));
    }

    public final void setLoadingEnable(boolean z10) {
        e eVar = this.E4;
        if (eVar != null) {
            eVar.v(z10);
        }
    }

    public final void setOnUserCheckedChangeListener(@Nullable com.tplink.design.extentions.b bVar) {
        e eVar = this.E4;
        if (eVar != null) {
            eVar.w(bVar);
        }
    }

    public final void setStateLoading(boolean z10) {
        e eVar = this.E4;
        if (eVar != null) {
            eVar.z(z10);
        }
    }

    /* access modifiers changed from: protected */
    public final void setSwitchHelper(@Nullable e eVar) {
        this.E4 = eVar;
    }

    public void setUseMaterialThemeColors(boolean z10) {
        super.setUseMaterialThemeColors(z10);
        if (z10) {
            setThumbTintList(getCustomThemeColorsThumbTintList());
        }
    }
}

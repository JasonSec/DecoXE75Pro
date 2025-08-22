package com.tplink.design.extentions;

import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.switchmaterial.SwitchMaterial;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/design/extentions/e;", "Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lkotlin/d1;", "q", "C", "Landroid/graphics/drawable/Drawable;", "d", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "n", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "D", "()Lcom/google/android/material/switchmaterial/SwitchMaterial;", "switchMaterial", "Landroid/graphics/PorterDuff$Mode;", "o", "Landroid/graphics/PorterDuff$Mode;", "originalTrackTintMode", "p", "originalThumbTintMode", "<init>", "(Lcom/google/android/material/switchmaterial/SwitchMaterial;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class e extends TPDesignCompoundButtonHelper {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final SwitchMaterial f46292n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private PorterDuff.Mode f46293o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private PorterDuff.Mode f46294p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(@NotNull @NonNull SwitchMaterial switchMaterial) {
        super(switchMaterial);
        f0.p(switchMaterial, "switchMaterial");
        this.f46292n = switchMaterial;
    }

    public void C() {
        SwitchMaterial switchMaterial;
        PorterDuff.Mode mode;
        if (i() && p() && k() == null) {
            y(d());
            this.f46292n.setTrackTintMode(PorterDuff.Mode.CLEAR);
            switchMaterial = this.f46292n;
            mode = PorterDuff.Mode.CLEAR;
        } else if (i() && !p() && k() != null) {
            y((Drawable) null);
            this.f46292n.setTrackTintMode(this.f46293o);
            switchMaterial = this.f46292n;
            mode = this.f46294p;
        } else {
            return;
        }
        switchMaterial.setThumbTintMode(mode);
    }

    @NotNull
    public final SwitchMaterial D() {
        return this.f46292n;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Drawable d() {
        return this.f46292n.getThumbDrawable();
    }

    public void q(@Nullable AttributeSet attributeSet, int i10) {
        super.q(attributeSet, i10);
        TypedArray obtainStyledAttributes = e().getContext().obtainStyledAttributes(attributeSet, b.q.TPDesignSwitchHelper, i10, b.p.Widget_TPDesign_Switch);
        f0.o(obtainStyledAttributes, "compoundButton.context.o…TPDesign_Switch\n        )");
        this.f46294p = f.g(obtainStyledAttributes.getInt(b.q.SwitchCompat_thumbTintMode, -1), PorterDuff.Mode.MULTIPLY);
        this.f46293o = f.g(obtainStyledAttributes.getInt(b.q.SwitchCompat_trackTintMode, -1), PorterDuff.Mode.SRC_IN);
        obtainStyledAttributes.recycle();
    }
}

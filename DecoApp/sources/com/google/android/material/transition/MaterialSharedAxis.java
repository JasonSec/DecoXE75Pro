package com.google.android.material.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.d0;
import androidx.transition.p0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;

public final class MaterialSharedAxis extends o<t> {
    public static final int E3 = 2;
    @AttrRes
    private static final int E4 = a.c.motionEasingEmphasizedInterpolator;
    @AttrRes
    private static final int M3 = a.c.motionDurationLong1;
    public static final int V2 = 0;

    /* renamed from: w3  reason: collision with root package name */
    public static final int f25552w3 = 1;
    private final boolean O2;

    /* renamed from: y2  reason: collision with root package name */
    private final int f25553y2;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Axis {
    }

    public MaterialSharedAxis(int i10, boolean z10) {
        super(Z0(i10, z10), a1());
        this.f25553y2 = i10;
        this.O2 = z10;
    }

    private static t Z0(int i10, boolean z10) {
        if (i10 == 0) {
            return new SlideDistanceProvider(z10 ? d0.f9815c : d0.f9814b);
        } else if (i10 == 1) {
            return new SlideDistanceProvider(z10 ? 80 : 48);
        } else if (i10 == 2) {
            return new p(z10);
        } else {
            throw new IllegalArgumentException("Invalid axis: " + i10);
        }
    }

    private static t a1() {
        return new e();
    }

    public /* bridge */ /* synthetic */ Animator I0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        return super.I0(viewGroup, view, p0Var, p0Var2);
    }

    public /* bridge */ /* synthetic */ Animator K0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        return super.K0(viewGroup, view, p0Var, p0Var2);
    }

    public /* bridge */ /* synthetic */ void N0(@NonNull t tVar) {
        super.N0(tVar);
    }

    public /* bridge */ /* synthetic */ void P0() {
        super.P0();
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int S0(boolean z10) {
        return M3;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int T0(boolean z10) {
        return E4;
    }

    @NonNull
    public /* bridge */ /* synthetic */ t U0() {
        return super.U0();
    }

    @Nullable
    public /* bridge */ /* synthetic */ t V0() {
        return super.V0();
    }

    public /* bridge */ /* synthetic */ boolean X0(@NonNull t tVar) {
        return super.X0(tVar);
    }

    public /* bridge */ /* synthetic */ void Y0(@Nullable t tVar) {
        super.Y0(tVar);
    }

    public int b1() {
        return this.f25553y2;
    }

    public boolean c1() {
        return this.O2;
    }
}

package com.google.android.material.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.p0;
import v2.a;

public final class n extends o<e> {
    @AttrRes
    private static final int O2 = a.c.motionDurationLong1;
    @AttrRes
    private static final int V2 = a.c.motionEasingEmphasizedInterpolator;

    /* renamed from: y2  reason: collision with root package name */
    private static final float f25601y2 = 0.92f;

    public n() {
        super(Z0(), a1());
    }

    private static e Z0() {
        return new e();
    }

    private static t a1() {
        p pVar = new p();
        pVar.o(false);
        pVar.l(f25601y2);
        return pVar;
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
        return O2;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int T0(boolean z10) {
        return V2;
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
}

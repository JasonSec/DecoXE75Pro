package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.p0;
import com.google.android.material.animation.b;
import v2.a;

public final class m extends o<d> {
    @AttrRes
    private static final int E3 = a.c.motionEasingEmphasizedDecelerateInterpolator;
    @AttrRes
    private static final int M3 = a.c.motionEasingEmphasizedAccelerateInterpolator;
    private static final float O2 = 0.3f;
    @AttrRes
    private static final int V2 = a.c.motionDurationMedium4;
    @AttrRes

    /* renamed from: w3  reason: collision with root package name */
    private static final int f25599w3 = a.c.motionDurationShort3;

    /* renamed from: y2  reason: collision with root package name */
    private static final float f25600y2 = 0.8f;

    public m() {
        super(Z0(), a1());
    }

    private static d Z0() {
        d dVar = new d();
        dVar.e(0.3f);
        return dVar;
    }

    private static t a1() {
        p pVar = new p();
        pVar.o(false);
        pVar.l(0.8f);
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
    @NonNull
    public TimeInterpolator R0(boolean z10) {
        return b.f22511a;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int S0(boolean z10) {
        return z10 ? V2 : f25599w3;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int T0(boolean z10) {
        return z10 ? E3 : M3;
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

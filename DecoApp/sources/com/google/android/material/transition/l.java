package com.google.android.material.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.p0;

public final class l extends o<p> {
    private static final float O2 = 0.85f;

    /* renamed from: y2  reason: collision with root package name */
    private final boolean f25598y2;

    public l(boolean z10) {
        super(Z0(z10), a1());
        this.f25598y2 = z10;
    }

    private static p Z0(boolean z10) {
        p pVar = new p(z10);
        pVar.m(O2);
        pVar.l(O2);
        return pVar;
    }

    private static t a1() {
        return new d();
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

    public boolean b1() {
        return this.f25598y2;
    }
}

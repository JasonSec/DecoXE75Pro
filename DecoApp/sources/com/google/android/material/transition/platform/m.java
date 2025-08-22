package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public final class m extends p<q> {

    /* renamed from: e  reason: collision with root package name */
    private static final float f25744e = 0.85f;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f25745d;

    public m(boolean z10) {
        super(o(z10), p());
        this.f25745d = z10;
    }

    private static q o(boolean z10) {
        q qVar = new q(z10);
        qVar.m(f25744e);
        qVar.l(f25744e);
        return qVar;
    }

    private static u p() {
        return new d();
    }

    public /* bridge */ /* synthetic */ void a(@NonNull u uVar) {
        super.a(uVar);
    }

    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @NonNull
    public /* bridge */ /* synthetic */ u i() {
        return super.i();
    }

    @Nullable
    public /* bridge */ /* synthetic */ u j() {
        return super.j();
    }

    public /* bridge */ /* synthetic */ boolean l(@NonNull u uVar) {
        return super.l(uVar);
    }

    public /* bridge */ /* synthetic */ void n(@Nullable u uVar) {
        super.n(uVar);
    }

    public /* bridge */ /* synthetic */ Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onAppear(viewGroup, view, transitionValues, transitionValues2);
    }

    public /* bridge */ /* synthetic */ Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onDisappear(viewGroup, view, transitionValues, transitionValues2);
    }

    public boolean q() {
        return this.f25745d;
    }
}

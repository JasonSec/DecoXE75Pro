package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import v2.a;

@RequiresApi(21)
public final class o extends p<e> {

    /* renamed from: d  reason: collision with root package name */
    private static final float f25752d = 0.92f;
    @AttrRes

    /* renamed from: e  reason: collision with root package name */
    private static final int f25753e = a.c.motionDurationLong1;
    @AttrRes

    /* renamed from: f  reason: collision with root package name */
    private static final int f25754f = a.c.motionEasingEmphasizedInterpolator;

    public o() {
        super(o(), p());
    }

    private static e o() {
        return new e();
    }

    private static u p() {
        q qVar = new q();
        qVar.o(false);
        qVar.l(f25752d);
        return qVar;
    }

    public /* bridge */ /* synthetic */ void a(@NonNull u uVar) {
        super.a(uVar);
    }

    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int g(boolean z10) {
        return f25753e;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int h(boolean z10) {
        return f25754f;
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
}

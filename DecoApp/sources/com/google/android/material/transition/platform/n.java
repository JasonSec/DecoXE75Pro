package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.material.animation.b;
import v2.a;

@RequiresApi(21)
public final class n extends p<d> {

    /* renamed from: d  reason: collision with root package name */
    private static final float f25746d = 0.8f;

    /* renamed from: e  reason: collision with root package name */
    private static final float f25747e = 0.3f;
    @AttrRes

    /* renamed from: f  reason: collision with root package name */
    private static final int f25748f = a.c.motionDurationMedium4;
    @AttrRes

    /* renamed from: g  reason: collision with root package name */
    private static final int f25749g = a.c.motionDurationShort3;
    @AttrRes

    /* renamed from: h  reason: collision with root package name */
    private static final int f25750h = a.c.motionEasingEmphasizedDecelerateInterpolator;
    @AttrRes

    /* renamed from: i  reason: collision with root package name */
    private static final int f25751i = a.c.motionEasingEmphasizedAccelerateInterpolator;

    public n() {
        super(o(), p());
    }

    private static d o() {
        d dVar = new d();
        dVar.e(0.3f);
        return dVar;
    }

    private static u p() {
        q qVar = new q();
        qVar.o(false);
        qVar.l(0.8f);
        return qVar;
    }

    public /* bridge */ /* synthetic */ void a(@NonNull u uVar) {
        super.a(uVar);
    }

    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public TimeInterpolator f(boolean z10) {
        return b.f22511a;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int g(boolean z10) {
        return z10 ? f25748f : f25749g;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int h(boolean z10) {
        return z10 ? f25750h : f25751i;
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

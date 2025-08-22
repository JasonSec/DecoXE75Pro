package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.d0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;

@RequiresApi(21)
public final class MaterialSharedAxis extends p<u> {

    /* renamed from: f  reason: collision with root package name */
    public static final int f25681f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f25682g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f25683h = 2;
    @AttrRes

    /* renamed from: i  reason: collision with root package name */
    private static final int f25684i = a.c.motionDurationLong1;
    @AttrRes

    /* renamed from: j  reason: collision with root package name */
    private static final int f25685j = a.c.motionEasingEmphasizedInterpolator;

    /* renamed from: d  reason: collision with root package name */
    private final int f25686d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f25687e;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Axis {
    }

    public MaterialSharedAxis(int i10, boolean z10) {
        super(o(i10, z10), p());
        this.f25686d = i10;
        this.f25687e = z10;
    }

    private static u o(int i10, boolean z10) {
        if (i10 == 0) {
            return new SlideDistanceProvider(z10 ? d0.f9815c : d0.f9814b);
        } else if (i10 == 1) {
            return new SlideDistanceProvider(z10 ? 80 : 48);
        } else if (i10 == 2) {
            return new q(z10);
        } else {
            throw new IllegalArgumentException("Invalid axis: " + i10);
        }
    }

    private static u p() {
        return new e();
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
        return f25684i;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int h(boolean z10) {
        return f25685j;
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

    public int q() {
        return this.f25686d;
    }

    public boolean r() {
        return this.f25687e;
    }
}

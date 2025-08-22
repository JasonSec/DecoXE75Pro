package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.material.animation.b;
import com.google.android.material.animation.c;
import com.google.android.material.transition.platform.u;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
abstract class p<P extends u> extends Visibility {

    /* renamed from: a  reason: collision with root package name */
    private final P f25755a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private u f25756b;

    /* renamed from: c  reason: collision with root package name */
    private final List<u> f25757c = new ArrayList();

    protected p(P p10, @Nullable u uVar) {
        this.f25755a = p10;
        this.f25756b = uVar;
    }

    private static void b(List<Animator> list, @Nullable u uVar, ViewGroup viewGroup, View view, boolean z10) {
        if (uVar != null) {
            Animator b10 = z10 ? uVar.b(viewGroup, view) : uVar.a(viewGroup, view);
            if (b10 != null) {
                list.add(b10);
            }
        }
    }

    private Animator e(@NonNull ViewGroup viewGroup, @NonNull View view, boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        b(arrayList, this.f25755a, viewGroup, view, z10);
        b(arrayList, this.f25756b, viewGroup, view, z10);
        for (u b10 : this.f25757c) {
            b(arrayList, b10, viewGroup, view, z10);
        }
        k(viewGroup.getContext(), z10);
        c.a(animatorSet, arrayList);
        return animatorSet;
    }

    private void k(@NonNull Context context, boolean z10) {
        t.s(this, context, g(z10));
        t.t(this, context, h(z10), f(z10));
    }

    public void a(@NonNull u uVar) {
        this.f25757c.add(uVar);
    }

    public void d() {
        this.f25757c.clear();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public TimeInterpolator f(boolean z10) {
        return b.f22512b;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int g(boolean z10) {
        return 0;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int h(boolean z10) {
        return 0;
    }

    @NonNull
    public P i() {
        return this.f25755a;
    }

    @Nullable
    public u j() {
        return this.f25756b;
    }

    public boolean l(@NonNull u uVar) {
        return this.f25757c.remove(uVar);
    }

    public void n(@Nullable u uVar) {
        this.f25756b = uVar;
    }

    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return e(viewGroup, view, true);
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return e(viewGroup, view, false);
    }
}

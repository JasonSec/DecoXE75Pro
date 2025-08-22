package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Visibility;
import androidx.transition.p0;
import com.google.android.material.animation.b;
import com.google.android.material.animation.c;
import com.google.android.material.transition.t;
import java.util.ArrayList;
import java.util.List;

abstract class o<P extends t> extends Visibility {

    /* renamed from: v2  reason: collision with root package name */
    private final P f25602v2;
    @Nullable

    /* renamed from: w2  reason: collision with root package name */
    private t f25603w2;

    /* renamed from: x2  reason: collision with root package name */
    private final List<t> f25604x2 = new ArrayList();

    protected o(P p10, @Nullable t tVar) {
        this.f25602v2 = p10;
        this.f25603w2 = tVar;
    }

    private static void O0(List<Animator> list, @Nullable t tVar, ViewGroup viewGroup, View view, boolean z10) {
        if (tVar != null) {
            Animator b10 = z10 ? tVar.b(viewGroup, view) : tVar.a(viewGroup, view);
            if (b10 != null) {
                list.add(b10);
            }
        }
    }

    private Animator Q0(@NonNull ViewGroup viewGroup, @NonNull View view, boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        O0(arrayList, this.f25602v2, viewGroup, view, z10);
        O0(arrayList, this.f25603w2, viewGroup, view, z10);
        for (t O0 : this.f25604x2) {
            O0(arrayList, O0, viewGroup, view, z10);
        }
        W0(viewGroup.getContext(), z10);
        c.a(animatorSet, arrayList);
        return animatorSet;
    }

    private void W0(@NonNull Context context, boolean z10) {
        s.s(this, context, S0(z10));
        s.t(this, context, T0(z10), R0(z10));
    }

    public Animator I0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        return Q0(viewGroup, view, true);
    }

    public Animator K0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        return Q0(viewGroup, view, false);
    }

    public void N0(@NonNull t tVar) {
        this.f25604x2.add(tVar);
    }

    public void P0() {
        this.f25604x2.clear();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public TimeInterpolator R0(boolean z10) {
        return b.f22512b;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int S0(boolean z10) {
        return 0;
    }

    /* access modifiers changed from: package-private */
    @AttrRes
    public int T0(boolean z10) {
        return 0;
    }

    @NonNull
    public P U0() {
        return this.f25602v2;
    }

    @Nullable
    public t V0() {
        return this.f25603w2;
    }

    public boolean X0(@NonNull t tVar) {
        return this.f25604x2.remove(tVar);
    }

    public void Y0(@Nullable t tVar) {
        this.f25603w2 = tVar;
    }
}

package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.r;
import com.google.android.material.animation.c;
import com.google.android.material.animation.i;
import java.util.ArrayList;
import java.util.List;

abstract class b implements f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f23868a;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ExtendedFloatingActionButton f23869b;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<Animator.AnimatorListener> f23870c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private final a f23871d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private i f23872e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private i f23873f;

    class a extends Property<ExtendedFloatingActionButton, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(com.google.android.material.animation.b.a(0.0f, 1.0f, (((float) Color.alpha(extendedFloatingActionButton.getCurrentTextColor())) / 255.0f) / ((float) Color.alpha(extendedFloatingActionButton.Q.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.f23869b.Q.getDefaultColor())))));
        }

        /* renamed from: b */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f10) {
            int colorForState = extendedFloatingActionButton.Q.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.f23869b.Q.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (com.google.android.material.animation.b.a(0.0f, ((float) Color.alpha(colorForState)) / 255.0f, f10.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f10.floatValue() == 1.0f) {
                extendedFloatingActionButton.Y(extendedFloatingActionButton.Q);
            } else {
                extendedFloatingActionButton.Y(valueOf);
            }
        }
    }

    b(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton, a aVar) {
        this.f23869b = extendedFloatingActionButton;
        this.f23868a = extendedFloatingActionButton.getContext();
        this.f23871d = aVar;
    }

    @CallSuper
    public void a() {
        this.f23871d.b();
    }

    public final i b() {
        i iVar = this.f23873f;
        if (iVar != null) {
            return iVar;
        }
        if (this.f23872e == null) {
            this.f23872e = i.d(this.f23868a, h());
        }
        return (i) r.l(this.f23872e);
    }

    @Nullable
    public i d() {
        return this.f23873f;
    }

    public final void f(@NonNull Animator.AnimatorListener animatorListener) {
        this.f23870c.remove(animatorListener);
    }

    @CallSuper
    public void g() {
        this.f23871d.b();
    }

    public final void i(@NonNull Animator.AnimatorListener animatorListener) {
        this.f23870c.add(animatorListener);
    }

    public final void j(@Nullable i iVar) {
        this.f23873f = iVar;
    }

    public AnimatorSet k() {
        return o(b());
    }

    @NonNull
    public final List<Animator.AnimatorListener> l() {
        return this.f23870c;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public AnimatorSet o(@NonNull i iVar) {
        ArrayList arrayList = new ArrayList();
        if (iVar.j("opacity")) {
            arrayList.add(iVar.f("opacity", this.f23869b, View.ALPHA));
        }
        if (iVar.j("scale")) {
            arrayList.add(iVar.f("scale", this.f23869b, View.SCALE_Y));
            arrayList.add(iVar.f("scale", this.f23869b, View.SCALE_X));
        }
        if (iVar.j("width")) {
            arrayList.add(iVar.f("width", this.f23869b, ExtendedFloatingActionButton.O2));
        }
        if (iVar.j("height")) {
            arrayList.add(iVar.f("height", this.f23869b, ExtendedFloatingActionButton.V2));
        }
        if (iVar.j("paddingStart")) {
            arrayList.add(iVar.f("paddingStart", this.f23869b, ExtendedFloatingActionButton.f23804w3));
        }
        if (iVar.j("paddingEnd")) {
            arrayList.add(iVar.f("paddingEnd", this.f23869b, ExtendedFloatingActionButton.E3));
        }
        if (iVar.j("labelOpacity")) {
            arrayList.add(iVar.f("labelOpacity", this.f23869b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        c.a(animatorSet, arrayList);
        return animatorSet;
    }

    @CallSuper
    public void onAnimationStart(Animator animator) {
        this.f23871d.c(animator);
    }
}

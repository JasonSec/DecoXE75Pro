package com.github.mikephil.charting.jobs;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import com.github.mikephil.charting.utils.h;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;

@SuppressLint({"NewApi"})
public class a extends b {

    /* renamed from: m  reason: collision with root package name */
    private static h<a> f20656m;

    static {
        h<a> a10 = h.a(4, new a((l) null, 0.0f, 0.0f, (i) null, (View) null, 0.0f, 0.0f, 0));
        f20656m = a10;
        a10.l(0.5f);
    }

    public a(l lVar, float f10, float f11, i iVar, View view, float f12, float f13, long j10) {
        super(lVar, f10, f11, iVar, view, f12, f13, j10);
    }

    public static a j(l lVar, float f10, float f11, i iVar, View view, float f12, float f13, long j10) {
        a b10 = f20656m.b();
        b10.f20671d = lVar;
        b10.f20672e = f10;
        b10.f20673f = f11;
        b10.f20674g = iVar;
        b10.f20675h = view;
        b10.f20659k = f12;
        b10.f20660l = f13;
        b10.f20657i.setDuration(j10);
        return b10;
    }

    public static void k(a aVar) {
        f20656m.g(aVar);
    }

    /* access modifiers changed from: protected */
    public h.a a() {
        return new a((l) null, 0.0f, 0.0f, (i) null, (View) null, 0.0f, 0.0f, 0);
    }

    public void g() {
        k(this);
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float[] fArr = this.f20670c;
        float f10 = this.f20659k;
        float f11 = this.f20658j;
        fArr[0] = f10 + ((this.f20672e - f10) * f11);
        float f12 = this.f20660l;
        fArr[1] = f12 + ((this.f20673f - f12) * f11);
        this.f20674g.o(fArr);
        this.f20671d.e(this.f20670c, this.f20675h);
    }
}

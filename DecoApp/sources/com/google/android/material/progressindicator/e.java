package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.dynamicanimation.animation.b;
import androidx.dynamicanimation.animation.d;
import androidx.dynamicanimation.animation.g;
import androidx.dynamicanimation.animation.h;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.color.n;
import com.google.android.material.progressindicator.b;

public final class e<S extends b> extends f {

    /* renamed from: w  reason: collision with root package name */
    private static final int f24385w = 10000;

    /* renamed from: x  reason: collision with root package name */
    private static final float f24386x = 50.0f;

    /* renamed from: y  reason: collision with root package name */
    private static final d<e> f24387y = new a("indicatorLevel");

    /* renamed from: r  reason: collision with root package name */
    private g<S> f24388r;

    /* renamed from: s  reason: collision with root package name */
    private final h f24389s;

    /* renamed from: t  reason: collision with root package name */
    private final g f24390t;

    /* renamed from: u  reason: collision with root package name */
    private float f24391u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f24392v = false;

    class a extends d<e> {
        a(String str) {
            super(str);
        }

        /* renamed from: d */
        public float b(e eVar) {
            return eVar.E() * 10000.0f;
        }

        /* renamed from: e */
        public void c(e eVar, float f10) {
            eVar.H(f10 / 10000.0f);
        }
    }

    e(@NonNull Context context, @NonNull b bVar, @NonNull g<S> gVar) {
        super(context, bVar);
        G(gVar);
        h hVar = new h();
        this.f24389s = hVar;
        hVar.g(1.0f);
        hVar.i(50.0f);
        g gVar2 = new g(this, f24387y);
        this.f24390t = gVar2;
        gVar2.D(hVar);
        q(1.0f);
    }

    @NonNull
    public static e<CircularProgressIndicatorSpec> B(@NonNull Context context, @NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new e<>(context, circularProgressIndicatorSpec, new c(circularProgressIndicatorSpec));
    }

    @NonNull
    public static e<LinearProgressIndicatorSpec> C(@NonNull Context context, @NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new e<>(context, linearProgressIndicatorSpec, new j(linearProgressIndicatorSpec));
    }

    /* access modifiers changed from: private */
    public float E() {
        return this.f24391u;
    }

    /* access modifiers changed from: private */
    public void H(float f10) {
        this.f24391u = f10;
        invalidateSelf();
    }

    public void A(@NonNull b.q qVar) {
        this.f24390t.b(qVar);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public g<S> D() {
        return this.f24388r;
    }

    public void F(@NonNull b.q qVar) {
        this.f24390t.l(qVar);
    }

    /* access modifiers changed from: package-private */
    public void G(@NonNull g<S> gVar) {
        this.f24388r = gVar;
        gVar.f(this);
    }

    /* access modifiers changed from: package-private */
    public void I(float f10) {
        setLevel((int) (f10 * 10000.0f));
    }

    public /* bridge */ /* synthetic */ void b(@NonNull b.a aVar) {
        super.b(aVar);
    }

    public /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    public /* bridge */ /* synthetic */ boolean d(@NonNull b.a aVar) {
        return super.d(aVar);
    }

    public void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f24388r.g(canvas, getBounds(), k());
            this.f24388r.c(canvas, this.f24408m);
            Canvas canvas2 = canvas;
            this.f24388r.b(canvas2, this.f24408m, 0.0f, E(), n.a(this.f24397b.f24353c[0], getAlpha()));
            canvas.restore();
        }
    }

    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    public int getIntrinsicHeight() {
        return this.f24388r.d();
    }

    public int getIntrinsicWidth() {
        return this.f24388r.e();
    }

    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    public void jumpToCurrentState() {
        this.f24390t.E();
        H(((float) getLevel()) / 10000.0f);
    }

    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    public /* bridge */ /* synthetic */ boolean n() {
        return super.n();
    }

    public /* bridge */ /* synthetic */ boolean o() {
        return super.o();
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        if (this.f24392v) {
            this.f24390t.E();
            H(((float) i10) / 10000.0f);
            return true;
        }
        this.f24390t.t(E() * 10000.0f);
        this.f24390t.z((float) i10);
        return true;
    }

    public /* bridge */ /* synthetic */ void setAlpha(int i10) {
        super.setAlpha(i10);
    }

    public /* bridge */ /* synthetic */ void setColorFilter(@Nullable ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public /* bridge */ /* synthetic */ boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11);
    }

    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    public /* bridge */ /* synthetic */ boolean w(boolean z10, boolean z11, boolean z12) {
        return super.w(z10, z11, z12);
    }

    /* access modifiers changed from: package-private */
    public boolean x(boolean z10, boolean z11, boolean z12) {
        boolean x10 = super.x(z10, z11, z12);
        float a10 = this.f24398c.a(this.f24396a.getContentResolver());
        if (a10 == 0.0f) {
            this.f24392v = true;
        } else {
            this.f24392v = false;
            this.f24389s.i(50.0f / a10);
        }
        return x10;
    }
}

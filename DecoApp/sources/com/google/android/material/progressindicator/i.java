package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.progressindicator.b;

public final class i<S extends b> extends f {

    /* renamed from: r  reason: collision with root package name */
    private g<S> f24417r;

    /* renamed from: s  reason: collision with root package name */
    private h<ObjectAnimator> f24418s;

    i(@NonNull Context context, @NonNull b bVar, @NonNull g<S> gVar, @NonNull h<ObjectAnimator> hVar) {
        super(context, bVar);
        D(gVar);
        C(hVar);
    }

    @NonNull
    public static i<CircularProgressIndicatorSpec> y(@NonNull Context context, @NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new i<>(context, circularProgressIndicatorSpec, new c(circularProgressIndicatorSpec), new d(circularProgressIndicatorSpec));
    }

    @NonNull
    public static i<LinearProgressIndicatorSpec> z(@NonNull Context context, @NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new i<>(context, linearProgressIndicatorSpec, new j(linearProgressIndicatorSpec), linearProgressIndicatorSpec.f24347g == 0 ? new k(linearProgressIndicatorSpec) : new l(context, linearProgressIndicatorSpec));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public h<ObjectAnimator> A() {
        return this.f24418s;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public g<S> B() {
        return this.f24417r;
    }

    /* access modifiers changed from: package-private */
    public void C(@NonNull h<ObjectAnimator> hVar) {
        this.f24418s = hVar;
        hVar.e(this);
    }

    /* access modifiers changed from: package-private */
    public void D(@NonNull g<S> gVar) {
        this.f24417r = gVar;
        gVar.f(this);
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
            this.f24417r.g(canvas, getBounds(), k());
            this.f24417r.c(canvas, this.f24408m);
            int i10 = 0;
            while (true) {
                h<ObjectAnimator> hVar = this.f24418s;
                int[] iArr = hVar.f24416c;
                if (i10 < iArr.length) {
                    g<S> gVar = this.f24417r;
                    Paint paint = this.f24408m;
                    float[] fArr = hVar.f24415b;
                    int i11 = i10 * 2;
                    gVar.b(canvas, paint, fArr[i11], fArr[i11 + 1], iArr[i10]);
                    i10++;
                } else {
                    canvas.restore();
                    return;
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    public int getIntrinsicHeight() {
        return this.f24417r.d();
    }

    public int getIntrinsicWidth() {
        return this.f24417r.e();
    }

    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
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
        if (!isRunning()) {
            this.f24418s.a();
        }
        this.f24398c.a(this.f24396a.getContentResolver());
        if (z10 && z12) {
            this.f24418s.g();
        }
        return x10;
    }
}

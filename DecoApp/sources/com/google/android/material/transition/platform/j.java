package com.google.android.material.transition.platform;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.RequiresApi;
import com.google.android.material.shape.n;
import com.google.android.material.shape.o;
import com.google.android.material.transition.platform.MaterialContainerTransform;

@RequiresApi(21)
class j {

    /* renamed from: a  reason: collision with root package name */
    private final Path f25727a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final Path f25728b = new Path();

    /* renamed from: c  reason: collision with root package name */
    private final Path f25729c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final o f25730d = o.k();

    /* renamed from: e  reason: collision with root package name */
    private n f25731e;

    j() {
    }

    /* access modifiers changed from: package-private */
    public void a(Canvas canvas) {
        canvas.clipPath(this.f25727a);
    }

    /* access modifiers changed from: package-private */
    public void b(float f10, n nVar, n nVar2, RectF rectF, RectF rectF2, RectF rectF3, MaterialContainerTransform.c cVar) {
        n q10 = t.q(nVar, nVar2, rectF, rectF3, cVar.d(), cVar.c(), f10);
        this.f25731e = q10;
        this.f25730d.d(q10, 1.0f, rectF2, this.f25728b);
        this.f25730d.d(this.f25731e, 1.0f, rectF3, this.f25729c);
        this.f25727a.op(this.f25728b, this.f25729c, Path.Op.UNION);
    }

    /* access modifiers changed from: package-private */
    public n c() {
        return this.f25731e;
    }

    /* access modifiers changed from: package-private */
    public Path d() {
        return this.f25727a;
    }
}

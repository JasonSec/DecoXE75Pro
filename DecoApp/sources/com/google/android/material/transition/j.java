package com.google.android.material.transition;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.shape.n;
import com.google.android.material.shape.o;
import com.google.android.material.transition.MaterialContainerTransform;

class j {

    /* renamed from: a  reason: collision with root package name */
    private final Path f25593a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final Path f25594b = new Path();

    /* renamed from: c  reason: collision with root package name */
    private final Path f25595c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final o f25596d = o.k();

    /* renamed from: e  reason: collision with root package name */
    private n f25597e;

    j() {
    }

    /* access modifiers changed from: package-private */
    public void a(Canvas canvas) {
        canvas.clipPath(this.f25593a);
    }

    /* access modifiers changed from: package-private */
    public void b(float f10, n nVar, n nVar2, RectF rectF, RectF rectF2, RectF rectF3, MaterialContainerTransform.c cVar) {
        n q10 = s.q(nVar, nVar2, rectF, rectF3, cVar.d(), cVar.c(), f10);
        this.f25597e = q10;
        this.f25596d.d(q10, 1.0f, rectF2, this.f25594b);
        this.f25596d.d(this.f25597e, 1.0f, rectF3, this.f25595c);
        this.f25593a.op(this.f25594b, this.f25595c, Path.Op.UNION);
    }

    /* access modifiers changed from: package-private */
    public n c() {
        return this.f25597e;
    }

    /* access modifiers changed from: package-private */
    public Path d() {
        return this.f25593a;
    }
}

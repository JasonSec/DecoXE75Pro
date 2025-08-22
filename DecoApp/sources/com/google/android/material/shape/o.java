package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private final p[] f24759a = new p[4];

    /* renamed from: b  reason: collision with root package name */
    private final Matrix[] f24760b = new Matrix[4];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix[] f24761c = new Matrix[4];

    /* renamed from: d  reason: collision with root package name */
    private final PointF f24762d = new PointF();

    /* renamed from: e  reason: collision with root package name */
    private final Path f24763e = new Path();

    /* renamed from: f  reason: collision with root package name */
    private final Path f24764f = new Path();

    /* renamed from: g  reason: collision with root package name */
    private final p f24765g = new p();

    /* renamed from: h  reason: collision with root package name */
    private final float[] f24766h = new float[2];

    /* renamed from: i  reason: collision with root package name */
    private final float[] f24767i = new float[2];

    /* renamed from: j  reason: collision with root package name */
    private final Path f24768j = new Path();

    /* renamed from: k  reason: collision with root package name */
    private final Path f24769k = new Path();

    /* renamed from: l  reason: collision with root package name */
    private boolean f24770l = true;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final o f24771a = new o();

        private a() {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface b {
        void a(p pVar, Matrix matrix, int i10);

        void b(p pVar, Matrix matrix, int i10);
    }

    static final class c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final n f24772a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public final Path f24773b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public final RectF f24774c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public final b f24775d;

        /* renamed from: e  reason: collision with root package name */
        public final float f24776e;

        c(@NonNull n nVar, float f10, RectF rectF, @Nullable b bVar, Path path) {
            this.f24775d = bVar;
            this.f24772a = nVar;
            this.f24776e = f10;
            this.f24774c = rectF;
            this.f24773b = path;
        }
    }

    public o() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f24759a[i10] = new p();
            this.f24760b[i10] = new Matrix();
            this.f24761c[i10] = new Matrix();
        }
    }

    private float a(int i10) {
        return (float) (((i10 + 1) % 4) * 90);
    }

    private void b(@NonNull c cVar, int i10) {
        this.f24766h[0] = this.f24759a[i10].l();
        this.f24766h[1] = this.f24759a[i10].m();
        this.f24760b[i10].mapPoints(this.f24766h);
        Path path = cVar.f24773b;
        float[] fArr = this.f24766h;
        if (i10 == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.f24759a[i10].d(this.f24760b[i10], cVar.f24773b);
        b bVar = cVar.f24775d;
        if (bVar != null) {
            bVar.a(this.f24759a[i10], this.f24760b[i10], i10);
        }
    }

    private void c(@NonNull c cVar, int i10) {
        Path path;
        Matrix matrix;
        p pVar;
        int i11 = (i10 + 1) % 4;
        this.f24766h[0] = this.f24759a[i10].j();
        this.f24766h[1] = this.f24759a[i10].k();
        this.f24760b[i10].mapPoints(this.f24766h);
        this.f24767i[0] = this.f24759a[i11].l();
        this.f24767i[1] = this.f24759a[i11].m();
        this.f24760b[i11].mapPoints(this.f24767i);
        float[] fArr = this.f24766h;
        float f10 = fArr[0];
        float[] fArr2 = this.f24767i;
        float max = Math.max(((float) Math.hypot((double) (f10 - fArr2[0]), (double) (fArr[1] - fArr2[1]))) - 0.001f, 0.0f);
        float i12 = i(cVar.f24774c, i10);
        this.f24765g.q(0.0f, 0.0f);
        g j10 = j(i10, cVar.f24772a);
        j10.b(max, i12, cVar.f24776e, this.f24765g);
        this.f24768j.reset();
        this.f24765g.d(this.f24761c[i10], this.f24768j);
        if (!this.f24770l || (!j10.a() && !l(this.f24768j, i10) && !l(this.f24768j, i11))) {
            pVar = this.f24765g;
            matrix = this.f24761c[i10];
            path = cVar.f24773b;
        } else {
            Path path2 = this.f24768j;
            path2.op(path2, this.f24764f, Path.Op.DIFFERENCE);
            this.f24766h[0] = this.f24765g.l();
            this.f24766h[1] = this.f24765g.m();
            this.f24761c[i10].mapPoints(this.f24766h);
            Path path3 = this.f24763e;
            float[] fArr3 = this.f24766h;
            path3.moveTo(fArr3[0], fArr3[1]);
            pVar = this.f24765g;
            matrix = this.f24761c[i10];
            path = this.f24763e;
        }
        pVar.d(matrix, path);
        b bVar = cVar.f24775d;
        if (bVar != null) {
            bVar.b(this.f24765g, this.f24761c[i10], i10);
        }
    }

    private void f(int i10, @NonNull RectF rectF, @NonNull PointF pointF) {
        float f10;
        float f11;
        float f12;
        if (i10 == 1) {
            f12 = rectF.right;
            f11 = rectF.bottom;
        } else if (i10 != 2) {
            f10 = i10 != 3 ? rectF.right : rectF.left;
            f11 = rectF.top;
        } else {
            f12 = rectF.left;
            f11 = rectF.bottom;
        }
        pointF.set(f10, f11);
    }

    private d g(int i10, @NonNull n nVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? nVar.t() : nVar.r() : nVar.j() : nVar.l();
    }

    private e h(int i10, @NonNull n nVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? nVar.s() : nVar.q() : nVar.i() : nVar.k();
    }

    private float i(@NonNull RectF rectF, int i10) {
        float centerX;
        float f10;
        float[] fArr = this.f24766h;
        p pVar = this.f24759a[i10];
        fArr[0] = pVar.f24781c;
        fArr[1] = pVar.f24782d;
        this.f24760b[i10].mapPoints(fArr);
        if (i10 == 1 || i10 == 3) {
            centerX = rectF.centerX();
            f10 = this.f24766h[0];
        } else {
            centerX = rectF.centerY();
            f10 = this.f24766h[1];
        }
        return Math.abs(centerX - f10);
    }

    private g j(int i10, @NonNull n nVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? nVar.o() : nVar.p() : nVar.n() : nVar.h();
    }

    @UiThread
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static o k() {
        return a.f24771a;
    }

    @RequiresApi(19)
    private boolean l(Path path, int i10) {
        this.f24769k.reset();
        this.f24759a[i10].d(this.f24760b[i10], this.f24769k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f24769k.computeBounds(rectF, true);
        path.op(this.f24769k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private void m(@NonNull c cVar, int i10) {
        h(i10, cVar.f24772a).c(this.f24759a[i10], 90.0f, cVar.f24776e, cVar.f24774c, g(i10, cVar.f24772a));
        float a10 = a(i10);
        this.f24760b[i10].reset();
        f(i10, cVar.f24774c, this.f24762d);
        Matrix matrix = this.f24760b[i10];
        PointF pointF = this.f24762d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f24760b[i10].preRotate(a10);
    }

    private void o(int i10) {
        this.f24766h[0] = this.f24759a[i10].j();
        this.f24766h[1] = this.f24759a[i10].k();
        this.f24760b[i10].mapPoints(this.f24766h);
        float a10 = a(i10);
        this.f24761c[i10].reset();
        Matrix matrix = this.f24761c[i10];
        float[] fArr = this.f24766h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f24761c[i10].preRotate(a10);
    }

    public void d(n nVar, float f10, RectF rectF, @NonNull Path path) {
        e(nVar, f10, rectF, (b) null, path);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void e(n nVar, float f10, RectF rectF, b bVar, @NonNull Path path) {
        path.rewind();
        this.f24763e.rewind();
        this.f24764f.rewind();
        this.f24764f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(nVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m(cVar, i10);
            o(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f24763e.close();
        if (!this.f24763e.isEmpty()) {
            path.op(this.f24763e, Path.Op.UNION);
        }
    }

    /* access modifiers changed from: package-private */
    public void n(boolean z10) {
        this.f24770l = z10;
    }
}

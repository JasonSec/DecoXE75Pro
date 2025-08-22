package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

public class p {

    /* renamed from: j  reason: collision with root package name */
    private static final float f24777j = 270.0f;

    /* renamed from: k  reason: collision with root package name */
    protected static final float f24778k = 180.0f;
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public float f24779a;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public float f24780b;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public float f24781c;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public float f24782d;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public float f24783e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public float f24784f;

    /* renamed from: g  reason: collision with root package name */
    private final List<h> f24785g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<j> f24786h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private boolean f24787i;

    class a extends j {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f24788c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Matrix f24789d;

        a(List list, Matrix matrix) {
            this.f24788c = list;
            this.f24789d = matrix;
        }

        public void a(Matrix matrix, com.google.android.material.shadow.a aVar, int i10, Canvas canvas) {
            for (j a10 : this.f24788c) {
                a10.a(this.f24789d, aVar, i10, canvas);
            }
        }
    }

    static class b extends j {

        /* renamed from: c  reason: collision with root package name */
        private final e f24791c;

        public b(e eVar) {
            this.f24791c = eVar;
        }

        public void a(Matrix matrix, @NonNull com.google.android.material.shadow.a aVar, int i10, @NonNull Canvas canvas) {
            float h10 = this.f24791c.m();
            float i11 = this.f24791c.n();
            aVar.a(canvas, matrix, new RectF(this.f24791c.k(), this.f24791c.o(), this.f24791c.l(), this.f24791c.j()), i10, h10, i11);
        }
    }

    static class c extends j {

        /* renamed from: c  reason: collision with root package name */
        private final g f24792c;

        /* renamed from: d  reason: collision with root package name */
        private final g f24793d;

        /* renamed from: e  reason: collision with root package name */
        private final float f24794e;

        /* renamed from: f  reason: collision with root package name */
        private final float f24795f;

        public c(g gVar, g gVar2, float f10, float f11) {
            this.f24792c = gVar;
            this.f24793d = gVar2;
            this.f24794e = f10;
            this.f24795f = f11;
        }

        public void a(Matrix matrix, com.google.android.material.shadow.a aVar, int i10, Canvas canvas) {
            com.google.android.material.shadow.a aVar2;
            Matrix matrix2 = matrix;
            com.google.android.material.shadow.a aVar3 = aVar;
            int i11 = i10;
            Canvas canvas2 = canvas;
            float e10 = e();
            if (e10 <= 0.0f) {
                double hypot = Math.hypot((double) (this.f24792c.f24812b - this.f24794e), (double) (this.f24792c.f24813c - this.f24795f));
                double hypot2 = Math.hypot((double) (this.f24793d.f24812b - this.f24792c.f24812b), (double) (this.f24793d.f24813c - this.f24792c.f24813c));
                float min = (float) Math.min((double) i11, Math.min(hypot, hypot2));
                double d10 = (double) min;
                double tan = Math.tan(Math.toRadians((double) ((-e10) / 2.0f))) * d10;
                if (hypot > tan) {
                    RectF rectF = new RectF(0.0f, 0.0f, (float) (hypot - tan), 0.0f);
                    this.f24820a.set(matrix2);
                    this.f24820a.preTranslate(this.f24794e, this.f24795f);
                    this.f24820a.preRotate(d());
                    aVar2 = aVar;
                    aVar2.b(canvas2, this.f24820a, rectF, i11);
                } else {
                    aVar2 = aVar;
                }
                float f10 = 2.0f * min;
                RectF rectF2 = new RectF(0.0f, 0.0f, f10, f10);
                this.f24820a.set(matrix2);
                this.f24820a.preTranslate(this.f24792c.f24812b, this.f24792c.f24813c);
                this.f24820a.preRotate(d());
                this.f24820a.preTranslate((float) ((-tan) - d10), -2.0f * min);
                double d11 = tan;
                aVar.c(canvas, this.f24820a, rectF2, (int) min, 450.0f, e10, new float[]{(float) (d10 + tan), f10});
                if (hypot2 > d11) {
                    RectF rectF3 = new RectF(0.0f, 0.0f, (float) (hypot2 - d11), 0.0f);
                    this.f24820a.set(matrix2);
                    this.f24820a.preTranslate(this.f24792c.f24812b, this.f24792c.f24813c);
                    this.f24820a.preRotate(c());
                    this.f24820a.preTranslate((float) d11, 0.0f);
                    aVar2.b(canvas, this.f24820a, rectF3, i10);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public float c() {
            return (float) Math.toDegrees(Math.atan((double) ((this.f24793d.f24813c - this.f24792c.f24813c) / (this.f24793d.f24812b - this.f24792c.f24812b))));
        }

        /* access modifiers changed from: package-private */
        public float d() {
            return (float) Math.toDegrees(Math.atan((double) ((this.f24792c.f24813c - this.f24795f) / (this.f24792c.f24812b - this.f24794e))));
        }

        /* access modifiers changed from: package-private */
        public float e() {
            float c10 = ((c() - d()) + 360.0f) % 360.0f;
            return c10 <= 180.0f ? c10 : c10 - 360.0f;
        }
    }

    static class d extends j {

        /* renamed from: c  reason: collision with root package name */
        private final g f24796c;

        /* renamed from: d  reason: collision with root package name */
        private final float f24797d;

        /* renamed from: e  reason: collision with root package name */
        private final float f24798e;

        public d(g gVar, float f10, float f11) {
            this.f24796c = gVar;
            this.f24797d = f10;
            this.f24798e = f11;
        }

        public void a(Matrix matrix, @NonNull com.google.android.material.shadow.a aVar, int i10, @NonNull Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot((double) (this.f24796c.f24813c - this.f24798e), (double) (this.f24796c.f24812b - this.f24797d)), 0.0f);
            this.f24820a.set(matrix);
            this.f24820a.preTranslate(this.f24797d, this.f24798e);
            this.f24820a.preRotate(c());
            aVar.b(canvas, this.f24820a, rectF, i10);
        }

        /* access modifiers changed from: package-private */
        public float c() {
            return (float) Math.toDegrees(Math.atan((double) ((this.f24796c.f24813c - this.f24798e) / (this.f24796c.f24812b - this.f24797d))));
        }
    }

    public static class e extends h {

        /* renamed from: h  reason: collision with root package name */
        private static final RectF f24799h = new RectF();
        @Deprecated

        /* renamed from: b  reason: collision with root package name */
        public float f24800b;
        @Deprecated

        /* renamed from: c  reason: collision with root package name */
        public float f24801c;
        @Deprecated

        /* renamed from: d  reason: collision with root package name */
        public float f24802d;
        @Deprecated

        /* renamed from: e  reason: collision with root package name */
        public float f24803e;
        @Deprecated

        /* renamed from: f  reason: collision with root package name */
        public float f24804f;
        @Deprecated

        /* renamed from: g  reason: collision with root package name */
        public float f24805g;

        public e(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* access modifiers changed from: private */
        public float j() {
            return this.f24803e;
        }

        /* access modifiers changed from: private */
        public float k() {
            return this.f24800b;
        }

        /* access modifiers changed from: private */
        public float l() {
            return this.f24802d;
        }

        /* access modifiers changed from: private */
        public float m() {
            return this.f24804f;
        }

        /* access modifiers changed from: private */
        public float n() {
            return this.f24805g;
        }

        /* access modifiers changed from: private */
        public float o() {
            return this.f24801c;
        }

        private void p(float f10) {
            this.f24803e = f10;
        }

        private void q(float f10) {
            this.f24800b = f10;
        }

        private void r(float f10) {
            this.f24802d = f10;
        }

        /* access modifiers changed from: private */
        public void s(float f10) {
            this.f24804f = f10;
        }

        /* access modifiers changed from: private */
        public void t(float f10) {
            this.f24805g = f10;
        }

        private void u(float f10) {
            this.f24801c = f10;
        }

        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f24814a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f24799h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    public static class f extends h {

        /* renamed from: b  reason: collision with root package name */
        private float f24806b;

        /* renamed from: c  reason: collision with root package name */
        private float f24807c;

        /* renamed from: d  reason: collision with root package name */
        private float f24808d;

        /* renamed from: e  reason: collision with root package name */
        private float f24809e;

        /* renamed from: f  reason: collision with root package name */
        private float f24810f;

        /* renamed from: g  reason: collision with root package name */
        private float f24811g;

        public f(float f10, float f11, float f12, float f13, float f14, float f15) {
            h(f10);
            j(f11);
            i(f12);
            k(f13);
            l(f14);
            m(f15);
        }

        private float b() {
            return this.f24806b;
        }

        private float c() {
            return this.f24808d;
        }

        private float d() {
            return this.f24807c;
        }

        private float e() {
            return this.f24807c;
        }

        private float f() {
            return this.f24810f;
        }

        private float g() {
            return this.f24811g;
        }

        private void h(float f10) {
            this.f24806b = f10;
        }

        private void i(float f10) {
            this.f24808d = f10;
        }

        private void j(float f10) {
            this.f24807c = f10;
        }

        private void k(float f10) {
            this.f24809e = f10;
        }

        private void l(float f10) {
            this.f24810f = f10;
        }

        private void m(float f10) {
            this.f24811g = f10;
        }

        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f24814a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.f24806b, this.f24807c, this.f24808d, this.f24809e, this.f24810f, this.f24811g);
            path.transform(matrix);
        }
    }

    public static class g extends h {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public float f24812b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public float f24813c;

        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f24814a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f24812b, this.f24813c);
            path.transform(matrix);
        }
    }

    public static abstract class h {

        /* renamed from: a  reason: collision with root package name */
        protected final Matrix f24814a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static class i extends h {
        @Deprecated

        /* renamed from: b  reason: collision with root package name */
        public float f24815b;
        @Deprecated

        /* renamed from: c  reason: collision with root package name */
        public float f24816c;
        @Deprecated

        /* renamed from: d  reason: collision with root package name */
        public float f24817d;
        @Deprecated

        /* renamed from: e  reason: collision with root package name */
        public float f24818e;

        private float f() {
            return this.f24815b;
        }

        private float g() {
            return this.f24816c;
        }

        private float h() {
            return this.f24817d;
        }

        private float i() {
            return this.f24818e;
        }

        /* access modifiers changed from: private */
        public void j(float f10) {
            this.f24815b = f10;
        }

        /* access modifiers changed from: private */
        public void k(float f10) {
            this.f24816c = f10;
        }

        /* access modifiers changed from: private */
        public void l(float f10) {
            this.f24817d = f10;
        }

        /* access modifiers changed from: private */
        public void m(float f10) {
            this.f24818e = f10;
        }

        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f24814a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(f(), g(), h(), i());
            path.transform(matrix);
        }
    }

    static abstract class j {

        /* renamed from: b  reason: collision with root package name */
        static final Matrix f24819b = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        final Matrix f24820a = new Matrix();

        j() {
        }

        public abstract void a(Matrix matrix, com.google.android.material.shadow.a aVar, int i10, Canvas canvas);

        public final void b(com.google.android.material.shadow.a aVar, int i10, Canvas canvas) {
            a(f24819b, aVar, i10, canvas);
        }
    }

    public p() {
        q(0.0f, 0.0f);
    }

    public p(float f10, float f11) {
        q(f10, f11);
    }

    private void b(float f10) {
        if (h() != f10) {
            float h10 = ((f10 - h()) + 360.0f) % 360.0f;
            if (h10 <= 180.0f) {
                e eVar = new e(j(), k(), j(), k());
                eVar.s(h());
                eVar.t(h10);
                this.f24786h.add(new b(eVar));
                s(f10);
            }
        }
    }

    private void c(j jVar, float f10, float f11) {
        b(f10);
        this.f24786h.add(jVar);
        s(f11);
    }

    private float h() {
        return this.f24783e;
    }

    private float i() {
        return this.f24784f;
    }

    private void s(float f10) {
        this.f24783e = f10;
    }

    private void t(float f10) {
        this.f24784f = f10;
    }

    private void u(float f10) {
        this.f24781c = f10;
    }

    private void v(float f10) {
        this.f24782d = f10;
    }

    private void w(float f10) {
        this.f24779a = f10;
    }

    private void x(float f10) {
        this.f24780b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        e eVar = new e(f10, f11, f12, f13);
        eVar.s(f14);
        eVar.t(f15);
        this.f24785g.add(eVar);
        b bVar = new b(eVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = (double) f16;
        u(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        v(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f24785g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f24785g.get(i10).a(matrix, path);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f24787i;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public j f(Matrix matrix) {
        b(i());
        return new a(new ArrayList(this.f24786h), new Matrix(matrix));
    }

    @RequiresApi(21)
    public void g(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f24785g.add(new f(f10, f11, f12, f13, f14, f15));
        this.f24787i = true;
        u(f14);
        v(f15);
    }

    /* access modifiers changed from: package-private */
    public float j() {
        return this.f24781c;
    }

    /* access modifiers changed from: package-private */
    public float k() {
        return this.f24782d;
    }

    /* access modifiers changed from: package-private */
    public float l() {
        return this.f24779a;
    }

    /* access modifiers changed from: package-private */
    public float m() {
        return this.f24780b;
    }

    public void n(float f10, float f11) {
        g gVar = new g();
        float unused = gVar.f24812b = f10;
        float unused2 = gVar.f24813c = f11;
        this.f24785g.add(gVar);
        d dVar = new d(gVar, j(), k());
        c(dVar, dVar.c() + 270.0f, dVar.c() + 270.0f);
        u(f10);
        v(f11);
    }

    public void o(float f10, float f11, float f12, float f13) {
        if ((Math.abs(f10 - j()) >= 0.001f || Math.abs(f11 - k()) >= 0.001f) && (Math.abs(f10 - f12) >= 0.001f || Math.abs(f11 - f13) >= 0.001f)) {
            g gVar = new g();
            float unused = gVar.f24812b = f10;
            float unused2 = gVar.f24813c = f11;
            this.f24785g.add(gVar);
            g gVar2 = new g();
            float unused3 = gVar2.f24812b = f12;
            float unused4 = gVar2.f24813c = f13;
            this.f24785g.add(gVar2);
            c cVar = new c(gVar, gVar2, j(), k());
            if (cVar.e() > 0.0f) {
                n(f10, f11);
                n(f12, f13);
                return;
            }
            c(cVar, cVar.d() + 270.0f, cVar.c() + 270.0f);
            u(f12);
            v(f13);
            return;
        }
        n(f12, f13);
    }

    @RequiresApi(21)
    public void p(float f10, float f11, float f12, float f13) {
        i iVar = new i();
        iVar.j(f10);
        iVar.k(f11);
        iVar.l(f12);
        iVar.m(f13);
        this.f24785g.add(iVar);
        this.f24787i = true;
        u(f12);
        v(f13);
    }

    public void q(float f10, float f11) {
        r(f10, f11, 270.0f, 0.0f);
    }

    public void r(float f10, float f11, float f12, float f13) {
        w(f10);
        x(f11);
        u(f10);
        v(f11);
        s(f12);
        t((f12 + f13) % 360.0f);
        this.f24785g.clear();
        this.f24786h.clear();
        this.f24787i = false;
    }
}

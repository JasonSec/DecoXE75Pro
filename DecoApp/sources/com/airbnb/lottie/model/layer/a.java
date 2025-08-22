package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.e;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.c;
import com.airbnb.lottie.animation.keyframe.g;
import com.airbnb.lottie.animation.keyframe.o;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.h;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.utils.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class a implements e, a.b, com.airbnb.lottie.model.e {
    private static final int A = 19;

    /* renamed from: x  reason: collision with root package name */
    private static final int f17038x = 2;

    /* renamed from: y  reason: collision with root package name */
    private static final int f17039y = 16;

    /* renamed from: z  reason: collision with root package name */
    private static final int f17040z = 1;

    /* renamed from: a  reason: collision with root package name */
    private final Path f17041a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final Matrix f17042b = new Matrix();

    /* renamed from: c  reason: collision with root package name */
    private final Paint f17043c = new com.airbnb.lottie.animation.a(1);

    /* renamed from: d  reason: collision with root package name */
    private final Paint f17044d = new com.airbnb.lottie.animation.a(1, PorterDuff.Mode.DST_IN);

    /* renamed from: e  reason: collision with root package name */
    private final Paint f17045e = new com.airbnb.lottie.animation.a(1, PorterDuff.Mode.DST_OUT);

    /* renamed from: f  reason: collision with root package name */
    private final Paint f17046f;

    /* renamed from: g  reason: collision with root package name */
    private final Paint f17047g;

    /* renamed from: h  reason: collision with root package name */
    private final RectF f17048h;

    /* renamed from: i  reason: collision with root package name */
    private final RectF f17049i;

    /* renamed from: j  reason: collision with root package name */
    private final RectF f17050j;

    /* renamed from: k  reason: collision with root package name */
    private final RectF f17051k;

    /* renamed from: l  reason: collision with root package name */
    private final String f17052l;

    /* renamed from: m  reason: collision with root package name */
    final Matrix f17053m;

    /* renamed from: n  reason: collision with root package name */
    final LottieDrawable f17054n;

    /* renamed from: o  reason: collision with root package name */
    final Layer f17055o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private g f17056p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public c f17057q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private a f17058r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private a f17059s;

    /* renamed from: t  reason: collision with root package name */
    private List<a> f17060t;

    /* renamed from: u  reason: collision with root package name */
    private final List<com.airbnb.lottie.animation.keyframe.a<?, ?>> f17061u;

    /* renamed from: v  reason: collision with root package name */
    final o f17062v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f17063w;

    /* renamed from: com.airbnb.lottie.model.layer.a$a  reason: collision with other inner class name */
    class C0194a implements a.b {
        C0194a() {
        }

        public void a() {
            a aVar = a.this;
            aVar.H(aVar.f17057q.o() == 1.0f);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17065a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f17066b;

        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|(3:29|30|32)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0078 */
        static {
            /*
                com.airbnb.lottie.model.content.Mask$MaskMode[] r0 = com.airbnb.lottie.model.content.Mask.MaskMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f17066b = r0
                r1 = 1
                com.airbnb.lottie.model.content.Mask$MaskMode r2 = com.airbnb.lottie.model.content.Mask.MaskMode.MASK_MODE_NONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f17066b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.airbnb.lottie.model.content.Mask$MaskMode r3 = com.airbnb.lottie.model.content.Mask.MaskMode.MASK_MODE_SUBTRACT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f17066b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.airbnb.lottie.model.content.Mask$MaskMode r4 = com.airbnb.lottie.model.content.Mask.MaskMode.MASK_MODE_INTERSECT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f17066b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.airbnb.lottie.model.content.Mask$MaskMode r5 = com.airbnb.lottie.model.content.Mask.MaskMode.MASK_MODE_ADD     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.airbnb.lottie.model.layer.Layer$LayerType[] r4 = com.airbnb.lottie.model.layer.Layer.LayerType.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f17065a = r4
                com.airbnb.lottie.model.layer.Layer$LayerType r5 = com.airbnb.lottie.model.layer.Layer.LayerType.SHAPE     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f17065a     // Catch:{ NoSuchFieldError -> 0x004e }
                com.airbnb.lottie.model.layer.Layer$LayerType r4 = com.airbnb.lottie.model.layer.Layer.LayerType.PRE_COMP     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f17065a     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.airbnb.lottie.model.layer.Layer$LayerType r1 = com.airbnb.lottie.model.layer.Layer.LayerType.SOLID     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = f17065a     // Catch:{ NoSuchFieldError -> 0x0062 }
                com.airbnb.lottie.model.layer.Layer$LayerType r1 = com.airbnb.lottie.model.layer.Layer.LayerType.IMAGE     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = f17065a     // Catch:{ NoSuchFieldError -> 0x006d }
                com.airbnb.lottie.model.layer.Layer$LayerType r1 = com.airbnb.lottie.model.layer.Layer.LayerType.NULL     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f17065a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.airbnb.lottie.model.layer.Layer$LayerType r1 = com.airbnb.lottie.model.layer.Layer.LayerType.TEXT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f17065a     // Catch:{ NoSuchFieldError -> 0x0083 }
                com.airbnb.lottie.model.layer.Layer$LayerType r1 = com.airbnb.lottie.model.layer.Layer.LayerType.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.a.b.<clinit>():void");
        }
    }

    a(LottieDrawable lottieDrawable, Layer layer) {
        com.airbnb.lottie.animation.a aVar = new com.airbnb.lottie.animation.a(1);
        this.f17046f = aVar;
        this.f17047g = new com.airbnb.lottie.animation.a(PorterDuff.Mode.CLEAR);
        this.f17048h = new RectF();
        this.f17049i = new RectF();
        this.f17050j = new RectF();
        this.f17051k = new RectF();
        this.f17053m = new Matrix();
        this.f17061u = new ArrayList();
        this.f17063w = true;
        this.f17054n = lottieDrawable;
        this.f17055o = layer;
        this.f17052l = layer.g() + "#draw";
        aVar.setXfermode(layer.f() == Layer.MatteType.INVERT ? new PorterDuffXfermode(PorterDuff.Mode.DST_OUT) : new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        o b10 = layer.u().b();
        this.f17062v = b10;
        b10.b(this);
        if (layer.e() != null && !layer.e().isEmpty()) {
            g gVar = new g(layer.e());
            this.f17056p = gVar;
            for (com.airbnb.lottie.animation.keyframe.a<h, Path> a10 : gVar.a()) {
                a10.a(this);
            }
            for (com.airbnb.lottie.animation.keyframe.a next : this.f17056p.c()) {
                i(next);
                next.a(this);
            }
        }
        I();
    }

    private void A() {
        this.f17054n.invalidateSelf();
    }

    private void B(float f10) {
        this.f17054n.t().n().e(this.f17055o.g(), f10);
    }

    /* access modifiers changed from: private */
    public void H(boolean z10) {
        if (z10 != this.f17063w) {
            this.f17063w = z10;
            A();
        }
    }

    private void I() {
        boolean z10 = true;
        if (!this.f17055o.c().isEmpty()) {
            c cVar = new c(this.f17055o.c());
            this.f17057q = cVar;
            cVar.k();
            this.f17057q.a(new C0194a());
            if (((Float) this.f17057q.h()).floatValue() != 1.0f) {
                z10 = false;
            }
            H(z10);
            i(this.f17057q);
            return;
        }
        H(true);
    }

    private void j(Canvas canvas, Matrix matrix, Mask mask, com.airbnb.lottie.animation.keyframe.a<h, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        this.f17041a.set(aVar.h());
        this.f17041a.transform(matrix);
        this.f17043c.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        canvas.drawPath(this.f17041a, this.f17043c);
    }

    private void k(Canvas canvas, Matrix matrix, Mask mask, com.airbnb.lottie.animation.keyframe.a<h, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        j.n(canvas, this.f17048h, this.f17044d);
        this.f17041a.set(aVar.h());
        this.f17041a.transform(matrix);
        this.f17043c.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        canvas.drawPath(this.f17041a, this.f17043c);
        canvas.restore();
    }

    private void l(Canvas canvas, Matrix matrix, Mask mask, com.airbnb.lottie.animation.keyframe.a<h, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        j.n(canvas, this.f17048h, this.f17043c);
        canvas.drawRect(this.f17048h, this.f17043c);
        this.f17041a.set(aVar.h());
        this.f17041a.transform(matrix);
        this.f17043c.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        canvas.drawPath(this.f17041a, this.f17045e);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, Mask mask, com.airbnb.lottie.animation.keyframe.a<h, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        j.n(canvas, this.f17048h, this.f17044d);
        canvas.drawRect(this.f17048h, this.f17043c);
        this.f17045e.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        this.f17041a.set(aVar.h());
        this.f17041a.transform(matrix);
        canvas.drawPath(this.f17041a, this.f17045e);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, Mask mask, com.airbnb.lottie.animation.keyframe.a<h, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        j.n(canvas, this.f17048h, this.f17045e);
        canvas.drawRect(this.f17048h, this.f17043c);
        this.f17045e.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        this.f17041a.set(aVar.h());
        this.f17041a.transform(matrix);
        canvas.drawPath(this.f17041a, this.f17045e);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix) {
        com.airbnb.lottie.e.a("Layer#saveLayer");
        j.o(canvas, this.f17048h, this.f17044d, 19);
        if (Build.VERSION.SDK_INT < 28) {
            s(canvas);
        }
        com.airbnb.lottie.e.b("Layer#saveLayer");
        for (int i10 = 0; i10 < this.f17056p.b().size(); i10++) {
            Mask mask = this.f17056p.b().get(i10);
            com.airbnb.lottie.animation.keyframe.a aVar = this.f17056p.a().get(i10);
            com.airbnb.lottie.animation.keyframe.a aVar2 = this.f17056p.c().get(i10);
            int i11 = b.f17066b[mask.a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f17043c.setColor(-16777216);
                        this.f17043c.setAlpha(255);
                        canvas.drawRect(this.f17048h, this.f17043c);
                    }
                    Canvas canvas2 = canvas;
                    Matrix matrix2 = matrix;
                    if (mask.d()) {
                        n(canvas2, matrix2, mask, aVar, aVar2);
                    } else {
                        p(canvas2, matrix2, mask, aVar, aVar2);
                    }
                } else if (i11 == 3) {
                    Canvas canvas3 = canvas;
                    Matrix matrix3 = matrix;
                    if (mask.d()) {
                        m(canvas3, matrix3, mask, aVar, aVar2);
                    } else {
                        k(canvas3, matrix3, mask, aVar, aVar2);
                    }
                } else if (i11 == 4) {
                    Canvas canvas4 = canvas;
                    Matrix matrix4 = matrix;
                    if (mask.d()) {
                        l(canvas4, matrix4, mask, aVar, aVar2);
                    } else {
                        j(canvas4, matrix4, mask, aVar, aVar2);
                    }
                }
            } else if (q()) {
                this.f17043c.setAlpha(255);
                canvas.drawRect(this.f17048h, this.f17043c);
            }
        }
        com.airbnb.lottie.e.a("Layer#restoreLayer");
        canvas.restore();
        com.airbnb.lottie.e.b("Layer#restoreLayer");
    }

    private void p(Canvas canvas, Matrix matrix, Mask mask, com.airbnb.lottie.animation.keyframe.a<h, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        this.f17041a.set(aVar.h());
        this.f17041a.transform(matrix);
        canvas.drawPath(this.f17041a, this.f17045e);
    }

    private boolean q() {
        if (this.f17056p.a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f17056p.b().size(); i10++) {
            if (this.f17056p.b().get(i10).a() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void r() {
        if (this.f17060t == null) {
            if (this.f17059s == null) {
                this.f17060t = Collections.emptyList();
                return;
            }
            this.f17060t = new ArrayList();
            for (a aVar = this.f17059s; aVar != null; aVar = aVar.f17059s) {
                this.f17060t.add(aVar);
            }
        }
    }

    private void s(Canvas canvas) {
        com.airbnb.lottie.e.a("Layer#clearLayer");
        RectF rectF = this.f17048h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f17047g);
        com.airbnb.lottie.e.b("Layer#clearLayer");
    }

    @Nullable
    static a u(Layer layer, LottieDrawable lottieDrawable, f fVar) {
        switch (b.f17065a[layer.d().ordinal()]) {
            case 1:
                return new e(lottieDrawable, layer);
            case 2:
                return new b(lottieDrawable, layer, fVar.o(layer.k()), fVar);
            case 3:
                return new f(lottieDrawable, layer);
            case 4:
                return new c(lottieDrawable, layer);
            case 5:
                return new d(lottieDrawable, layer);
            case 6:
                return new g(lottieDrawable, layer);
            default:
                com.airbnb.lottie.utils.f.e("Unknown layer type " + layer.d());
                return null;
        }
    }

    private void y(RectF rectF, Matrix matrix) {
        this.f17049i.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (w()) {
            int size = this.f17056p.b().size();
            int i10 = 0;
            while (i10 < size) {
                Mask mask = this.f17056p.b().get(i10);
                this.f17041a.set((Path) this.f17056p.a().get(i10).h());
                this.f17041a.transform(matrix);
                int i11 = b.f17066b[mask.a().ordinal()];
                if (i11 != 1 && i11 != 2) {
                    if ((i11 != 3 && i11 != 4) || !mask.d()) {
                        this.f17041a.computeBounds(this.f17051k, false);
                        RectF rectF2 = this.f17049i;
                        if (i10 == 0) {
                            rectF2.set(this.f17051k);
                        } else {
                            rectF2.set(Math.min(rectF2.left, this.f17051k.left), Math.min(this.f17049i.top, this.f17051k.top), Math.max(this.f17049i.right, this.f17051k.right), Math.max(this.f17049i.bottom, this.f17051k.bottom));
                        }
                        i10++;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (!rectF.intersect(this.f17049i)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    private void z(RectF rectF, Matrix matrix) {
        if (x() && this.f17055o.f() != Layer.MatteType.INVERT) {
            this.f17050j.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f17058r.e(this.f17050j, matrix, true);
            if (!rectF.intersect(this.f17050j)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    public void C(com.airbnb.lottie.animation.keyframe.a<?, ?> aVar) {
        this.f17061u.remove(aVar);
    }

    /* access modifiers changed from: package-private */
    public void D(d dVar, int i10, List<d> list, d dVar2) {
    }

    /* access modifiers changed from: package-private */
    public void E(@Nullable a aVar) {
        this.f17058r = aVar;
    }

    /* access modifiers changed from: package-private */
    public void F(@Nullable a aVar) {
        this.f17059s = aVar;
    }

    /* access modifiers changed from: package-private */
    public void G(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f17062v.j(f10);
        if (this.f17056p != null) {
            for (int i10 = 0; i10 < this.f17056p.a().size(); i10++) {
                this.f17056p.a().get(i10).l(f10);
            }
        }
        if (this.f17055o.t() != 0.0f) {
            f10 /= this.f17055o.t();
        }
        c cVar = this.f17057q;
        if (cVar != null) {
            cVar.l(f10 / this.f17055o.t());
        }
        a aVar = this.f17058r;
        if (aVar != null) {
            this.f17058r.G(aVar.f17055o.t() * f10);
        }
        for (int i11 = 0; i11 < this.f17061u.size(); i11++) {
            this.f17061u.get(i11).l(f10);
        }
    }

    public void a() {
        A();
    }

    public void b(List<com.airbnb.lottie.animation.content.c> list, List<com.airbnb.lottie.animation.content.c> list2) {
    }

    @CallSuper
    public <T> void c(T t10, @Nullable com.airbnb.lottie.value.j<T> jVar) {
        this.f17062v.c(t10, jVar);
    }

    public void d(d dVar, int i10, List<d> list, d dVar2) {
        if (dVar.h(getName(), i10)) {
            if (!"__container".equals(getName())) {
                dVar2 = dVar2.a(getName());
                if (dVar.c(getName(), i10)) {
                    list.add(dVar2.j(this));
                }
            }
            if (dVar.i(getName(), i10)) {
                D(dVar, i10 + dVar.e(getName(), i10), list, dVar2);
            }
        }
    }

    @CallSuper
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f17048h.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.f17053m.set(matrix);
        if (z10) {
            List<a> list = this.f17060t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f17053m.preConcat(this.f17060t.get(size).f17062v.f());
                }
            } else {
                a aVar = this.f17059s;
                if (aVar != null) {
                    this.f17053m.preConcat(aVar.f17062v.f());
                }
            }
        }
        this.f17053m.preConcat(this.f17062v.f());
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        com.airbnb.lottie.e.a(this.f17052l);
        if (!this.f17063w || this.f17055o.v()) {
            com.airbnb.lottie.e.b(this.f17052l);
            return;
        }
        r();
        com.airbnb.lottie.e.a("Layer#parentMatrix");
        this.f17042b.reset();
        this.f17042b.set(matrix);
        for (int size = this.f17060t.size() - 1; size >= 0; size--) {
            this.f17042b.preConcat(this.f17060t.get(size).f17062v.f());
        }
        com.airbnb.lottie.e.b("Layer#parentMatrix");
        int intValue = (int) ((((((float) i10) / 255.0f) * ((float) (this.f17062v.h() == null ? 100 : this.f17062v.h().h().intValue()))) / 100.0f) * 255.0f);
        if (x() || w()) {
            com.airbnb.lottie.e.a("Layer#computeBounds");
            e(this.f17048h, this.f17042b, false);
            z(this.f17048h, matrix);
            this.f17042b.preConcat(this.f17062v.f());
            y(this.f17048h, this.f17042b);
            if (!this.f17048h.intersect(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight())) {
                this.f17048h.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.airbnb.lottie.e.b("Layer#computeBounds");
            if (!this.f17048h.isEmpty()) {
                com.airbnb.lottie.e.a("Layer#saveLayer");
                this.f17043c.setAlpha(255);
                j.n(canvas, this.f17048h, this.f17043c);
                com.airbnb.lottie.e.b("Layer#saveLayer");
                s(canvas);
                com.airbnb.lottie.e.a("Layer#drawLayer");
                t(canvas, this.f17042b, intValue);
                com.airbnb.lottie.e.b("Layer#drawLayer");
                if (w()) {
                    o(canvas, this.f17042b);
                }
                if (x()) {
                    com.airbnb.lottie.e.a("Layer#drawMatte");
                    com.airbnb.lottie.e.a("Layer#saveLayer");
                    j.o(canvas, this.f17048h, this.f17046f, 19);
                    com.airbnb.lottie.e.b("Layer#saveLayer");
                    s(canvas);
                    this.f17058r.g(canvas, matrix, intValue);
                    com.airbnb.lottie.e.a("Layer#restoreLayer");
                    canvas.restore();
                    com.airbnb.lottie.e.b("Layer#restoreLayer");
                    com.airbnb.lottie.e.b("Layer#drawMatte");
                }
                com.airbnb.lottie.e.a("Layer#restoreLayer");
                canvas.restore();
                com.airbnb.lottie.e.b("Layer#restoreLayer");
            }
            B(com.airbnb.lottie.e.b(this.f17052l));
            return;
        }
        this.f17042b.preConcat(this.f17062v.f());
        com.airbnb.lottie.e.a("Layer#drawLayer");
        t(canvas, this.f17042b, intValue);
        com.airbnb.lottie.e.b("Layer#drawLayer");
        B(com.airbnb.lottie.e.b(this.f17052l));
    }

    public String getName() {
        return this.f17055o.g();
    }

    public void i(@Nullable com.airbnb.lottie.animation.keyframe.a<?, ?> aVar) {
        if (aVar != null) {
            this.f17061u.add(aVar);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void t(Canvas canvas, Matrix matrix, int i10);

    /* access modifiers changed from: package-private */
    public Layer v() {
        return this.f17055o;
    }

    /* access modifiers changed from: package-private */
    public boolean w() {
        g gVar = this.f17056p;
        return gVar != null && !gVar.a().isEmpty();
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return this.f17058r != null;
    }
}

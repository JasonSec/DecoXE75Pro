package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.h;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.e;
import com.airbnb.lottie.f;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.value.j;
import java.util.ArrayList;
import java.util.List;

public class b extends a {
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> B;
    private final List<a> C = new ArrayList();
    private final RectF D = new RectF();
    private final RectF E = new RectF();
    private Paint F = new Paint();
    @Nullable
    private Boolean G;
    @Nullable
    private Boolean H;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17067a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.airbnb.lottie.model.layer.Layer$MatteType[] r0 = com.airbnb.lottie.model.layer.Layer.MatteType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f17067a = r0
                com.airbnb.lottie.model.layer.Layer$MatteType r1 = com.airbnb.lottie.model.layer.Layer.MatteType.ADD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f17067a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.airbnb.lottie.model.layer.Layer$MatteType r1 = com.airbnb.lottie.model.layer.Layer.MatteType.INVERT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.b.a.<clinit>():void");
        }
    }

    public b(LottieDrawable lottieDrawable, Layer layer, List<Layer> list, f fVar) {
        super(lottieDrawable, layer);
        int i10;
        a aVar;
        com.airbnb.lottie.model.animatable.b s10 = layer.s();
        if (s10 != null) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> a10 = s10.a();
            this.B = a10;
            i(a10);
            this.B.a(this);
        } else {
            this.B = null;
        }
        h hVar = new h(fVar.j().size());
        int size = list.size() - 1;
        a aVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = list.get(size);
            a u10 = a.u(layer2, lottieDrawable, fVar);
            if (u10 != null) {
                hVar.p(u10.v().b(), u10);
                if (aVar2 != null) {
                    aVar2.E(u10);
                    aVar2 = null;
                } else {
                    this.C.add(0, u10);
                    int i11 = a.f17067a[layer2.f().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        aVar2 = u10;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < hVar.y(); i10++) {
            a aVar3 = (a) hVar.i(hVar.o(i10));
            if (!(aVar3 == null || (aVar = (a) hVar.i(aVar3.v().h())) == null)) {
                aVar3.F(aVar);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void D(d dVar, int i10, List<d> list, d dVar2) {
        for (int i11 = 0; i11 < this.C.size(); i11++) {
            this.C.get(i11).d(dVar, i10, list, dVar2);
        }
    }

    public void G(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        super.G(f10);
        if (this.B != null) {
            f10 = ((this.B.h().floatValue() * this.f17055o.a().h()) - this.f17055o.a().p()) / (this.f17054n.t().e() + 0.01f);
        }
        if (this.B == null) {
            f10 -= this.f17055o.p();
        }
        if (this.f17055o.t() != 0.0f) {
            f10 /= this.f17055o.t();
        }
        for (int size = this.C.size() - 1; size >= 0; size--) {
            this.C.get(size).G(f10);
        }
    }

    public boolean J() {
        if (this.H == null) {
            int size = this.C.size() - 1;
            while (size >= 0) {
                a aVar = this.C.get(size);
                if (!(aVar instanceof e)) {
                    if ((aVar instanceof b) && ((b) aVar).J()) {
                    }
                    size--;
                } else if (!aVar.w()) {
                    size--;
                }
                this.H = Boolean.TRUE;
                return true;
            }
            this.H = Boolean.FALSE;
        }
        return this.H.booleanValue();
    }

    public boolean K() {
        if (this.G == null) {
            if (!x()) {
                int size = this.C.size() - 1;
                while (size >= 0) {
                    if (!this.C.get(size).x()) {
                        size--;
                    }
                }
                this.G = Boolean.FALSE;
            }
            this.G = Boolean.TRUE;
            return true;
        }
        return this.G.booleanValue();
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        super.c(t10, jVar);
        if (t10 != l.A) {
            return;
        }
        if (jVar == null) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar = this.B;
            if (aVar != null) {
                aVar.m((j<Float>) null);
                return;
            }
            return;
        }
        p pVar = new p(jVar);
        this.B = pVar;
        pVar.a(this);
        i(this.B);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        for (int size = this.C.size() - 1; size >= 0; size--) {
            this.D.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.C.get(size).e(this.D, this.f17053m, true);
            rectF.union(this.D);
        }
    }

    /* access modifiers changed from: package-private */
    public void t(Canvas canvas, Matrix matrix, int i10) {
        e.a("CompositionLayer#draw");
        this.E.set(0.0f, 0.0f, (float) this.f17055o.j(), (float) this.f17055o.i());
        matrix.mapRect(this.E);
        boolean z10 = this.f17054n.O() && this.C.size() > 1 && i10 != 255;
        if (z10) {
            this.F.setAlpha(i10);
            com.airbnb.lottie.utils.j.n(canvas, this.E, this.F);
        } else {
            canvas.save();
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.C.size() - 1; size >= 0; size--) {
            if (!this.E.isEmpty() ? canvas.clipRect(this.E) : true) {
                this.C.get(size).g(canvas, matrix, i10);
            }
        }
        canvas.restore();
        e.b("CompositionLayer#draw");
    }
}

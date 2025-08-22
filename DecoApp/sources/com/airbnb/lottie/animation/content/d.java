package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.o;
import com.airbnb.lottie.model.animatable.l;
import com.airbnb.lottie.model.content.b;
import com.airbnb.lottie.model.content.j;
import com.airbnb.lottie.model.e;
import java.util.ArrayList;
import java.util.List;

public class d implements e, n, a.b, e {

    /* renamed from: a  reason: collision with root package name */
    private Paint f16610a;

    /* renamed from: b  reason: collision with root package name */
    private RectF f16611b;

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f16612c;

    /* renamed from: d  reason: collision with root package name */
    private final Path f16613d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f16614e;

    /* renamed from: f  reason: collision with root package name */
    private final String f16615f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f16616g;

    /* renamed from: h  reason: collision with root package name */
    private final List<c> f16617h;

    /* renamed from: i  reason: collision with root package name */
    private final LottieDrawable f16618i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private List<n> f16619j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private o f16620k;

    public d(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, j jVar) {
        this(lottieDrawable, aVar, jVar.c(), jVar.d(), f(lottieDrawable, aVar, jVar.b()), h(jVar.b()));
    }

    d(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, String str, boolean z10, List<c> list, @Nullable l lVar) {
        this.f16610a = new com.airbnb.lottie.animation.a();
        this.f16611b = new RectF();
        this.f16612c = new Matrix();
        this.f16613d = new Path();
        this.f16614e = new RectF();
        this.f16615f = str;
        this.f16618i = lottieDrawable;
        this.f16616g = z10;
        this.f16617h = list;
        if (lVar != null) {
            o b10 = lVar.b();
            this.f16620k = b10;
            b10.a(aVar);
            this.f16620k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).f(list.listIterator(list.size()));
        }
    }

    private static List<c> f(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, List<b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            c a10 = list.get(i10).a(lottieDrawable, aVar);
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        return arrayList;
    }

    @Nullable
    static l h(List<b> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            b bVar = list.get(i10);
            if (bVar instanceof l) {
                return (l) bVar;
            }
        }
        return null;
    }

    private boolean k() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f16617h.size(); i11++) {
            if ((this.f16617h.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        this.f16618i.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f16617h.size());
        arrayList.addAll(list);
        for (int size = this.f16617h.size() - 1; size >= 0; size--) {
            c cVar = this.f16617h.get(size);
            cVar.b(arrayList, this.f16617h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    public <T> void c(T t10, @Nullable com.airbnb.lottie.value.j<T> jVar) {
        o oVar = this.f16620k;
        if (oVar != null) {
            oVar.c(t10, jVar);
        }
    }

    public void d(com.airbnb.lottie.model.d dVar, int i10, List<com.airbnb.lottie.model.d> list, com.airbnb.lottie.model.d dVar2) {
        if (dVar.h(getName(), i10)) {
            if (!"__container".equals(getName())) {
                dVar2 = dVar2.a(getName());
                if (dVar.c(getName(), i10)) {
                    list.add(dVar2.j(this));
                }
            }
            if (dVar.i(getName(), i10)) {
                int e10 = i10 + dVar.e(getName(), i10);
                for (int i11 = 0; i11 < this.f16617h.size(); i11++) {
                    c cVar = this.f16617h.get(i11);
                    if (cVar instanceof e) {
                        ((e) cVar).d(dVar, e10, list, dVar2);
                    }
                }
            }
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f16612c.set(matrix);
        o oVar = this.f16620k;
        if (oVar != null) {
            this.f16612c.preConcat(oVar.f());
        }
        this.f16614e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f16617h.size() - 1; size >= 0; size--) {
            c cVar = this.f16617h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).e(this.f16614e, this.f16612c, z10);
                rectF.union(this.f16614e);
            }
        }
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (!this.f16616g) {
            this.f16612c.set(matrix);
            o oVar = this.f16620k;
            if (oVar != null) {
                this.f16612c.preConcat(oVar.f());
                i10 = (int) ((((((float) (this.f16620k.h() == null ? 100 : this.f16620k.h().h().intValue())) / 100.0f) * ((float) i10)) / 255.0f) * 255.0f);
            }
            boolean z10 = this.f16618i.O() && k() && i10 != 255;
            if (z10) {
                this.f16611b.set(0.0f, 0.0f, 0.0f, 0.0f);
                e(this.f16611b, this.f16612c, true);
                this.f16610a.setAlpha(i10);
                com.airbnb.lottie.utils.j.n(canvas, this.f16611b, this.f16610a);
            }
            if (z10) {
                i10 = 255;
            }
            for (int size = this.f16617h.size() - 1; size >= 0; size--) {
                c cVar = this.f16617h.get(size);
                if (cVar instanceof e) {
                    ((e) cVar).g(canvas, this.f16612c, i10);
                }
            }
            if (z10) {
                canvas.restore();
            }
        }
    }

    public String getName() {
        return this.f16615f;
    }

    public Path getPath() {
        this.f16612c.reset();
        o oVar = this.f16620k;
        if (oVar != null) {
            this.f16612c.set(oVar.f());
        }
        this.f16613d.reset();
        if (this.f16616g) {
            return this.f16613d;
        }
        for (int size = this.f16617h.size() - 1; size >= 0; size--) {
            c cVar = this.f16617h.get(size);
            if (cVar instanceof n) {
                this.f16613d.addPath(((n) cVar).getPath(), this.f16612c);
            }
        }
        return this.f16613d;
    }

    /* access modifiers changed from: package-private */
    public List<n> i() {
        if (this.f16619j == null) {
            this.f16619j = new ArrayList();
            for (int i10 = 0; i10 < this.f16617h.size(); i10++) {
                c cVar = this.f16617h.get(i10);
                if (cVar instanceof n) {
                    this.f16619j.add((n) cVar);
                }
            }
        }
        return this.f16619j;
    }

    /* access modifiers changed from: package-private */
    public Matrix j() {
        o oVar = this.f16620k;
        if (oVar != null) {
            return oVar.f();
        }
        this.f16612c.reset();
        return this.f16612c;
    }
}

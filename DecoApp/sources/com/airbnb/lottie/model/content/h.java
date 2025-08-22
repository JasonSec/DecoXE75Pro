package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.airbnb.lottie.model.a;
import com.airbnb.lottie.utils.f;
import com.airbnb.lottie.utils.i;
import java.util.ArrayList;
import java.util.List;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f16990a;

    /* renamed from: b  reason: collision with root package name */
    private PointF f16991b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f16992c;

    public h() {
        this.f16990a = new ArrayList();
    }

    public h(PointF pointF, boolean z10, List<a> list) {
        this.f16991b = pointF;
        this.f16992c = z10;
        this.f16990a = new ArrayList(list);
    }

    private void e(float f10, float f11) {
        if (this.f16991b == null) {
            this.f16991b = new PointF();
        }
        this.f16991b.set(f10, f11);
    }

    public List<a> a() {
        return this.f16990a;
    }

    public PointF b() {
        return this.f16991b;
    }

    public void c(h hVar, h hVar2, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (this.f16991b == null) {
            this.f16991b = new PointF();
        }
        this.f16992c = hVar.d() || hVar2.d();
        if (hVar.a().size() != hVar2.a().size()) {
            f.e("Curves must have the same number of control points. Shape 1: " + hVar.a().size() + "\tShape 2: " + hVar2.a().size());
        }
        int min = Math.min(hVar.a().size(), hVar2.a().size());
        if (this.f16990a.size() < min) {
            for (int size = this.f16990a.size(); size < min; size++) {
                this.f16990a.add(new a());
            }
        } else if (this.f16990a.size() > min) {
            for (int size2 = this.f16990a.size() - 1; size2 >= min; size2--) {
                List<a> list = this.f16990a;
                list.remove(list.size() - 1);
            }
        }
        PointF b10 = hVar.b();
        PointF b11 = hVar2.b();
        e(i.j(b10.x, b11.x, f10), i.j(b10.y, b11.y, f10));
        for (int size3 = this.f16990a.size() - 1; size3 >= 0; size3--) {
            a aVar = hVar.a().get(size3);
            a aVar2 = hVar2.a().get(size3);
            PointF a10 = aVar.a();
            PointF b12 = aVar.b();
            PointF c10 = aVar.c();
            PointF a11 = aVar2.a();
            PointF b13 = aVar2.b();
            PointF c11 = aVar2.c();
            this.f16990a.get(size3).d(i.j(a10.x, a11.x, f10), i.j(a10.y, a11.y, f10));
            this.f16990a.get(size3).e(i.j(b12.x, b13.x, f10), i.j(b12.y, b13.y, f10));
            this.f16990a.get(size3).f(i.j(c10.x, c11.x, f10), i.j(c10.y, c11.y, f10));
        }
    }

    public boolean d() {
        return this.f16992c;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f16990a.size() + "closed=" + this.f16992c + '}';
    }
}

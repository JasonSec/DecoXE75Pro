package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
class b implements e {
    b() {
    }

    private f p(d dVar) {
        return (f) dVar.d();
    }

    public void a() {
    }

    public void b(d dVar, float f10) {
        p(dVar).h(f10);
    }

    public float c(d dVar) {
        return p(dVar).d();
    }

    public void d(d dVar, float f10) {
        dVar.g().setElevation(f10);
    }

    public float e(d dVar) {
        return p(dVar).c();
    }

    public ColorStateList f(d dVar) {
        return p(dVar).b();
    }

    public float g(d dVar) {
        return c(dVar) * 2.0f;
    }

    public void h(d dVar) {
        o(dVar, e(dVar));
    }

    public void i(d dVar, Context context, ColorStateList colorStateList, float f10, float f11, float f12) {
        dVar.b(new f(colorStateList, f10));
        View g10 = dVar.g();
        g10.setClipToOutline(true);
        g10.setElevation(f11);
        o(dVar, f12);
    }

    public float j(d dVar) {
        return dVar.g().getElevation();
    }

    public void k(d dVar) {
        o(dVar, e(dVar));
    }

    public void l(d dVar) {
        if (!dVar.c()) {
            dVar.a(0, 0, 0, 0);
            return;
        }
        float e10 = e(dVar);
        float c10 = c(dVar);
        int ceil = (int) Math.ceil((double) g.c(e10, c10, dVar.f()));
        int ceil2 = (int) Math.ceil((double) g.d(e10, c10, dVar.f()));
        dVar.a(ceil, ceil2, ceil, ceil2);
    }

    public float m(d dVar) {
        return c(dVar) * 2.0f;
    }

    public void n(d dVar, @Nullable ColorStateList colorStateList) {
        p(dVar).f(colorStateList);
    }

    public void o(d dVar, float f10) {
        p(dVar).g(f10, dVar.c(), dVar.f());
        l(dVar);
    }
}

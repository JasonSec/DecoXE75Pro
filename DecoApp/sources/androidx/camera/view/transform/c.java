package androidx.camera.view.transform;

import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.q1;
import androidx.camera.view.TransformExperimental;

@RequiresApi(21)
@TransformExperimental
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private boolean f5333a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5334b;

    private RectF a(@NonNull q1 q1Var) {
        return this.f5333a ? new RectF(q1Var.t2()) : new RectF(0.0f, 0.0f, (float) q1Var.getWidth(), (float) q1Var.getHeight());
    }

    static RectF c(RectF rectF, int i10) {
        return u.g(i10) ? new RectF(0.0f, 0.0f, rectF.height(), rectF.width()) : new RectF(0.0f, 0.0f, rectF.width(), rectF.height());
    }

    private int d(@NonNull q1 q1Var) {
        if (this.f5334b) {
            return q1Var.e3().c();
        }
        return 0;
    }

    @NonNull
    public d b(@NonNull q1 q1Var) {
        int d10 = d(q1Var);
        RectF a10 = a(q1Var);
        Matrix d11 = u.d(a10, c(a10, d10), d10);
        d11.preConcat(u.b(q1Var.t2()));
        return new d(d11, u.k(q1Var.t2()));
    }

    public boolean e() {
        return this.f5333a;
    }

    public boolean f() {
        return this.f5334b;
    }

    public void g(boolean z10) {
        this.f5333a = z10;
    }

    public void h(boolean z10) {
        this.f5334b = z10;
    }
}

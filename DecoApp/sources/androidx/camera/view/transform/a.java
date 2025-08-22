package androidx.camera.view.transform;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.y1;
import androidx.camera.view.TransformExperimental;
import androidx.core.util.r;

@RequiresApi(21)
@TransformExperimental
public final class a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f5329b = "CoordinateTransform";

    /* renamed from: c  reason: collision with root package name */
    private static final String f5330c = "The source viewport (%s) does not match the target viewport (%s). Please make sure they are associated with the same Viewport.";

    /* renamed from: a  reason: collision with root package name */
    private final Matrix f5331a;

    public a(@NonNull d dVar, @NonNull d dVar2) {
        if (!u.h(dVar.b(), false, dVar2.b(), false)) {
            y1.p(f5329b, String.format(f5330c, new Object[]{dVar.b(), dVar2.b()}));
        }
        Matrix matrix = new Matrix();
        this.f5331a = matrix;
        r.o(dVar.a().invert(matrix), "The source transform cannot be inverted");
        matrix.postConcat(dVar2.a());
    }

    public void a(@NonNull PointF pointF) {
        float[] fArr = {pointF.x, pointF.y};
        this.f5331a.mapPoints(fArr);
        pointF.x = fArr[0];
        pointF.y = fArr[1];
    }

    public void b(@NonNull float[] fArr) {
        this.f5331a.mapPoints(fArr);
    }

    public void c(@NonNull RectF rectF) {
        this.f5331a.mapRect(rectF);
    }

    public void d(@NonNull Matrix matrix) {
        matrix.set(this.f5331a);
    }
}

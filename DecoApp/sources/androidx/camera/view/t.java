package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Size;
import androidx.annotation.AnyThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.camera.core.d2;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
class t extends d2 {

    /* renamed from: d  reason: collision with root package name */
    static final PointF f5326d = new PointF(2.0f, 2.0f);
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final m f5327b;
    @GuardedBy("this")
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Matrix f5328c;

    t(@NonNull m mVar) {
        this.f5327b = mVar;
    }

    /* access modifiers changed from: protected */
    @NonNull
    @AnyThread
    public PointF a(float f10, float f11) {
        float[] fArr = {f10, f11};
        synchronized (this) {
            Matrix matrix = this.f5328c;
            if (matrix == null) {
                PointF pointF = f5326d;
                return pointF;
            }
            matrix.mapPoints(fArr);
            return new PointF(fArr[0], fArr[1]);
        }
    }

    /* access modifiers changed from: package-private */
    @UiThread
    public void e(@NonNull Size size, int i10) {
        androidx.camera.core.impl.utils.t.b();
        synchronized (this) {
            if (size.getWidth() != 0) {
                if (size.getHeight() != 0) {
                    this.f5328c = this.f5327b.c(size, i10);
                    return;
                }
            }
            this.f5328c = null;
        }
    }
}

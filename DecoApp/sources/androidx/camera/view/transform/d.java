package androidx.camera.view.transform;

import android.graphics.Matrix;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.view.TransformExperimental;

@RequiresApi(21)
@TransformExperimental
public final class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Matrix f5335a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final Size f5336b;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public d(@NonNull Matrix matrix, @NonNull Size size) {
        this.f5335a = matrix;
        this.f5336b = size;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Matrix a() {
        return this.f5335a;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Size b() {
        return this.f5336b;
    }
}

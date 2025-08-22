package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.utils.ExifData;

@RequiresApi(21)
public interface m1 {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    void a(@NonNull ExifData.b bVar);

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    j2 b();

    int c();

    long d();

    @NonNull
    Matrix e() {
        return new Matrix();
    }
}

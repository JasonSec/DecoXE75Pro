package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.utils.ExifData;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class x1 implements m1 {
    @NonNull
    public static m1 f(@NonNull j2 j2Var, long j10, int i10, @NonNull Matrix matrix) {
        return new h(j2Var, j10, i10, matrix);
    }

    public void a(@NonNull ExifData.b bVar) {
        bVar.n(c());
    }

    @NonNull
    public abstract j2 b();

    public abstract int c();

    public abstract long d();

    @NonNull
    public abstract Matrix e();
}

package androidx.camera.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.x3;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
public abstract class f implements x3 {
    @NonNull
    public static x3 e(float f10, float f11, float f12, float f13) {
        return new a(f10, f11, f12, f13);
    }

    @NonNull
    public static x3 f(@NonNull x3 x3Var) {
        return new a(x3Var.d(), x3Var.a(), x3Var.c(), x3Var.b());
    }

    public abstract float a();

    public abstract float b();

    public abstract float c();

    public abstract float d();
}

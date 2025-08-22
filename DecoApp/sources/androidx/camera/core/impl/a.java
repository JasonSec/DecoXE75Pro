package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
public abstract class a {
    a() {
    }

    @NonNull
    public static a a(@NonNull SurfaceConfig surfaceConfig, int i10, @NonNull Size size, @Nullable Range<Integer> range) {
        return new b(surfaceConfig, i10, size, range);
    }

    public abstract int b();

    @NonNull
    public abstract Size c();

    @NonNull
    public abstract SurfaceConfig d();

    @Nullable
    public abstract Range<Integer> e();
}

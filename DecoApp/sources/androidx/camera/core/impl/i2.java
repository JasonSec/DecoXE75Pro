package androidx.camera.core.impl;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
public abstract class i2 {
    i2() {
    }

    @NonNull
    public static i2 a(@NonNull Size size, @NonNull Size size2, @NonNull Size size3) {
        return new l(size, size2, size3);
    }

    @NonNull
    public abstract Size b();

    @NonNull
    public abstract Size c();

    @NonNull
    public abstract Size d();
}

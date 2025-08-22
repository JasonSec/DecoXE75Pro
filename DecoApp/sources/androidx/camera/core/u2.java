package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
public abstract class u2 {
    u2() {
    }

    @NonNull
    static u2 a(@NonNull Size size, @NonNull Rect rect, int i10) {
        return new i(size, rect, i10);
    }

    @NonNull
    public abstract Rect b();

    @NonNull
    public abstract Size c();

    public abstract int d();
}

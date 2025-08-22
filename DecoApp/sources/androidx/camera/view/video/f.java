package androidx.camera.view.video;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
@ExperimentalVideo
public abstract class f {
    f() {
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static f a(@Nullable Uri uri) {
        return new c(uri);
    }

    @Nullable
    public abstract Uri b();
}

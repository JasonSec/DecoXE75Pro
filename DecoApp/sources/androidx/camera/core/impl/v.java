package androidx.camera.core.impl;

import android.content.Context;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.InitializationException;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RequiresApi(21)
public interface v {

    public interface a {
        @NonNull
        v a(@NonNull Context context, @Nullable Object obj, @NonNull Set<String> set) throws InitializationException;
    }

    @Nullable
    SurfaceConfig a(@NonNull String str, int i10, @NonNull Size size);

    boolean b(@NonNull String str, @Nullable List<SurfaceConfig> list);

    @NonNull
    Map<o2<?>, Size> c(@NonNull String str, @NonNull List<a> list, @NonNull List<o2<?>> list2);
}

package androidx.camera.extensions.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.impl.d2;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
public interface m {
    @NonNull
    List<Pair<Integer, Size[]>> a();

    @NonNull
    List<Pair<Integer, Size[]>> b();

    @Nullable
    d2 c(@NonNull Context context);

    @Nullable
    Range<Long> d(@Nullable Size size);

    boolean e(@NonNull String str, @NonNull Map<String, CameraCharacteristics> map);

    @NonNull
    Size[] f();

    void g(@NonNull CameraInfo cameraInfo);
}

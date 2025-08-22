package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.y0;
import java.util.List;

@RequiresApi(21)
public interface p {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a  reason: collision with root package name */
    public static final y0 f4708a = y0.a(new Object());

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    y0 a() {
        return f4708a;
    }

    @NonNull
    List<CameraInfo> b(@NonNull List<CameraInfo> list);
}

package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.j0;
import e3.a;
import java.util.List;

@RequiresApi(21)
interface d2 {
    @Nullable
    SessionConfig c();

    void close();

    void d(@NonNull List<j0> list);

    void e();

    @NonNull
    a<Void> f(boolean z10);

    @NonNull
    List<j0> g();

    void h(@Nullable SessionConfig sessionConfig);

    @NonNull
    a<Void> i(@NonNull SessionConfig sessionConfig, @NonNull CameraDevice cameraDevice, @NonNull w3 w3Var);
}

package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraInfo;
import java.util.Map;

@RequiresApi(21)
public interface d2 {

    public interface a {
        void a(int i10);

        void b(int i10);

        void c(int i10);

        void d(int i10, long j10);

        void e(int i10);

        void f(long j10, int i10, @NonNull Map<CaptureResult.Key, Object> map);
    }

    void a(@NonNull c2 c2Var);

    void b();

    @NonNull
    SessionConfig c(@NonNull CameraInfo cameraInfo, @NonNull x1 x1Var, @NonNull x1 x1Var2, @Nullable x1 x1Var3);

    void d(int i10);

    void e();

    void f();

    int g(@NonNull a aVar);

    void h(@NonNull Config config);

    int i(@NonNull a aVar);
}

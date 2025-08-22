package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
interface g {
    int a();

    @NonNull
    Map<CaptureRequest.Key<?>, Object> b();

    @NonNull
    List<e> c();
}

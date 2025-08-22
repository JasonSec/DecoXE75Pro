package androidx.camera.core.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraInfo;

@RequiresApi(21)
public interface t {

    /* renamed from: a  reason: collision with root package name */
    public static final t f4341a = new s();

    /* access modifiers changed from: private */
    static /* synthetic */ CameraConfig c(CameraInfo cameraInfo, Context context) {
        return null;
    }

    @Nullable
    CameraConfig a(@NonNull CameraInfo cameraInfo, @NonNull Context context);
}

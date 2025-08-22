package androidx.camera.core.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.Set;

@RequiresApi(21)
public interface w {

    public interface a {
        @NonNull
        w a(@NonNull Context context, @NonNull h0 h0Var, @Nullable CameraSelector cameraSelector) throws InitializationException;
    }

    @Nullable
    Object a();

    @NonNull
    CameraInternal b(@NonNull String str) throws CameraUnavailableException;

    @NonNull
    Set<String> c();
}

package androidx.camera.core.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.InitializationException;

@RequiresApi(21)
public interface UseCaseConfigFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final UseCaseConfigFactory f4178a = new a();

    public enum CaptureType {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE
    }

    class a implements UseCaseConfigFactory {
        a() {
        }

        @Nullable
        public Config a(@NonNull CaptureType captureType, int i10) {
            return null;
        }
    }

    public interface b {
        @NonNull
        UseCaseConfigFactory a(@NonNull Context context) throws InitializationException;
    }

    @Nullable
    Config a(@NonNull CaptureType captureType, int i10);
}

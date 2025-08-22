package androidx.camera.core;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.d;
import com.google.auto.value.AutoValue;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface SurfaceOutput {

    @AutoValue
    public static abstract class Event {

        /* renamed from: a  reason: collision with root package name */
        public static final int f3770a = 0;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface EventCode {
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static Event c(int i10, @NonNull SurfaceOutput surfaceOutput) {
            return new j(i10, surfaceOutput);
        }

        public abstract int a();

        @NonNull
        public abstract SurfaceOutput b();
    }

    public enum GlTransformOptions {
        USE_SURFACE_TEXTURE_TRANSFORM,
        APPLY_CROP_ROTATE_AND_MIRRORING
    }

    @NonNull
    Size a();

    void b(@NonNull float[] fArr, @NonNull float[] fArr2);

    int c();

    void close();

    @NonNull
    Surface d(@NonNull Executor executor, @NonNull d<Event> dVar);

    int e();

    int getFormat();
}

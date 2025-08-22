package androidx.camera.view.video;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.view.video.a;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
@ExperimentalVideo
public abstract class d {

    @AutoValue.Builder
    public static abstract class a {
        a() {
        }

        @NonNull
        public abstract d a();

        @NonNull
        public abstract a b(@Nullable Location location);
    }

    d() {
    }

    @NonNull
    public static a a() {
        return new a.b();
    }

    @Nullable
    public abstract Location b();
}

package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.view.Surface;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(29)
final class e {
    private e() {
    }

    @NonNull
    static ImageWriter a(@NonNull Surface surface, @IntRange(from = 1) int i10, int i11) {
        return ImageWriter.newInstance(surface, i10, i11);
    }
}

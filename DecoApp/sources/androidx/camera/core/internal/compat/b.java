package androidx.camera.core.internal.compat;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(23)
final class b {
    private b() {
    }

    static void a(ImageWriter imageWriter) {
        imageWriter.close();
    }

    @NonNull
    static Image b(@NonNull ImageWriter imageWriter) {
        return imageWriter.dequeueInputImage();
    }

    @NonNull
    static ImageWriter c(@NonNull Surface surface, @IntRange(from = 1) int i10) {
        return ImageWriter.newInstance(surface, i10);
    }

    static void d(@NonNull ImageWriter imageWriter, @NonNull Image image) {
        imageWriter.queueInputImage(image);
    }
}

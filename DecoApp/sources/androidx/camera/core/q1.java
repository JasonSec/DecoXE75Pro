package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

@RequiresApi(21)
public interface q1 extends AutoCloseable {

    public interface a {
        @NonNull
        ByteBuffer f();

        int g();

        int h();
    }

    @SuppressLint({"ArrayReturn"})
    @NonNull
    a[] U1();

    void V0(@Nullable Rect rect);

    void close();

    @NonNull
    m1 e3();

    int getFormat();

    int getHeight();

    int getWidth();

    @NonNull
    Rect t2();

    @ExperimentalGetImage
    @Nullable
    Image v3();
}

package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(26)
final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4567a = "ImageWriterCompatApi26";

    /* renamed from: b  reason: collision with root package name */
    private static Method f4568b;

    static {
        Class<ImageWriter> cls = ImageWriter.class;
        try {
            Class cls2 = Integer.TYPE;
            f4568b = cls.getMethod("newInstance", new Class[]{Surface.class, cls2, cls2});
        } catch (NoSuchMethodException e10) {
            Log.i(f4567a, "Unable to initialize via reflection.", e10);
        }
    }

    private c() {
    }

    @NonNull
    static ImageWriter a(@NonNull Surface surface, @IntRange(from = 1) int i10, int i11) {
        Throwable th2 = null;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return (ImageWriter) r.l(f4568b.invoke((Object) null, new Object[]{surface, Integer.valueOf(i10), Integer.valueOf(i11)}));
            } catch (IllegalAccessException | InvocationTargetException e10) {
                th2 = e10;
            }
        }
        throw new RuntimeException("Unable to invoke newInstance(Surface, int, int) via reflection.", th2);
    }
}

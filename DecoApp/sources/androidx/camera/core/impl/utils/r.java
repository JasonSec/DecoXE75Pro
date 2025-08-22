package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.os.j;

@RequiresApi(21)
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private static volatile Handler f4534a;

    private r() {
    }

    @NonNull
    public static Handler a() {
        if (f4534a != null) {
            return f4534a;
        }
        synchronized (r.class) {
            if (f4534a == null) {
                f4534a = j.a(Looper.getMainLooper());
            }
        }
        return f4534a;
    }
}

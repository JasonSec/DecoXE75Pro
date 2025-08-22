package androidx.camera.core.impl.utils;

import android.os.Looper;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;

@RequiresApi(21)
public final class t {
    private t() {
    }

    public static void a() {
        r.o(c(), "In application's main thread");
    }

    public static void b() {
        r.o(d(), "Not in application's main thread");
    }

    public static boolean c() {
        return !d();
    }

    public static boolean d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}

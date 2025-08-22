package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi(21)
final class f {

    /* renamed from: a  reason: collision with root package name */
    private static volatile ScheduledExecutorService f4431a;

    private f() {
    }

    static ScheduledExecutorService a() {
        if (f4431a != null) {
            return f4431a;
        }
        synchronized (f.class) {
            if (f4431a == null) {
                f4431a = new c(new Handler(Looper.getMainLooper()));
            }
        }
        return f4431a;
    }
}

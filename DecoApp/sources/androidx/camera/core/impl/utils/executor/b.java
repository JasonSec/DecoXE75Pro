package androidx.camera.core.impl.utils.executor;

import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;

@RequiresApi(21)
final class b implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f4409a;

    b() {
    }

    static Executor a() {
        if (f4409a != null) {
            return f4409a;
        }
        synchronized (b.class) {
            if (f4409a == null) {
                f4409a = new b();
            }
        }
        return f4409a;
    }

    public void execute(Runnable runnable) {
        runnable.run();
    }
}

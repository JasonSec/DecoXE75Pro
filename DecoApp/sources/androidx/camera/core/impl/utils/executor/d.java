package androidx.camera.core.impl.utils.executor;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@RequiresApi(21)
final class d implements Executor {

    /* renamed from: b  reason: collision with root package name */
    private static volatile Executor f4422b;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f4423a = Executors.newSingleThreadExecutor(new a());

    class a implements ThreadFactory {

        /* renamed from: b  reason: collision with root package name */
        private static final String f4424b = "CameraX-camerax_high_priority";

        a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName(f4424b);
            return thread;
        }
    }

    d() {
    }

    static Executor a() {
        if (f4422b != null) {
            return f4422b;
        }
        synchronized (d.class) {
            if (f4422b == null) {
                f4422b = new d();
            }
        }
        return f4422b;
    }

    public void execute(@NonNull Runnable runnable) {
        this.f4423a.execute(runnable);
    }
}

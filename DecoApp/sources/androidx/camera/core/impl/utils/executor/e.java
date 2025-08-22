package androidx.camera.core.impl.utils.executor;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@RequiresApi(21)
final class e implements Executor {

    /* renamed from: b  reason: collision with root package name */
    private static volatile Executor f4426b;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f4427a = Executors.newFixedThreadPool(2, new a());

    class a implements ThreadFactory {

        /* renamed from: c  reason: collision with root package name */
        private static final String f4428c = "CameraX-camerax_io_%d";

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f4429a = new AtomicInteger(0);

        a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, f4428c, new Object[]{Integer.valueOf(this.f4429a.getAndIncrement())}));
            return thread;
        }
    }

    e() {
    }

    static Executor a() {
        if (f4426b != null) {
            return f4426b;
        }
        synchronized (e.class) {
            if (f4426b == null) {
                f4426b = new e();
            }
        }
        return f4426b;
    }

    public void execute(@NonNull Runnable runnable) {
        this.f4427a.execute(runnable);
    }
}

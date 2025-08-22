package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi(21)
public final class a {
    private a() {
    }

    @NonNull
    public static Executor a() {
        return b.a();
    }

    @NonNull
    public static Executor b() {
        return d.a();
    }

    @NonNull
    public static Executor c() {
        return e.a();
    }

    public static boolean d(@NonNull Executor executor) {
        return executor instanceof SequentialExecutor;
    }

    @NonNull
    public static ScheduledExecutorService e() {
        return f.a();
    }

    @NonNull
    public static ScheduledExecutorService f() {
        return c.b();
    }

    @NonNull
    public static ScheduledExecutorService g(@NonNull Handler handler) {
        return new c(handler);
    }

    @NonNull
    public static Executor h(@NonNull Executor executor) {
        return new SequentialExecutor(executor);
    }
}

package androidx.arch.core.executor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class c extends d {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2298a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f2299b = Executors.newFixedThreadPool(4, new a());
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private volatile Handler f2300c;

    class a implements ThreadFactory {

        /* renamed from: c  reason: collision with root package name */
        private static final String f2301c = "arch_disk_io_%d";

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f2302a = new AtomicInteger(0);

        a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(f2301c, new Object[]{Integer.valueOf(this.f2302a.getAndIncrement())}));
            return thread;
        }
    }

    private static Handler e(@NonNull Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Handler.createAsync(looper);
        }
        Class<Handler> cls = Handler.class;
        try {
            return cls.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{looper, null, Boolean.TRUE});
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    public void a(Runnable runnable) {
        this.f2299b.execute(runnable);
    }

    public boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void d(Runnable runnable) {
        if (this.f2300c == null) {
            synchronized (this.f2298a) {
                if (this.f2300c == null) {
                    this.f2300c = e(Looper.getMainLooper());
                }
            }
        }
        this.f2300c.post(runnable);
    }
}

package cd;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class a implements Executor {

    /* renamed from: b  reason: collision with root package name */
    private static Executor f53697b;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f53698a = Executors.newCachedThreadPool();

    public static Executor a() {
        if (f53697b == null) {
            synchronized (a.class) {
                if (f53697b == null) {
                    f53697b = new a();
                }
            }
        }
        return f53697b;
    }

    public void execute(Runnable runnable) {
        this.f53698a.execute(runnable);
    }
}

package cd;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class b implements Executor {

    /* renamed from: b  reason: collision with root package name */
    private static Executor f53699b;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f53700a = Executors.newFixedThreadPool(2);

    public static Executor a() {
        if (f53699b == null) {
            synchronized (b.class) {
                if (f53699b == null) {
                    f53699b = new b();
                }
            }
        }
        return f53699b;
    }

    public void execute(Runnable runnable) {
        this.f53700a.execute(runnable);
    }
}

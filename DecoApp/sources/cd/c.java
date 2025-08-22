package cd;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

public class c implements Executor {

    /* renamed from: b  reason: collision with root package name */
    private static Executor f53701b;

    /* renamed from: a  reason: collision with root package name */
    private final Handler f53702a = new Handler(Looper.getMainLooper());

    public static Executor a() {
        if (f53701b == null) {
            synchronized (c.class) {
                if (f53701b == null) {
                    f53701b = new c();
                }
            }
        }
        return f53701b;
    }

    public void execute(Runnable runnable) {
        this.f53702a.post(runnable);
    }
}

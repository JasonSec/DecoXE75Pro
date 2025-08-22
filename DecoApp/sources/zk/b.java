package zk;

import android.os.Looper;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static Thread f87556a;

    private b() {
    }

    public static void a() {
        if (!b()) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
    }

    public static boolean b() {
        if (f87556a == null) {
            f87556a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == f87556a;
    }
}

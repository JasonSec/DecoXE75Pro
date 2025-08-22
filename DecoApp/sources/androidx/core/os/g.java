package androidx.core.os;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.util.r;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

public final class g {

    private static class a implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f9173a;

        a(@NonNull Handler handler) {
            this.f9173a = (Handler) r.l(handler);
        }

        public void execute(@NonNull Runnable runnable) {
            if (!this.f9173a.post((Runnable) r.l(runnable))) {
                throw new RejectedExecutionException(this.f9173a + " is shutting down");
            }
        }
    }

    private g() {
    }

    @NonNull
    public static Executor a(@NonNull Handler handler) {
        return new a(handler);
    }
}

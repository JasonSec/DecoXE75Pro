package i;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import e3.a;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {
    private b() {
    }

    @NonNull
    public static <T> a<T> b(@NonNull Executor executor, @NonNull Callable<T> callable) {
        r.l(executor);
        r.l(callable);
        androidx.concurrent.futures.b a10 = androidx.concurrent.futures.b.a();
        executor.execute(new a(a10, callable));
        return a10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(androidx.concurrent.futures.b bVar, Callable callable) {
        if (!bVar.isCancelled()) {
            try {
                bVar.set(callable.call());
            } catch (Throwable th2) {
                bVar.setException(th2);
            }
        }
    }
}

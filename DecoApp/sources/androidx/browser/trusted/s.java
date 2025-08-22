package androidx.browser.trusted;

import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

public interface s {
    @BinderThread
    @Nullable
    p a();

    @WorkerThread
    void b(@Nullable p pVar);
}

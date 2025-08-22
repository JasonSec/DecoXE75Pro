package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.q1;
import java.util.concurrent.Executor;

@RequiresApi(21)
public interface f1 {

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface a {
        void a(@NonNull f1 f1Var);
    }

    @Nullable
    q1 b();

    @Nullable
    Surface c();

    void close();

    int d();

    void e();

    int f();

    void g(@NonNull a aVar, @NonNull Executor executor);

    int getHeight();

    int getWidth();

    @Nullable
    q1 h();
}

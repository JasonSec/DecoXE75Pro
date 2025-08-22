package androidx.camera.core;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface p1 {

    public interface a {
        @NonNull
        @AnyThread
        List<q1> a();

        @AnyThread
        int b();
    }

    public interface b {
        @AnyThread
        @Nullable
        q1 a();
    }

    @NonNull
    b a(@NonNull a aVar);
}

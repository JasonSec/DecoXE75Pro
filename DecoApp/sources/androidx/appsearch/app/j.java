package androidx.appsearch.app;

import androidx.annotation.NonNull;
import e3.a;
import java.io.Closeable;

public interface j extends Closeable {
    @NonNull
    s E(@NonNull String str, @NonNull SearchSpec searchSpec);

    void close();

    @NonNull
    d k();

    @NonNull
    a<Void> q0(@NonNull o oVar);
}

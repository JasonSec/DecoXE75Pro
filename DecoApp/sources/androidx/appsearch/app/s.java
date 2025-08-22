package androidx.appsearch.app;

import androidx.annotation.NonNull;
import e3.a;
import java.io.Closeable;
import java.util.List;

public interface s extends Closeable {
    void close();

    @NonNull
    a<List<q>> g0();
}

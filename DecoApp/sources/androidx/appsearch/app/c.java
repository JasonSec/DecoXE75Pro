package androidx.appsearch.app;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import e3.a;
import java.io.Closeable;
import java.util.Set;

public interface c extends Closeable {
    @NonNull
    s E(@NonNull String str, @NonNull SearchSpec searchSpec);

    @NonNull
    a<a<String, Void>> O2(@NonNull n nVar);

    @NonNull
    a<v> W0();

    @NonNull
    a<a<String, g>> X0(@NonNull h hVar);

    @NonNull
    a<Void> Y0();

    void close();

    @NonNull
    a<Void> f2(@NonNull p pVar);

    @SuppressLint({"KotlinPropertyAccess"})
    @NonNull
    a<i> getSchema();

    @NonNull
    a<u> j1(@NonNull t tVar);

    @NonNull
    d k();

    @NonNull
    a<Set<String>> m2();

    @NonNull
    a<a<String, Void>> n1(@NonNull m mVar);

    @NonNull
    a<Void> p1(@NonNull String str, @NonNull SearchSpec searchSpec);
}

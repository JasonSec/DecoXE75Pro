package androidx.appsearch.localstorage;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.localstorage.stats.CallStats;
import androidx.appsearch.localstorage.stats.InitializeStats;
import androidx.appsearch.localstorage.stats.RemoveStats;
import androidx.appsearch.localstorage.stats.SearchStats;
import androidx.appsearch.localstorage.stats.a;
import androidx.appsearch.localstorage.stats.b;
import androidx.appsearch.localstorage.stats.d;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface c {
    void a(@NonNull b bVar);

    void b(@NonNull RemoveStats removeStats);

    void c(@NonNull SearchStats searchStats);

    void d(@NonNull InitializeStats initializeStats);

    void e(@NonNull d dVar);

    void f(@NonNull a aVar);

    void g(@NonNull CallStats callStats);
}

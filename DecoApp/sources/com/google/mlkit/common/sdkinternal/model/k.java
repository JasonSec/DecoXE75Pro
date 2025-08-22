package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.b;
import com.google.mlkit.common.model.d;
import java.util.Set;

@KeepForSdk
public interface k<RemoteT extends d> {
    @NonNull
    @KeepForSdk
    Task<Void> a(@NonNull RemoteT remotet, @NonNull b bVar);

    @NonNull
    @KeepForSdk
    Task<Set<RemoteT>> b();

    @NonNull
    @KeepForSdk
    Task<Void> c(@NonNull RemoteT remotet);

    @NonNull
    @KeepForSdk
    Task<Boolean> d(@NonNull RemoteT remotet);
}

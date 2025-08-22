package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.inject.Provider;
import java.util.concurrent.Executor;

@KeepForSdk
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Provider f26369a;

    public e(@NonNull Provider provider) {
        this.f26369a = provider;
    }

    @NonNull
    @KeepForSdk
    public Executor a(@Nullable Executor executor) {
        return executor != null ? executor : (Executor) this.f26369a.get();
    }
}

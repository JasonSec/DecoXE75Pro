package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.i;

@KeepForSdk
public abstract class g<T, S extends i> extends m {
    public g() {
    }

    @KeepForSdk
    protected g(@NonNull p pVar) {
        super(pVar);
    }

    @WorkerThread
    @NonNull
    @KeepForSdk
    public abstract T j(@NonNull S s10) throws MlKitException;
}

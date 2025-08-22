package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.MlKitException;
import java.io.File;

@KeepForSdk
public interface h {
    @KeepForSdk
    @Nullable
    File a(@NonNull File file) throws MlKitException;

    @NonNull
    @KeepForSdk
    File b() throws MlKitException;
}

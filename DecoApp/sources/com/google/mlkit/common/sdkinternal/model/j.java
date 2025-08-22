package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.MlKitException;
import java.nio.MappedByteBuffer;

@KeepForSdk
public interface j {
    @NonNull
    @KeepForSdk
    MappedByteBuffer a(@NonNull String str) throws MlKitException;
}

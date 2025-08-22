package com.google.mlkit.vision.text.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.mlkit.common.sdkinternal.j;
import java.util.concurrent.atomic.AtomicReference;

@KeepForSdk
public final class c {
    private c() {
    }

    @KeepForSdk
    public static boolean a(@NonNull AtomicReference<Boolean> atomicReference, @NonNull String str) {
        if (atomicReference.get() != null) {
            return atomicReference.get().booleanValue();
        }
        boolean z10 = DynamiteModule.getLocalVersion(j.c().b(), str) > 0;
        atomicReference.set(Boolean.valueOf(z10));
        return z10;
    }
}

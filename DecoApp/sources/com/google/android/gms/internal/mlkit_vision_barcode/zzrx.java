package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.annotation.Nullable;

public final class zzrx {
    @Nullable
    private static zzrx zza;

    private zzrx() {
    }

    public static synchronized zzrx zza() {
        zzrx zzrx;
        synchronized (zzrx.class) {
            if (zza == null) {
                zza = new zzrx();
            }
            zzrx = zza;
        }
        return zzrx;
    }
}

package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.Nullable;

public final class zzrp {
    @Nullable
    private static zzrp zza;

    private zzrp() {
    }

    public static synchronized zzrp zza() {
        zzrp zzrp;
        synchronized (zzrp.class) {
            if (zza == null) {
                zza = new zzrp();
            }
            zzrp = zza;
        }
        return zzrp;
    }
}

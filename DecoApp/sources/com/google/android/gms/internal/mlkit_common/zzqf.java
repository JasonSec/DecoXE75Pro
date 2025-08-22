package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.Nullable;

public final class zzqf {
    @Nullable
    private static zzqf zza;

    private zzqf() {
    }

    public static synchronized zzqf zza() {
        zzqf zzqf;
        synchronized (zzqf.class) {
            if (zza == null) {
                zza = new zzqf();
            }
            zzqf = zza;
        }
        return zzqf;
    }

    public static void zzb() {
        zzqe.zza();
    }
}

package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.Nullable;

public final class zzqc {
    @Nullable
    private static zzqb zza;

    public static synchronized zzpr zza(zzpl zzpl) {
        zzpr zzpr;
        synchronized (zzqc.class) {
            if (zza == null) {
                zza = new zzqb((zzqa) null);
            }
            zzpr = (zzpr) zza.get(zzpl);
        }
        return zzpr;
    }

    public static synchronized zzpr zzb(String str) {
        zzpr zza2;
        synchronized (zzqc.class) {
            zza2 = zza(zzpl.zzd("common").zzd());
        }
        return zza2;
    }
}

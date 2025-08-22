package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.Nullable;

public final class zzro {
    @Nullable
    private static zzrn zza;

    public static synchronized zzrd zza(zzqv zzqv) {
        zzrd zzrd;
        synchronized (zzro.class) {
            if (zza == null) {
                zza = new zzrn((zzrm) null);
            }
            zzrd = (zzrd) zza.get(zzqv);
        }
        return zzrd;
    }

    public static synchronized zzrd zzb(String str) {
        zzrd zza2;
        synchronized (zzro.class) {
            zza2 = zza(zzqv.zzd(str).zzd());
        }
        return zza2;
    }
}

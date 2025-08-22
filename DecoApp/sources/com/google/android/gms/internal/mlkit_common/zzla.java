package com.google.android.gms.internal.mlkit_common;

public enum zzla implements zzbm {
    UNKNOWN(0),
    TRANSLATE(1);
    
    private final int zzd;

    private zzla(int i10) {
        this.zzd = i10;
    }

    public static zzla zzb(int i10) {
        for (zzla zzla : values()) {
            if (zzla.zzd == i10) {
                return zzla;
            }
        }
        return UNKNOWN;
    }

    public final int zza() {
        return this.zzd;
    }
}

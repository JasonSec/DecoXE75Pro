package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

final class zzff implements zzfm {
    private final zzfm[] zza;

    zzff(zzfm... zzfmArr) {
        this.zza = zzfmArr;
    }

    public final zzfl zzb(Class cls) {
        zzfm[] zzfmArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            zzfm zzfm = zzfmArr[i10];
            if (zzfm.zzc(cls)) {
                return zzfm.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public final boolean zzc(Class cls) {
        zzfm[] zzfmArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzfmArr[i10].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

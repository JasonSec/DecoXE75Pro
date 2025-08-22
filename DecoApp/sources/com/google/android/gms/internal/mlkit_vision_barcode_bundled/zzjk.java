package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzjk extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzjk zza;
    private int zzd;
    private zzel zze = zzed.zzO();
    private zzjm zzf;
    private zzhv zzg;

    static {
        zzjk zzjk = new zzjk();
        zza = zzjk;
        zzed.zzU(zzjk.class, zzjk);
    }

    private zzjk() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", zzjw.class, "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzjk();
        } else {
            if (i11 == 4) {
                return new zzjj((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

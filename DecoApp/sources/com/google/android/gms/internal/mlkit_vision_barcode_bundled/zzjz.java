package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzjz extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzjz zza;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzjz zzjz = new zzjz();
        zza = zzjz;
        zzed.zzU(zzjz.class, zzjz);
    }

    private zzjz() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဌ\u0001", new Object[]{"zzd", "zze", "zzf", zzjx.zza});
        } else if (i11 == 3) {
            return new zzjz();
        } else {
            if (i11 == 4) {
                return new zzjy((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzje extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzje zza;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        zzje zzje = new zzje();
        zza = zzje;
        zzed.zzU(zzje.class, zzje);
    }

    private zzje() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", zzjc.zza, "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzje();
        } else {
            if (i11 == 4) {
                return new zzjd((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

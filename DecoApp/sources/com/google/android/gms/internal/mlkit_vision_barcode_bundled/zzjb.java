package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzjb extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzjb zza;
    private int zzd;
    private int zze = -1;
    private boolean zzf;
    private int zzg;
    private zzdb zzh = zzdb.zzb;

    static {
        zzjb zzjb = new zzjb();
        zza = zzjb;
        zzed.zzU(zzjb.class, zzjb);
    }

    private zzjb() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ည\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", zzja.zza, "zzh"});
        } else if (i11 == 3) {
            return new zzjb();
        } else {
            if (i11 == 4) {
                return new zziz((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

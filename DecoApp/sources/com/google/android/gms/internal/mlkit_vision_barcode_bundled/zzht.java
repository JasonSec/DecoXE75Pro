package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzht extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzht zza;
    private int zzd;
    private int zze;
    private zzjw zzf;
    private zzji zzg;
    private zzjk zzh;

    static {
        zzht zzht = new zzht();
        zza = zzht;
        zzed.zzU(zzht.class, zzht);
    }

    private zzht() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzd", "zze", zzir.zza, "zzf", "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzht();
        } else {
            if (i11 == 4) {
                return new zzhs((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

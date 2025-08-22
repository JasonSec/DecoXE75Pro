package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzhz extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzhz zza;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        zzhz zzhz = new zzhz();
        zza = zzhz;
        zzed.zzU(zzhz.class, zzhz);
    }

    private zzhz() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzhz();
        } else {
            if (i11 == 4) {
                return new zzhy((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

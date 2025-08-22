package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzic extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzic zza;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        zzic zzic = new zzic();
        zza = zzic;
        zzed.zzU(zzic.class, zzic);
    }

    private zzic() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", zzib.zza, "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzic();
        } else {
            if (i11 == 4) {
                return new zzia((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

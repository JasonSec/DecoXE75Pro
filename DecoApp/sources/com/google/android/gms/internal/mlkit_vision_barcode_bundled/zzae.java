package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzae extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzae zza;
    private int zzd;
    private int zze = 4369;
    private String zzf = "";

    static {
        zzae zzae = new zzae();
        zza = zzae;
        zzed.zzU(zzae.class, zzae);
    }

    private zzae() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zzr.zza, "zzf"});
        } else if (i11 == 3) {
            return new zzae();
        } else {
            if (i11 == 4) {
                return new zzad((zzac) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

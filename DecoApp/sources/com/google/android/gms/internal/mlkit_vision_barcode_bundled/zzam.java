package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzam extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzam zza;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        zzam zzam = new zzam();
        zza = zzam;
        zzed.zzU(zzam.class, zzam);
    }

    private zzam() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzam();
        } else {
            if (i11 == 4) {
                return new zzal((zzak) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

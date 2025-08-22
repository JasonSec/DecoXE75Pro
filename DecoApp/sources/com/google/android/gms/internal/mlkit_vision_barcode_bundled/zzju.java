package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzju extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzju zza;
    private int zzd;
    private String zze = "";

    static {
        zzju zzju = new zzju();
        zza = zzju;
        zzed.zzU(zzju.class, zzju);
    }

    private zzju() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        } else if (i11 == 3) {
            return new zzju();
        } else {
            if (i11 == 4) {
                return new zzjt((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

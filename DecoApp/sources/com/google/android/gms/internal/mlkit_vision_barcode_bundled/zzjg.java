package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzjg extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzjg zza;
    private int zzd;
    private int zze;

    static {
        zzjg zzjg = new zzjg();
        zza = zzjg;
        zzed.zzU(zzjg.class, zzjg);
    }

    private zzjg() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        } else if (i11 == 3) {
            return new zzjg();
        } else {
            if (i11 == 4) {
                return new zzjf((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzji extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzji zza;
    private int zzd;
    private String zze = "";
    private zzjo zzf;

    static {
        zzji zzji = new zzji();
        zza = zzji;
        zzed.zzU(zzji.class, zzji);
    }

    private zzji() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzji();
        } else {
            if (i11 == 4) {
                return new zzjh((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

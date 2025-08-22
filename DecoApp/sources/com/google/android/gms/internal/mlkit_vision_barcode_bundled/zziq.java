package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zziq extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zziq zza;
    private int zzd;
    private int zze;
    private zzel zzf = zzed.zzO();
    private int zzg = -1;
    private zzij zzh;
    private String zzi = "";
    private int zzj;
    private int zzk;
    private zzej zzl = zzed.zzN();

    static {
        zziq zziq = new zziq();
        zza = zziq;
        zzed.zzU(zziq.class, zziq);
    }

    private zziq() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဌ\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006ဌ\u0004\u0007ဌ\u0005\b'", new Object[]{"zzd", "zze", zzim.zza, "zzf", zzil.class, "zzg", "zzh", "zzi", "zzj", zzio.zza, "zzk", zzip.zza, "zzl"});
        } else if (i11 == 3) {
            return new zziq();
        } else {
            if (i11 == 4) {
                return new zzin((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

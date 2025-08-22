package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zziw extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zziw zza;
    private int zzd;
    private boolean zze;
    private int zzf;
    private boolean zzg = true;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private String zzl = "";
    private String zzm = "";

    static {
        zziw zziw = new zziw();
        zza = zziw;
        zzed.zzU(zziw.class, zziw);
    }

    private zziw() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzeh zzeh = zzix.zza;
            return zzed.zzR(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဌ\u0001\u0003ဇ\u0002\u0004ဌ\u0003\u0005ဌ\u0004\u0006ဌ\u0005\u0007ဌ\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzd", "zze", "zzf", zziy.zza, "zzg", "zzh", zziu.zza, "zzi", zzeh, "zzj", zzeh, "zzk", zzeh, "zzl", "zzm"});
        } else if (i11 == 3) {
            return new zziw();
        } else {
            if (i11 == 4) {
                return new zziv((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzjm extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzjm zza;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        zzjm zzjm = new zzjm();
        zza = zzjm;
        zzed.zzU(zzjm.class, zzjm);
    }

    private zzjm() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzjm();
        } else {
            if (i11 == 4) {
                return new zzjl((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzil extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzil zza;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        zzil zzil = new zzil();
        zza = zzil;
        zzed.zzU(zzil.class, zzil);
    }

    private zzil() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", zzim.zza, "zzf"});
        } else if (i11 == 3) {
            return new zzil();
        } else {
            if (i11 == 4) {
                return new zzik((zzhr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

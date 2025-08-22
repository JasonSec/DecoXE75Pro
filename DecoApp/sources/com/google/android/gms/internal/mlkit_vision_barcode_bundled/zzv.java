package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzv extends zzed implements zzfp {
    public static final zzeb zza;
    /* access modifiers changed from: private */
    public static final zzv zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private zzkc zzh;
    private byte zzi = 2;

    static {
        zzv zzv = new zzv();
        zzd = zzv;
        zzed.zzU(zzv.class, zzv);
        zza = zzed.zzH(zzkc.zzf(), zzv, zzv, (zzeg) null, 13258261, zzho.MESSAGE, zzv.class);
    }

    private zzv() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzed.zzR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzv();
        } else {
            if (i11 == 4) {
                return new zzu((zzt) null);
            }
            if (i11 == 5) {
                return zzd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzi = b10;
            return null;
        }
    }
}

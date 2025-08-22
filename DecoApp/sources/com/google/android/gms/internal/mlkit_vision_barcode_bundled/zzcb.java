package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.List;

public final class zzcb extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzcb zza;
    private int zzd;
    private int zze;
    private zzel zzf = zzed.zzO();
    private zzf zzg;
    private byte zzh = 2;

    static {
        zzcb zzcb = new zzcb();
        zza = zzcb;
        zzed.zzU(zzcb.class, zzcb);
    }

    private zzcb() {
    }

    public final List zzb() {
        return this.zzf;
    }

    public final int zzc() {
        int zza2 = zzca.zza(this.zze);
        if (zza2 == 0) {
            return 1;
        }
        return zza2;
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001ဌ\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", zzbz.zza, "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzcb();
        } else {
            if (i11 == 4) {
                return new zzbx((zzbw) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzh = b10;
            return null;
        }
    }
}

package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzf extends zzed implements zzfp {
    public static final zzeb zza;
    /* access modifiers changed from: private */
    public static final zzf zzd;
    private int zze;
    private String zzf = "";
    private zzel zzg = zzed.zzO();
    private zzel zzh = zzed.zzO();
    private zzel zzi = zzed.zzO();
    private zzkc zzj;
    private zzf zzk;
    private zzy zzl;
    private byte zzm = 2;

    static {
        zzf zzf2 = new zzf();
        zzd = zzf2;
        zzed.zzU(zzf.class, zzf2);
        zza = zzed.zzH(zzkc.zzf(), zzf2, zzf2, (zzeg) null, 12208774, zzho.MESSAGE, zzf.class);
    }

    private zzf() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzm);
        }
        byte b10 = 1;
        if (i11 == 2) {
            Class<zzj> cls = zzj.class;
            return zzed.zzR(zzd, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zze", "zzg", cls, "zzi", cls, "zzh", zzm.class, "zzj", "zzf", "zzk", "zzl"});
        } else if (i11 == 3) {
            return new zzf();
        } else {
            if (i11 == 4) {
                return new zze((zzd) null);
            }
            if (i11 == 5) {
                return zzd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzm = b10;
            return null;
        }
    }
}

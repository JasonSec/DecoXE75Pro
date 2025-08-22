package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzp extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final zzp zza;
    private int zzd;
    private zzej zze = zzed.zzN();
    private zzei zzf = zzed.zzL();
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";
    private zzkc zzj;
    private byte zzk = 2;

    static {
        zzp zzp = new zzp();
        zza = zzp;
        zzed.zzU(zzp.class, zzp);
    }

    private zzp() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzk);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        } else if (i11 == 3) {
            return new zzp();
        } else {
            if (i11 == 4) {
                return new zzo((zzn) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzk = b10;
            return null;
        }
    }
}

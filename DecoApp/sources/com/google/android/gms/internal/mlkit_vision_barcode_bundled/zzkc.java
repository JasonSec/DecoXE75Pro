package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzkc extends zzdz implements zzfp {
    /* access modifiers changed from: private */
    public static final zzkc zzd;
    private byte zze = 2;

    static {
        zzkc zzkc = new zzkc();
        zzd = zzkc;
        zzed.zzU(zzkc.class, zzkc);
    }

    private zzkc() {
    }

    public static zzkc zzf() {
        return zzd;
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i11 == 2) {
            return zzed.zzR(zzd, "\u0003\u0000", (Object[]) null);
        }
        if (i11 == 3) {
            return new zzkc();
        }
        if (i11 == 4) {
            return new zzkb((zzka) null);
        }
        if (i11 == 5) {
            return zzd;
        }
        this.zze = obj == null ? (byte) 0 : 1;
        return null;
    }
}

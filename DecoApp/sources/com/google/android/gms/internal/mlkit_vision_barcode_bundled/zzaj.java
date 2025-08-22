package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public final class zzaj extends zzed implements zzfp {
    public static final zzeb zza;
    private static final zzek zzd = new zzag();
    /* access modifiers changed from: private */
    public static final zzaj zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private zzej zzi = zzed.zzN();
    private String zzj = "";
    private String zzk = "";
    private zzy zzl;
    private zzkc zzm;
    private byte zzn = 2;

    static {
        zzaj zzaj = new zzaj();
        zze = zzaj;
        zzed.zzU(zzaj.class, zzaj);
        zza = zzed.zzH(zzkc.zzf(), zzaj, zzaj, (zzeg) null, 308676116, zzho.MESSAGE, zzaj.class);
    }

    private zzaj() {
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzn);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzed.zzR(zze, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003\u001e\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzf", "zzg", "zzh", "zzi", zzai.zza, "zzj", "zzk", "zzm", "zzl"});
        } else if (i11 == 3) {
            return new zzaj();
        } else {
            if (i11 == 4) {
                return new zzah((zzaf) null);
            }
            if (i11 == 5) {
                return zze;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzn = b10;
            return null;
        }
    }
}

package com.google.photos.vision.barhopper;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfp;

public final class q extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final q zza;
    private int zzd;
    private String zze = "";
    private int zzf;
    private String zzg = "";
    private boolean zzh;
    private byte zzi = 2;

    static {
        q qVar = new q();
        zza = qVar;
        zzed.zzU(q.class, qVar);
    }

    private q() {
    }

    public static q b() {
        return zza;
    }

    public final int c() {
        int a10 = p.a(this.zzf);
        if (a10 == 0) {
            return 1;
        }
        return a10;
    }

    public final String zzc() {
        return this.zzg;
    }

    public final String zzd() {
        return this.zze;
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ဌ\u0001\u0003ဈ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", o.f26820a, "zzg", "zzh"});
        } else if (i11 == 3) {
            return new q();
        } else {
            if (i11 == 4) {
                return new m((b) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzi = b10;
            return null;
        }
    }
}

package com.google.photos.vision.barhopper;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfp;

public final class g extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final g zza;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        g gVar = new g();
        zza = gVar;
        zzed.zzU(g.class, gVar);
    }

    private g() {
    }

    public static f c() {
        return (f) zza.zzF();
    }

    static /* synthetic */ void e(g gVar, int i10) {
        gVar.zzd |= 1;
        gVar.zze = i10;
    }

    static /* synthetic */ void f(g gVar, int i10) {
        gVar.zzd |= 2;
        gVar.zzf = i10;
    }

    public final int a() {
        return this.zze;
    }

    public final int b() {
        return this.zzf;
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new g();
        } else {
            if (i11 == 4) {
                return new f((b) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzg = b10;
            return null;
        }
    }
}

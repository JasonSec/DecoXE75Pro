package com.google.photos.vision.barhopper;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdo;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfp;
import java.util.List;

public final class a extends zzed<a, z> implements zzfp {
    /* access modifiers changed from: private */
    public static final a zza;
    private int zzd;
    private zzel zze = zzed.zzO();
    private int zzf;
    private String zzg = "";
    private zzdb zzh = zzdb.zzb;
    private byte zzi = 2;

    static {
        a aVar = new a();
        zza = aVar;
        zzed.zzU(a.class, aVar);
    }

    private a() {
    }

    public static a b(byte[] bArr, zzdo zzdo) throws zzeo {
        return (a) zzed.zzK(zza, bArr, zzdo);
    }

    @NonNull
    public final List c() {
        return this.zze;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public final Object zzg(int i10, @NonNull Object obj, @NonNull Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᔌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", s.class, "zzf", j.f26817a, "zzg", "zzh"});
        } else if (i11 == 3) {
            return new a();
        } else {
            if (i11 == 4) {
                return new z((b) null);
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

package com.google.barhopper.deeplearning;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzei;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfp;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzht;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthType;

public final class j extends zzed implements zzfp {
    /* access modifiers changed from: private */
    public static final j zza;
    private int zzd;
    private String zze = "";
    private zzdb zzf = zzdb.zzb;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private g zzj;
    private zzei zzk = zzed.zzL();
    private int zzl = 1;
    private zzht zzm;
    private int zzn = BandwidthType.BANDWIDTH320;
    private int zzo = 4;
    private int zzp = 2;

    static {
        j jVar = new j();
        zza = jVar;
        zzed.zzU(j.class, jVar);
    }

    private j() {
    }

    public static i a() {
        return (i) zza.zzF();
    }

    static /* synthetic */ void c(j jVar, g gVar) {
        gVar.getClass();
        jVar.zzj = gVar;
        jVar.zzd |= 32;
    }

    static /* synthetic */ void d(j jVar, zzdb zzdb) {
        zzdb.getClass();
        jVar.zzd |= 2;
        jVar.zzf = zzdb;
    }

    /* access modifiers changed from: protected */
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzed.zzR(zza, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\u0007\u0013\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        } else if (i11 == 3) {
            return new j();
        } else {
            if (i11 == 4) {
                return new i((h) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}

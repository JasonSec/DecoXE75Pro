package com.google.android.gms.internal.mlkit_common;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.model.d;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.o;

public final class zzqd {
    private static final GmsLogger zza = new GmsLogger("RemoteModelUtils", "");

    @WorkerThread
    public static zzlm zza(d dVar, o oVar, zzpt zzpt) {
        ModelType zzb = zzpt.zzb();
        String b10 = dVar.b();
        zzls zzls = new zzls();
        zzln zzln = new zzln();
        zzln.zzc(dVar.d());
        zzln.zzd(zzlp.CLOUD);
        zzln.zza(zzag.zzb(b10));
        int ordinal = zzb.ordinal();
        zzln.zzb(ordinal != 2 ? ordinal != 4 ? ordinal != 5 ? zzlo.TYPE_UNKNOWN : zzlo.BASE_DIGITAL_INK : zzlo.CUSTOM : zzlo.BASE_TRANSLATE);
        zzls.zzb(zzln.zzg());
        zzlv zzc = zzls.zzc();
        zzlj zzlj = new zzlj();
        zzlj.zzd(zzpt.zzc());
        zzlj.zzc(zzpt.zzd());
        zzlj.zzb(Long.valueOf((long) zzpt.zza()));
        zzlj.zzf(zzc);
        if (zzpt.zzg()) {
            long j10 = oVar.j(dVar);
            if (j10 == 0) {
                zza.w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                long k10 = oVar.k(dVar);
                if (k10 == 0) {
                    k10 = SystemClock.elapsedRealtime();
                    oVar.p(dVar, k10);
                }
                zzlj.zzg(Long.valueOf(k10 - j10));
            }
        }
        if (zzpt.zzf()) {
            long j11 = oVar.j(dVar);
            if (j11 == 0) {
                zza.w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                zzlj.zze(Long.valueOf(SystemClock.elapsedRealtime() - j11));
            }
        }
        return zzlj.zzi();
    }
}

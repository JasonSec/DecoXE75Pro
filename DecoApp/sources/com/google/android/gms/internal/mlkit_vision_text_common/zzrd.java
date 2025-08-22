package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.core.os.e;
import androidx.core.os.m;
import com.google.android.gms.common.internal.LibraryVersion;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.c;
import com.google.mlkit.common.sdkinternal.h;
import com.google.mlkit.common.sdkinternal.n;
import com.google.mlkit.common.sdkinternal.o;
import com.google.mlkit.vision.text.internal.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public final class zzrd {
    @Nullable
    private static zzbn zza;
    private static final zzbp zzb = zzbp.zzc("optional-module-barcode", n.f26464c);
    private final String zzc;
    private final String zzd;
    private final zzqt zze;
    private final o zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzrd(Context context, o oVar, zzqt zzqt, String str) {
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = oVar;
        this.zze = zzqt;
        zzrp.zza();
        this.zzi = str;
        this.zzg = h.b().c(new zzqx(this));
        h b10 = h.b();
        oVar.getClass();
        this.zzh = b10.c(new zzqy(oVar));
        zzbp zzbp = zzb;
        this.zzj = zzbp.containsKey(str) ? DynamiteModule.getRemoteVersion(context, (String) zzbp.get(str)) : -1;
    }

    @VisibleForTesting
    static long zza(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    @NonNull
    private static synchronized zzbn zzi() {
        synchronized (zzrd.class) {
            zzbn zzbn = zza;
            if (zzbn != null) {
                return zzbn;
            }
            m a10 = e.a(Resources.getSystem().getConfiguration());
            zzbk zzbk = new zzbk();
            for (int i10 = 0; i10 < a10.l(); i10++) {
                zzbk.zza(c.b(a10.d(i10)));
            }
            zzbn zzb2 = zzbk.zzb();
            zza = zzb2;
            return zzb2;
        }
    }

    @WorkerThread
    private final String zzj() {
        return this.zzg.isSuccessful() ? (String) this.zzg.getResult() : LibraryVersion.getInstance().getVersion(this.zzi);
    }

    @WorkerThread
    private final boolean zzk(zzmw zzmw, long j10, long j11) {
        return this.zzk.get(zzmw) == null || j10 - ((Long) this.zzk.get(zzmw)).longValue() > TimeUnit.SECONDS.toMillis(30);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ String zzb() throws Exception {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzqs zzqs, zzmw zzmw, String str) {
        zzqs.zzb(zzmw);
        String zzd2 = zzqs.zzd();
        zzps zzps = new zzps();
        zzps.zzb(this.zzc);
        zzps.zzc(this.zzd);
        zzps.zzh(zzi());
        zzps.zzg(Boolean.TRUE);
        zzps.zzl(zzd2);
        zzps.zzj(str);
        zzps.zzi(this.zzh.isSuccessful() ? (String) this.zzh.getResult() : this.zzf.i());
        zzps.zzd(10);
        zzps.zzk(Integer.valueOf(this.zzj));
        zzqs.zzc(zzps);
        this.zze.zza(zzqs);
    }

    public final void zzd(zzqs zzqs, zzmw zzmw) {
        zze(zzqs, zzmw, zzj());
    }

    public final void zze(zzqs zzqs, zzmw zzmw, String str) {
        h.g().execute(new zzqz(this, zzqs, zzmw, str));
    }

    @WorkerThread
    public final void zzf(zzrc zzrc, zzmw zzmw) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zzk(zzmw, elapsedRealtime, 30)) {
            this.zzk.put(zzmw, Long.valueOf(elapsedRealtime));
            zze(zzrc.zza(), zzmw, zzj());
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzg(zzmw zzmw, t tVar) {
        zzbs zzbs = (zzbs) this.zzl.get(zzmw);
        if (zzbs != null) {
            for (Object next : zzbs.zzo()) {
                ArrayList<Long> arrayList = new ArrayList<>(zzbs.zzc(next));
                Collections.sort(arrayList);
                zzlz zzlz = new zzlz();
                long j10 = 0;
                for (Long longValue : arrayList) {
                    j10 += longValue.longValue();
                }
                zzlz.zza(Long.valueOf(j10 / ((long) arrayList.size())));
                zzlz.zzc(Long.valueOf(zza(arrayList, 100.0d)));
                zzlz.zzf(Long.valueOf(zza(arrayList, 75.0d)));
                zzlz.zzd(Long.valueOf(zza(arrayList, 50.0d)));
                zzlz.zzb(Long.valueOf(zza(arrayList, 25.0d)));
                zzlz.zze(Long.valueOf(zza(arrayList, 0.0d)));
                zze(tVar.a(next, arrayList.size(), zzlz.zzg()), zzmw, zzj());
            }
            this.zzl.remove(zzmw);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzh(zzmw zzmw, Object obj, long j10, t tVar) {
        if (!this.zzl.containsKey(zzmw)) {
            this.zzl.put(zzmw, zzar.zzp());
        }
        ((zzbs) this.zzl.get(zzmw)).zzm(obj, Long.valueOf(j10));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zzk(zzmw, elapsedRealtime, 30)) {
            this.zzk.put(zzmw, Long.valueOf(elapsedRealtime));
            h.g().execute(new zzrb(this, zzmw, tVar));
        }
    }
}

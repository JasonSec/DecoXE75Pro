package com.google.android.gms.internal.mlkit_vision_barcode;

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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public final class zzrl {
    @Nullable
    private static zzcd zza;
    private static final zzcf zzb = zzcf.zzc("optional-module-barcode", n.f26464c);
    private final String zzc;
    private final String zzd;
    private final zzrb zze;
    private final o zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzrl(Context context, o oVar, zzrb zzrb, String str) {
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = oVar;
        this.zze = zzrb;
        zzrx.zza();
        this.zzi = str;
        this.zzg = h.b().c(new zzrf(this));
        h b10 = h.b();
        oVar.getClass();
        this.zzh = b10.c(new zzrg(oVar));
        zzcf zzcf = zzb;
        this.zzj = zzcf.containsKey(str) ? DynamiteModule.getRemoteVersion(context, (String) zzcf.get(str)) : -1;
    }

    @VisibleForTesting
    static long zza(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    @NonNull
    private static synchronized zzcd zzi() {
        synchronized (zzrl.class) {
            zzcd zzcd = zza;
            if (zzcd != null) {
                return zzcd;
            }
            m a10 = e.a(Resources.getSystem().getConfiguration());
            zzca zzca = new zzca();
            for (int i10 = 0; i10 < a10.l(); i10++) {
                zzca.zzd(c.b(a10.d(i10)));
            }
            zzcd zzf2 = zzca.zzf();
            zza = zzf2;
            return zzf2;
        }
    }

    @WorkerThread
    private final String zzj() {
        return this.zzg.isSuccessful() ? (String) this.zzg.getResult() : LibraryVersion.getInstance().getVersion(this.zzi);
    }

    @WorkerThread
    private final boolean zzk(zzne zzne, long j10, long j11) {
        return this.zzk.get(zzne) == null || j10 - ((Long) this.zzk.get(zzne)).longValue() > TimeUnit.SECONDS.toMillis(30);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ String zzb() throws Exception {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzra zzra, zzne zzne, String str) {
        zzra.zzb(zzne);
        String zzd2 = zzra.zzd();
        zzpx zzpx = new zzpx();
        zzpx.zzb(this.zzc);
        zzpx.zzc(this.zzd);
        zzpx.zzh(zzi());
        zzpx.zzg(Boolean.TRUE);
        zzpx.zzl(zzd2);
        zzpx.zzj(str);
        zzpx.zzi(this.zzh.isSuccessful() ? (String) this.zzh.getResult() : this.zzf.i());
        zzpx.zzd(10);
        zzpx.zzk(Integer.valueOf(this.zzj));
        zzra.zzc(zzpx);
        this.zze.zza(zzra);
    }

    public final void zzd(zzra zzra, zzne zzne) {
        zze(zzra, zzne, zzj());
    }

    public final void zze(zzra zzra, zzne zzne, String str) {
        h.g().execute(new zzrh(this, zzra, zzne, str));
    }

    @WorkerThread
    public final void zzf(zzrk zzrk, zzne zzne) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zzk(zzne, elapsedRealtime, 30)) {
            this.zzk.put(zzne, Long.valueOf(elapsedRealtime));
            zze(zzrk.zza(), zzne, zzj());
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzg(zzne zzne, com.google.mlkit.vision.barcode.internal.h hVar) {
        zzci zzci = (zzci) this.zzl.get(zzne);
        if (zzci != null) {
            for (Object next : zzci.zzo()) {
                ArrayList<Long> arrayList = new ArrayList<>(zzci.zzc(next));
                Collections.sort(arrayList);
                zzmh zzmh = new zzmh();
                long j10 = 0;
                for (Long longValue : arrayList) {
                    j10 += longValue.longValue();
                }
                zzmh.zza(Long.valueOf(j10 / ((long) arrayList.size())));
                zzmh.zzc(Long.valueOf(zza(arrayList, 100.0d)));
                zzmh.zzf(Long.valueOf(zza(arrayList, 75.0d)));
                zzmh.zzd(Long.valueOf(zza(arrayList, 50.0d)));
                zzmh.zzb(Long.valueOf(zza(arrayList, 25.0d)));
                zzmh.zze(Long.valueOf(zza(arrayList, 0.0d)));
                zze(hVar.a(next, arrayList.size(), zzmh.zzg()), zzne, zzj());
            }
            this.zzl.remove(zzne);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzh(zzne zzne, Object obj, long j10, com.google.mlkit.vision.barcode.internal.h hVar) {
        if (!this.zzl.containsKey(zzne)) {
            this.zzl.put(zzne, zzbh.zzp());
        }
        ((zzci) this.zzl.get(zzne)).zzm(obj, Long.valueOf(j10));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zzk(zzne, elapsedRealtime, 30)) {
            this.zzk.put(zzne, Long.valueOf(elapsedRealtime));
            h.g().execute(new zzrj(this, zzne, hVar));
        }
    }
}

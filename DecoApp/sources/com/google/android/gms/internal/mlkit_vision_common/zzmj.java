package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public final class zzmj {
    @Nullable
    private static zzp zza;
    private static final zzr zzb = zzr.zzc("optional-module-barcode", n.f26464c);
    private final String zzc;
    private final String zzd;
    private final zzmc zze;
    private final o zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzmj(Context context, o oVar, zzmc zzmc, String str) {
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = oVar;
        this.zze = zzmc;
        zzmw.zza();
        this.zzi = str;
        this.zzg = h.b().c(new zzmg(this));
        h b10 = h.b();
        oVar.getClass();
        this.zzh = b10.c(new zzmh(oVar));
        zzr zzr = zzb;
        this.zzj = zzr.containsKey(str) ? DynamiteModule.getRemoteVersion(context, (String) zzr.get(str)) : -1;
    }

    @NonNull
    private static synchronized zzp zzd() {
        synchronized (zzmj.class) {
            zzp zzp = zza;
            if (zzp != null) {
                return zzp;
            }
            m a10 = e.a(Resources.getSystem().getConfiguration());
            zzm zzm = new zzm();
            for (int i10 = 0; i10 < a10.l(); i10++) {
                zzm.zzb(c.b(a10.d(i10)));
            }
            zzp zzc2 = zzm.zzc();
            zza = zzc2;
            return zzc2;
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ String zza() throws Exception {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(zzmb zzmb, zziv zziv, String str) {
        zzmb.zza(zziv);
        String zzc2 = zzmb.zzc();
        zzky zzky = new zzky();
        zzky.zzb(this.zzc);
        zzky.zzc(this.zzd);
        zzky.zzh(zzd());
        zzky.zzg(Boolean.TRUE);
        zzky.zzl(zzc2);
        zzky.zzj(str);
        zzky.zzi(this.zzh.isSuccessful() ? (String) this.zzh.getResult() : this.zzf.i());
        zzky.zzd(10);
        zzky.zzk(Integer.valueOf(this.zzj));
        zzmb.zzb(zzky);
        this.zze.zza(zzmb);
    }

    @WorkerThread
    public final void zzc(zzmt zzmt, zziv zziv) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzk.get(zziv) == null || elapsedRealtime - ((Long) this.zzk.get(zziv)).longValue() > TimeUnit.SECONDS.toMillis(30)) {
            this.zzk.put(zziv, Long.valueOf(elapsedRealtime));
            int i10 = zzmt.zza;
            int i11 = zzmt.zzb;
            int i12 = zzmt.zzc;
            int i13 = zzmt.zzd;
            int i14 = zzmt.zze;
            long j10 = zzmt.zzf;
            int i15 = zzmt.zzg;
            zzin zzin = new zzin();
            zzin.zzd(i10 != -1 ? i10 != 35 ? i10 != 842094169 ? i10 != 16 ? i10 != 17 ? zzii.UNKNOWN_FORMAT : zzii.NV21 : zzii.NV16 : zzii.YV12 : zzii.YUV_420_888 : zzii.BITMAP);
            zzin.zzf(i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? zzio.ANDROID_MEDIA_IMAGE : zzio.FILEPATH : zzio.BYTEBUFFER : zzio.BYTEARRAY : zzio.BITMAP);
            zzin.zzc(Integer.valueOf(i12));
            zzin.zze(Integer.valueOf(i13));
            zzin.zzg(Integer.valueOf(i14));
            zzin.zzb(Long.valueOf(j10));
            zzin.zzh(Integer.valueOf(i15));
            zziq zzj2 = zzin.zzj();
            zziw zziw = new zziw();
            zziw.zzd(zzj2);
            h.g().execute(new zzmi(this, zzmk.zze(zziw), zziv, this.zzg.isSuccessful() ? (String) this.zzg.getResult() : LibraryVersion.getInstance().getVersion(this.zzi)));
        }
    }
}

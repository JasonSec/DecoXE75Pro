package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.os.e;
import androidx.core.os.m;
import com.google.android.gms.common.internal.LibraryVersion;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.d;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.c;
import com.google.mlkit.common.sdkinternal.h;
import com.google.mlkit.common.sdkinternal.n;
import com.google.mlkit.common.sdkinternal.o;
import java.util.HashMap;
import java.util.Map;

public final class zzpr {
    @Nullable
    private static zzar zza;
    private static final zzau zzb = zzau.zzc("optional-module-barcode", n.f26464c);
    private final String zzc;
    private final String zzd;
    private final zzpj zze;
    private final o zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzpr(Context context, o oVar, zzpj zzpj, String str) {
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = oVar;
        this.zze = zzpj;
        zzqf.zza();
        this.zzi = str;
        this.zzg = h.b().c(new zzpn(this));
        h b10 = h.b();
        oVar.getClass();
        this.zzh = b10.c(new zzpo(oVar));
        zzau zzau = zzb;
        this.zzj = zzau.containsKey(str) ? DynamiteModule.getRemoteVersion(context, (String) zzau.get(str)) : -1;
    }

    @NonNull
    private static synchronized zzar zzh() {
        synchronized (zzpr.class) {
            zzar zzar = zza;
            if (zzar != null) {
                return zzar;
            }
            m a10 = e.a(Resources.getSystem().getConfiguration());
            zzao zzao = new zzao();
            for (int i10 = 0; i10 < a10.l(); i10++) {
                zzao.zzb(c.b(a10.d(i10)));
            }
            zzar zzc2 = zzao.zzc();
            zza = zzc2;
            return zzc2;
        }
    }

    private final zzod zzi(String str, String str2) {
        zzod zzod = new zzod();
        zzod.zzb(this.zzc);
        zzod.zzc(this.zzd);
        zzod.zzh(zzh());
        zzod.zzg(Boolean.TRUE);
        zzod.zzl(str);
        zzod.zzj(str2);
        zzod.zzi(this.zzh.isSuccessful() ? (String) this.zzh.getResult() : this.zzf.i());
        zzod.zzd(10);
        zzod.zzk(Integer.valueOf(this.zzj));
        return zzod;
    }

    @WorkerThread
    private final String zzj() {
        return this.zzg.isSuccessful() ? (String) this.zzg.getResult() : LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ String zza() throws Exception {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(zzpi zzpi, zzlf zzlf, String str) {
        zzpi.zza(zzlf);
        zzpi.zzc(zzi(zzpi.zzd(), str));
        this.zze.zza(zzpi);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzpi zzpi, zzpt zzpt, d dVar) {
        zzpi.zza(zzlf.MODEL_DOWNLOAD);
        zzpi.zzc(zzi(zzpt.zze(), zzj()));
        zzpi.zzb(zzqd.zza(dVar, this.zzf, zzpt));
        this.zze.zza(zzpi);
    }

    public final void zzd(zzpi zzpi, zzlf zzlf) {
        h.g().execute(new zzpp(this, zzpi, zzlf, zzj()));
    }

    public final void zze(zzpi zzpi, d dVar, boolean z10, int i10) {
        zzps zzh2 = zzpt.zzh();
        zzh2.zzf(false);
        zzh2.zzd(dVar.e());
        zzh2.zza(zzlk.FAILED);
        zzh2.zzb(zzle.DOWNLOAD_FAILED);
        zzh2.zzc(i10);
        zzg(zzpi, dVar, zzh2.zzh());
    }

    public final void zzf(zzpi zzpi, d dVar, zzle zzle, boolean z10, ModelType modelType, zzlk zzlk) {
        zzps zzh2 = zzpt.zzh();
        zzh2.zzf(z10);
        zzh2.zzd(modelType);
        zzh2.zzb(zzle);
        zzh2.zza(zzlk);
        zzg(zzpi, dVar, zzh2.zzh());
    }

    public final void zzg(zzpi zzpi, d dVar, zzpt zzpt) {
        h.g().execute(new zzpq(this, zzpi, zzpt, dVar));
    }
}

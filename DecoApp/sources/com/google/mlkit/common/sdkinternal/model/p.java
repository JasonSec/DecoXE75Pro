package com.google.mlkit.common.sdkinternal.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_common.zzle;
import com.google.android.gms.internal.mlkit_common.zzlk;
import com.google.android.gms.internal.mlkit_common.zzpi;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzps;
import com.google.android.gms.internal.mlkit_common.zzpt;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.d;

@WorkerThread
final class p extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private final long f26457a;

    /* renamed from: b  reason: collision with root package name */
    private final TaskCompletionSource f26458b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ f f26459c;

    /* synthetic */ p(f fVar, long j10, TaskCompletionSource taskCompletionSource, o oVar) {
        this.f26459c = fVar;
        this.f26457a = j10;
        this.f26458b = taskCompletionSource;
    }

    public final void onReceive(Context context, Intent intent) {
        long longExtra = intent.getLongExtra("extra_download_id", -1);
        if (longExtra == this.f26457a) {
            Integer e10 = this.f26459c.e();
            synchronized (this.f26459c) {
                try {
                    this.f26459c.f26428c.b().unregisterReceiver(this);
                } catch (IllegalArgumentException e11) {
                    f.f26424m.w("ModelDownloadManager", "Exception thrown while trying to unregister the broadcast receiver for the download", e11);
                }
                this.f26459c.f26426a.remove(this.f26457a);
                this.f26459c.f26427b.remove(this.f26457a);
            }
            if (e10 != null) {
                if (e10.intValue() == 16) {
                    zzpr t10 = this.f26459c.f26432g;
                    zzpi zzg = zzpu.zzg();
                    f fVar = this.f26459c;
                    d q10 = fVar.f26430e;
                    Long valueOf = Long.valueOf(longExtra);
                    t10.zze(zzg, q10, false, fVar.f(valueOf));
                    this.f26458b.setException(this.f26459c.x(valueOf));
                    return;
                } else if (e10.intValue() == 8) {
                    zzpr t11 = this.f26459c.f26432g;
                    zzpi zzg2 = zzpu.zzg();
                    d q11 = this.f26459c.f26430e;
                    zzps zzh = zzpt.zzh();
                    zzh.zzb(zzle.NO_ERROR);
                    zzh.zze(true);
                    zzh.zzd(this.f26459c.f26430e.e());
                    zzh.zza(zzlk.SUCCEEDED);
                    t11.zzg(zzg2, q11, zzh.zzh());
                    this.f26458b.setResult(null);
                    return;
                }
            }
            this.f26459c.f26432g.zze(zzpu.zzg(), this.f26459c.f26430e, false, 0);
            this.f26458b.setException(new MlKitException("Model downloading failed", 13));
        }
    }
}

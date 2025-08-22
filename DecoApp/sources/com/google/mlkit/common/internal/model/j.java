package com.google.mlkit.common.internal.model;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzke;
import com.google.android.gms.internal.mlkit_common.zzkv;
import com.google.android.gms.internal.mlkit_common.zzlf;
import com.google.android.gms.internal.mlkit_common.zzlg;
import com.google.android.gms.internal.mlkit_common.zzlo;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.a;
import com.google.mlkit.common.model.b;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.h;
import com.google.mlkit.common.sdkinternal.model.ModelValidator;
import com.google.mlkit.common.sdkinternal.model.d;
import com.google.mlkit.common.sdkinternal.model.e;
import com.google.mlkit.common.sdkinternal.model.f;
import com.google.mlkit.common.sdkinternal.model.g;
import com.google.mlkit.common.sdkinternal.model.k;
import java.util.Set;

public final class j implements k {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.mlkit.common.sdkinternal.j f26319a;

    /* renamed from: b  reason: collision with root package name */
    private final zzpr f26320b;

    public j(com.google.mlkit.common.sdkinternal.j jVar) {
        zzpr zzb = zzqc.zzb("common");
        this.f26319a = jVar;
        this.f26320b = zzb;
    }

    private final f i(a aVar) {
        g gVar = new g(this.f26319a, aVar, (ModelValidator) null, new d(this.f26319a), new d(this.f26319a, aVar.f()));
        com.google.mlkit.common.sdkinternal.j jVar = this.f26319a;
        return f.g(jVar, aVar, new d(jVar), gVar, (e) jVar.a(e.class));
    }

    public final /* bridge */ /* synthetic */ Task a(com.google.mlkit.common.model.d dVar, b bVar) {
        f i10 = i((a) dVar);
        i10.k(bVar);
        return Tasks.forResult(null).onSuccessTask(h.g(), new e(i10));
    }

    public final Task<Set<a>> b() {
        return Tasks.forException(new MlKitException("Custom Remote model does not support listing downloaded models", 12));
    }

    public final /* bridge */ /* synthetic */ Task c(com.google.mlkit.common.model.d dVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h.g().execute(new f(this, (a) dVar, taskCompletionSource));
        return taskCompletionSource.getTask().addOnCompleteListener(new g(this));
    }

    public final /* bridge */ /* synthetic */ Task d(com.google.mlkit.common.model.d dVar) {
        return h.b().c(new h(this, (a) dVar)).addOnCompleteListener(new i(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Boolean e(a aVar) throws Exception {
        return Boolean.valueOf(i(aVar).h());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void f(a aVar, TaskCompletionSource taskCompletionSource) {
        try {
            new d(this.f26319a).a(ModelType.CUSTOM, (String) Preconditions.checkNotNull(aVar.c()));
            taskCompletionSource.setResult(null);
        } catch (RuntimeException e10) {
            taskCompletionSource.setException(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e10));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void g(Task task) {
        boolean isSuccessful = task.isSuccessful();
        zzpr zzpr = this.f26320b;
        zzlg zzlg = new zzlg();
        zzke zzke = new zzke();
        zzke.zzb(zzlo.CUSTOM);
        zzke.zza(Boolean.valueOf(isSuccessful));
        zzlg.zze(zzke.zzc());
        zzpr.zzd(zzpu.zzf(zzlg), zzlf.REMOTE_MODEL_DELETE_ON_DEVICE);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void h(Task task) {
        boolean booleanValue = ((Boolean) task.getResult()).booleanValue();
        zzpr zzpr = this.f26320b;
        zzlg zzlg = new zzlg();
        zzkv zzkv = new zzkv();
        zzkv.zzb(zzlo.CUSTOM);
        zzkv.zza(Boolean.valueOf(booleanValue));
        zzlg.zzg(zzkv.zzc());
        zzpr.zzd(zzpu.zzf(zzlg), zzlf.REMOTE_MODEL_IS_DOWNLOADED);
    }
}

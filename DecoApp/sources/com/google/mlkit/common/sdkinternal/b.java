package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzla;
import com.google.android.gms.internal.mlkit_common.zzlb;
import com.google.android.gms.internal.mlkit_common.zzlf;
import com.google.android.gms.internal.mlkit_common.zzlg;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.mlkit.common.sdkinternal.a;
import java.io.Closeable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

@KeepForSdk
public class b implements Closeable {
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    public static final int f26349d = 1;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f26350a = new AtomicBoolean();

    /* renamed from: b  reason: collision with root package name */
    private final String f26351b;

    /* renamed from: c  reason: collision with root package name */
    private final a.C0276a f26352c;

    @KeepForSdk
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final a f26353a;

        public a(@NonNull a aVar) {
            this.f26353a = aVar;
        }

        @NonNull
        @KeepForSdk
        public b a(@NonNull Object obj, int i10, @NonNull Runnable runnable) {
            return new b(obj, i10, this.f26353a, runnable, zzqc.zzb("common"));
        }
    }

    b(Object obj, int i10, a aVar, Runnable runnable, zzpr zzpr) {
        this.f26351b = obj.toString();
        this.f26352c = aVar.b(obj, new u(this, i10, zzpr, runnable));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void a(int i10, zzpr zzpr, Runnable runnable) {
        if (!this.f26350a.get()) {
            Log.e("MlKitCloseGuard", String.format(Locale.ENGLISH, "%s has not been closed", new Object[]{this.f26351b}));
            zzlg zzlg = new zzlg();
            zzlb zzlb = new zzlb();
            zzlb.zzb(zzla.zzb(i10));
            zzlg.zzh(zzlb.zzc());
            zzpr.zzd(zzpu.zzf(zzlg), zzlf.HANDLE_LEAKED);
        }
        runnable.run();
    }

    public final void close() {
        this.f26350a.set(true);
        this.f26352c.a();
    }
}

package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zza;
import com.google.android.gms.internal.mlkit_common.zzbi;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

@KeepForSdk
public class h {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f26373b = new Object();
    @GuardedBy("lock")
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static h f26374c;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Handler f26375a;

    private h(Looper looper) {
        this.f26375a = new zza(looper);
    }

    @NonNull
    @KeepForSdk
    public static h b() {
        h hVar;
        synchronized (f26373b) {
            if (f26374c == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                f26374c = new h(handlerThread.getLooper());
            }
            hVar = f26374c;
        }
        return hVar;
    }

    @NonNull
    @KeepForSdk
    public static Executor g() {
        return zzh.INSTANCE;
    }

    @NonNull
    @KeepForSdk
    public Handler a() {
        return this.f26375a;
    }

    @NonNull
    @KeepForSdk
    public <ResultT> Task<ResultT> c(@NonNull Callable<ResultT> callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        d(new v(callable, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @KeepForSdk
    public void d(@NonNull Runnable runnable) {
        g().execute(runnable);
    }

    @KeepForSdk
    public void e(@NonNull Runnable runnable, long j10) {
        this.f26375a.postDelayed(runnable, j10);
    }

    @NonNull
    @KeepForSdk
    public <ResultT> Task<ResultT> f(@NonNull Callable<Task<ResultT>> callable) {
        return c(callable).continueWithTask(zzbi.zza(), w.f26507a);
    }
}

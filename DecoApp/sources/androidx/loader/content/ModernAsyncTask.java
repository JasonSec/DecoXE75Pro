package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import androidx.annotation.RestrictTo;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

abstract class ModernAsyncTask<Params, Progress, Result> {

    /* renamed from: f  reason: collision with root package name */
    private static final String f12095f = "AsyncTask";

    /* renamed from: g  reason: collision with root package name */
    private static final int f12096g = 5;

    /* renamed from: h  reason: collision with root package name */
    private static final int f12097h = 128;

    /* renamed from: i  reason: collision with root package name */
    private static final int f12098i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static final ThreadFactory f12099j;

    /* renamed from: k  reason: collision with root package name */
    private static final BlockingQueue<Runnable> f12100k;

    /* renamed from: l  reason: collision with root package name */
    public static final Executor f12101l;

    /* renamed from: m  reason: collision with root package name */
    private static final int f12102m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f12103n = 2;

    /* renamed from: o  reason: collision with root package name */
    private static f f12104o;

    /* renamed from: p  reason: collision with root package name */
    private static volatile Executor f12105p;

    /* renamed from: a  reason: collision with root package name */
    private final g<Params, Result> f12106a;

    /* renamed from: b  reason: collision with root package name */
    private final FutureTask<Result> f12107b;

    /* renamed from: c  reason: collision with root package name */
    private volatile Status f12108c = Status.PENDING;

    /* renamed from: d  reason: collision with root package name */
    final AtomicBoolean f12109d = new AtomicBoolean();

    /* renamed from: e  reason: collision with root package name */
    final AtomicBoolean f12110e = new AtomicBoolean();

    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    static class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f12111a = new AtomicInteger(1);

        a() {
        }

        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f12111a.getAndIncrement());
        }
    }

    class b extends g<Params, Result> {
        b() {
        }

        public Result call() throws Exception {
            ModernAsyncTask.this.f12110e.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = ModernAsyncTask.this.c(this.f12117a);
                Binder.flushPendingCommands();
                ModernAsyncTask.this.r(result);
                return result;
            } catch (Throwable th2) {
                ModernAsyncTask.this.r(result);
                throw th2;
            }
        }
    }

    class c extends FutureTask<Result> {
        c(Callable callable) {
            super(callable);
        }

        /* access modifiers changed from: protected */
        public void done() {
            try {
                ModernAsyncTask.this.s(get());
            } catch (InterruptedException e10) {
                Log.w(ModernAsyncTask.f12095f, e10);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (CancellationException unused) {
                ModernAsyncTask.this.s(null);
            } catch (Throwable th2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th2);
            }
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12114a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.loader.content.ModernAsyncTask$Status[] r0 = androidx.loader.content.ModernAsyncTask.Status.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f12114a = r0
                androidx.loader.content.ModernAsyncTask$Status r1 = androidx.loader.content.ModernAsyncTask.Status.RUNNING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f12114a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.loader.content.ModernAsyncTask$Status r1 = androidx.loader.content.ModernAsyncTask.Status.FINISHED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.ModernAsyncTask.d.<clinit>():void");
        }
    }

    private static class e<Data> {

        /* renamed from: a  reason: collision with root package name */
        final ModernAsyncTask f12115a;

        /* renamed from: b  reason: collision with root package name */
        final Data[] f12116b;

        e(ModernAsyncTask modernAsyncTask, Data... dataArr) {
            this.f12115a = modernAsyncTask;
            this.f12116b = dataArr;
        }
    }

    private static class f extends Handler {
        f() {
            super(Looper.getMainLooper());
        }

        public void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i10 = message.what;
            if (i10 == 1) {
                eVar.f12115a.g(eVar.f12116b[0]);
            } else if (i10 == 2) {
                eVar.f12115a.q(eVar.f12116b);
            }
        }
    }

    private static abstract class g<Params, Result> implements Callable<Result> {

        /* renamed from: a  reason: collision with root package name */
        Params[] f12117a;

        g() {
        }
    }

    static {
        a aVar = new a();
        f12099j = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f12100k = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
        f12101l = threadPoolExecutor;
        f12105p = threadPoolExecutor;
    }

    ModernAsyncTask() {
        b bVar = new b();
        this.f12106a = bVar;
        this.f12107b = new c(bVar);
    }

    public static void e(Runnable runnable) {
        f12105p.execute(runnable);
    }

    private static Handler j() {
        f fVar;
        synchronized (ModernAsyncTask.class) {
            if (f12104o == null) {
                f12104o = new f();
            }
            fVar = f12104o;
        }
        return fVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void u(Executor executor) {
        f12105p = executor;
    }

    public final boolean b(boolean z10) {
        this.f12109d.set(true);
        return this.f12107b.cancel(z10);
    }

    /* access modifiers changed from: protected */
    public abstract Result c(Params... paramsArr);

    public final ModernAsyncTask<Params, Progress, Result> d(Params... paramsArr) {
        return f(f12105p, paramsArr);
    }

    public final ModernAsyncTask<Params, Progress, Result> f(Executor executor, Params... paramsArr) {
        if (this.f12108c != Status.PENDING) {
            int i10 = d.f12114a[this.f12108c.ordinal()];
            if (i10 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            } else if (i10 != 2) {
                throw new IllegalStateException("We should never reach this state");
            } else {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        } else {
            this.f12108c = Status.RUNNING;
            p();
            this.f12106a.f12117a = paramsArr;
            executor.execute(this.f12107b);
            return this;
        }
    }

    /* access modifiers changed from: package-private */
    public void g(Result result) {
        if (l()) {
            n(result);
        } else {
            o(result);
        }
        this.f12108c = Status.FINISHED;
    }

    public final Result h() throws InterruptedException, ExecutionException {
        return this.f12107b.get();
    }

    public final Result i(long j10, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f12107b.get(j10, timeUnit);
    }

    public final Status k() {
        return this.f12108c;
    }

    public final boolean l() {
        return this.f12109d.get();
    }

    /* access modifiers changed from: protected */
    public void m() {
    }

    /* access modifiers changed from: protected */
    public void n(Result result) {
        m();
    }

    /* access modifiers changed from: protected */
    public void o(Result result) {
    }

    /* access modifiers changed from: protected */
    public void p() {
    }

    /* access modifiers changed from: protected */
    public void q(Progress... progressArr) {
    }

    /* access modifiers changed from: package-private */
    public Result r(Result result) {
        j().obtainMessage(1, new e(this, result)).sendToTarget();
        return result;
    }

    /* access modifiers changed from: package-private */
    public void s(Result result) {
        if (!this.f12110e.get()) {
            r(result);
        }
    }

    /* access modifiers changed from: protected */
    public final void t(Progress... progressArr) {
        if (!l()) {
            j().obtainMessage(2, new e(this, progressArr)).sendToTarget();
        }
    }
}

package com.alibaba.android.arouter.thread;

import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.utils.f;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class b extends ThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    private static final int f17310a;

    /* renamed from: b  reason: collision with root package name */
    private static final int f17311b;

    /* renamed from: c  reason: collision with root package name */
    private static final int f17312c;

    /* renamed from: d  reason: collision with root package name */
    private static final long f17313d = 30;

    /* renamed from: e  reason: collision with root package name */
    private static volatile b f17314e;

    class a implements RejectedExecutionHandler {
        a() {
        }

        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            com.alibaba.android.arouter.launcher.a.f17286e.error("ARouter::", "Task rejected, too many task!");
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f17310a = availableProcessors;
        int i10 = availableProcessors + 1;
        f17311b = i10;
        f17312c = i10;
    }

    private b(int i10, int i11, long j10, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i10, i11, j10, timeUnit, blockingQueue, threadFactory, new a());
    }

    public static b a() {
        if (f17314e == null) {
            synchronized (b.class) {
                if (f17314e == null) {
                    f17314e = new b(f17311b, f17312c, 30, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new c());
                }
            }
        }
        return f17314e;
    }

    /* access modifiers changed from: protected */
    public void afterExecute(Runnable runnable, Throwable th2) {
        super.afterExecute(runnable, th2);
        if (th2 == null && (runnable instanceof Future)) {
            try {
                ((Future) runnable).get();
            } catch (CancellationException e10) {
                th2 = e10;
            } catch (ExecutionException e11) {
                th2 = e11.getCause();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        if (th2 != null) {
            ILogger iLogger = com.alibaba.android.arouter.launcher.a.f17286e;
            iLogger.warning("ARouter::", "Running task appeared exception! Thread [" + Thread.currentThread().getName() + "], because [" + th2.getMessage() + "]\n" + f.a(th2.getStackTrace()));
        }
    }
}

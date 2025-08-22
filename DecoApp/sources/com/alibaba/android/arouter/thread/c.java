package com.alibaba.android.arouter.thread;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.template.ILogger;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class c implements ThreadFactory {

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicInteger f17315d = new AtomicInteger(1);

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f17316a = new AtomicInteger(1);

    /* renamed from: b  reason: collision with root package name */
    private final ThreadGroup f17317b;

    /* renamed from: c  reason: collision with root package name */
    private final String f17318c;

    class a implements Thread.UncaughtExceptionHandler {
        a() {
        }

        public void uncaughtException(Thread thread, Throwable th2) {
            ILogger iLogger = com.alibaba.android.arouter.launcher.a.f17286e;
            iLogger.info("ARouter::", "Running task appeared exception! Thread [" + thread.getName() + "], because [" + th2.getMessage() + "]");
        }
    }

    public c() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f17317b = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.f17318c = "ARouter task pool No." + f17315d.getAndIncrement() + ", thread No.";
    }

    public Thread newThread(@NonNull Runnable runnable) {
        String str = this.f17318c + this.f17316a.getAndIncrement();
        com.alibaba.android.arouter.launcher.a.f17286e.info("ARouter::", "Thread production, name is [" + str + "]");
        Thread thread = new Thread(this.f17317b, runnable, str, 0);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new a());
        return thread;
    }
}

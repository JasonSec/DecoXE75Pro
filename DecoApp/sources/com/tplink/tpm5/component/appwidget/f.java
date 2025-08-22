package com.tplink.tpm5.component.appwidget;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class f implements ThreadFactory {

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicInteger f60108d = new AtomicInteger(1);

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f60109a = new AtomicInteger(1);

    /* renamed from: b  reason: collision with root package name */
    private final String f60110b;

    /* renamed from: c  reason: collision with root package name */
    private final ThreadGroup f60111c;

    public f(String str) {
        this.f60110b = str + "-" + f60108d.getAndIncrement() + "-thread-";
        SecurityManager securityManager = System.getSecurityManager();
        this.f60111c = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
    }

    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.f60111c;
        Thread thread = new Thread(threadGroup, runnable, this.f60110b + this.f60109a.getAndIncrement(), 0);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }
}

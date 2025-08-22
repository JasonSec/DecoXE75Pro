package com.tplink.tpresourceupdate.packageinstall;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.codec.language.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/tpresourceupdate/packageinstall/a;", "Ljava/util/concurrent/ThreadFactory;", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "Ljava/util/concurrent/atomic/AtomicInteger;", "a", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadNumber", "", "b", "Ljava/lang/String;", "namePrefix", "Ljava/lang/ThreadGroup;", "c", "Ljava/lang/ThreadGroup;", "group", "name", "<init>", "(Ljava/lang/String;)V", "d", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class a implements ThreadFactory {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final C0526a f80054d = new C0526a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicInteger f80055e = new AtomicInteger(1);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f80056a = new AtomicInteger(1);
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f80057b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private ThreadGroup f80058c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/tpresourceupdate/packageinstall/a$a;", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "POOL_NUMBER", "Ljava/util/concurrent/atomic/AtomicInteger;", "a", "()Ljava/util/concurrent/atomic/AtomicInteger;", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: com.tplink.tpresourceupdate.packageinstall.a$a  reason: collision with other inner class name */
    public static final class C0526a {
        private C0526a() {
        }

        public /* synthetic */ C0526a(u uVar) {
            this();
        }

        @NotNull
        public final AtomicInteger a() {
            return a.f80055e;
        }
    }

    public a(@NotNull String str) {
        f0.p(str, "name");
        this.f80057b = str + l.f94698d + f80055e.getAndIncrement() + "-thread-";
        SecurityManager securityManager = System.getSecurityManager();
        this.f80058c = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
    }

    @NotNull
    public Thread newThread(@Nullable Runnable runnable) {
        ThreadGroup threadGroup = this.f80058c;
        Thread thread = new Thread(threadGroup, runnable, this.f80057b + this.f80056a.getAndIncrement(), 0);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }
}

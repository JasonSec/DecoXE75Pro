package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.codec.language.l;

public class DefaultThreadFactory implements ThreadFactory {
    private static final AtomicInteger poolId = new AtomicInteger();
    private final boolean daemon;
    private final AtomicInteger nextId;
    private final String prefix;
    private final int priority;
    protected final ThreadGroup threadGroup;

    public DefaultThreadFactory(Class<?> cls) {
        this(cls, false, 5);
    }

    public DefaultThreadFactory(Class<?> cls, int i10) {
        this(cls, false, i10);
    }

    public DefaultThreadFactory(Class<?> cls, boolean z10) {
        this(cls, z10, 5);
    }

    public DefaultThreadFactory(Class<?> cls, boolean z10, int i10) {
        this(toPoolName(cls), z10, i10);
    }

    public DefaultThreadFactory(String str) {
        this(str, false, 5);
    }

    public DefaultThreadFactory(String str, int i10) {
        this(str, false, i10);
    }

    public DefaultThreadFactory(String str, boolean z10) {
        this(str, z10, 5);
    }

    public DefaultThreadFactory(String str, boolean z10, int i10) {
        this(str, z10, i10, (ThreadGroup) null);
    }

    public DefaultThreadFactory(String str, boolean z10, int i10, ThreadGroup threadGroup2) {
        this.nextId = new AtomicInteger();
        ObjectUtil.checkNotNull(str, "poolName");
        if (i10 < 1 || i10 > 10) {
            throw new IllegalArgumentException("priority: " + i10 + " (expected: Thread.MIN_PRIORITY <= priority <= Thread.MAX_PRIORITY)");
        }
        this.prefix = str + l.f94698d + poolId.incrementAndGet() + l.f94698d;
        this.daemon = z10;
        this.priority = i10;
        this.threadGroup = threadGroup2;
    }

    public static String toPoolName(Class<?> cls) {
        ObjectUtil.checkNotNull(cls, "poolType");
        String simpleClassName = StringUtil.simpleClassName(cls);
        int length = simpleClassName.length();
        if (length == 0) {
            return "unknown";
        }
        if (length == 1) {
            return simpleClassName.toLowerCase(Locale.US);
        }
        if (!Character.isUpperCase(simpleClassName.charAt(0)) || !Character.isLowerCase(simpleClassName.charAt(1))) {
            return simpleClassName;
        }
        return Character.toLowerCase(simpleClassName.charAt(0)) + simpleClassName.substring(1);
    }

    public Thread newThread(Runnable runnable) {
        Runnable wrap = FastThreadLocalRunnable.wrap(runnable);
        Thread newThread = newThread(wrap, this.prefix + this.nextId.incrementAndGet());
        try {
            boolean isDaemon = newThread.isDaemon();
            boolean z10 = this.daemon;
            if (isDaemon != z10) {
                newThread.setDaemon(z10);
            }
            int priority2 = newThread.getPriority();
            int i10 = this.priority;
            if (priority2 != i10) {
                newThread.setPriority(i10);
            }
        } catch (Exception unused) {
        }
        return newThread;
    }

    /* access modifiers changed from: protected */
    public Thread newThread(Runnable runnable, String str) {
        return new FastThreadLocalThread(this.threadGroup, runnable, str);
    }
}

package kotlinx.coroutines;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f92963a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f92964b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f92965c;

    public /* synthetic */ a(int i10, String str, AtomicInteger atomicInteger) {
        this.f92963a = i10;
        this.f92964b = str;
        this.f92965c = atomicInteger;
    }

    public final Thread newThread(Runnable runnable) {
        return ThreadPoolDispatcherKt.m18newFixedThreadPoolContext$lambda1(this.f92963a, this.f92964b, this.f92965c, runnable);
    }
}

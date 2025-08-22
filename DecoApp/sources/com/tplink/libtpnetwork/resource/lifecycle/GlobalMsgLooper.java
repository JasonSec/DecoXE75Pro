package com.tplink.libtpnetwork.resource.lifecycle;

import androidx.core.app.NotificationCompat;
import com.tplink.libtpnetwork.resource.lifecycle.b;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fJ \u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\tR!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R'\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u001a8BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/libtpnetwork/resource/lifecycle/GlobalMsgLooper;", "", "Lcom/tplink/libtpnetwork/resource/lifecycle/b;", "worker", "h", "", "id", "", "f", "Lkotlin/d1;", "g", "Lcom/tplink/libtpnetwork/resource/lifecycle/a;", "msg", "j", "key", "Lcom/tplink/libtpnetwork/resource/lifecycle/b$a;", "strike", "i", "a", "b", "c", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lkotlin/p;", "d", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "triggerList", "Ljava/util/concurrent/ConcurrentHashMap;", "e", "()Ljava/util/concurrent/ConcurrentHashMap;", "workerPool", "Lcom/tplink/libtpnetwork/resource/lifecycle/b;", "blockNode", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class GlobalMsgLooper {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final GlobalMsgLooper f56976a = new GlobalMsgLooper();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final p f56977b = r.a(GlobalMsgLooper$triggerList$2.f56980a);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final p f56978c = r.a(GlobalMsgLooper$workerPool$2.f56981a);
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private static b f56979d;

    private GlobalMsgLooper() {
    }

    private final ConcurrentLinkedQueue<b> d() {
        return (ConcurrentLinkedQueue) f56977b.getValue();
    }

    private final ConcurrentHashMap<String, b.a> e() {
        return (ConcurrentHashMap) f56978c.getValue();
    }

    private final boolean f(String str) {
        b bVar = f56979d;
        if (bVar != null) {
            f0.m(bVar);
            if (f0.g(bVar.a(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0038, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void g() {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.concurrent.ConcurrentLinkedQueue r0 = r3.d()     // Catch:{ all -> 0x0039 }
            java.lang.Object r0 = r0.poll()     // Catch:{ all -> 0x0039 }
            com.tplink.libtpnetwork.resource.lifecycle.b r0 = (com.tplink.libtpnetwork.resource.lifecycle.b) r0     // Catch:{ all -> 0x0039 }
            f56979d = r0     // Catch:{ all -> 0x0039 }
            r1 = 0
            if (r0 == 0) goto L_0x0032
            boolean r2 = r0.b()     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x001d
            com.tplink.libtpnetwork.resource.lifecycle.GlobalMsgLooper r0 = f56976a     // Catch:{ all -> 0x0039 }
            r0.g()     // Catch:{ all -> 0x0039 }
            monitor-exit(r3)
            return
        L_0x001d:
            com.tplink.libtpnetwork.resource.lifecycle.b$a r2 = r0.d()     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x0032
            com.tplink.libtpnetwork.resource.lifecycle.a r0 = r0.c()     // Catch:{ all -> 0x0039 }
            r2.a(r0)     // Catch:{ all -> 0x0039 }
            com.tplink.libtpnetwork.resource.lifecycle.GlobalMsgLooper r0 = f56976a     // Catch:{ all -> 0x0039 }
            r0.g()     // Catch:{ all -> 0x0039 }
            kotlin.d1 r0 = kotlin.d1.f92397a     // Catch:{ all -> 0x0039 }
            r1 = r0
        L_0x0032:
            if (r1 != 0) goto L_0x0037
            r3.c()     // Catch:{ all -> 0x0039 }
        L_0x0037:
            monitor-exit(r3)
            return
        L_0x0039:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.resource.lifecycle.GlobalMsgLooper.g():void");
    }

    private final GlobalMsgLooper h(b bVar) {
        d().offer(bVar);
        if (f56979d == null) {
            g();
        }
        return this;
    }

    public final synchronized void a(@NotNull String str, @NotNull b.a aVar, @Nullable a aVar2) {
        f0.p(str, "id");
        f0.p(aVar, "strike");
        b bVar = new b();
        bVar.e(str);
        bVar.h(aVar);
        bVar.g(aVar2);
        h(bVar);
    }

    public final void b(@NotNull String str) {
        f0.p(str, "id");
        if (!d().isEmpty()) {
            Iterator<T> it2 = f56976a.d().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                b bVar = (b) it2.next();
                if (f0.g(bVar.a(), str)) {
                    bVar.f(true);
                    break;
                }
            }
        }
        if (f(str)) {
            g();
        }
    }

    public final void c() {
        f56979d = null;
        d().clear();
    }

    public final void i(@NotNull String str, @NotNull b.a aVar) {
        f0.p(str, "key");
        f0.p(aVar, "strike");
        e().put(str, aVar);
    }

    public final void j(@NotNull a aVar) {
        f0.p(aVar, NotificationCompat.f8188s0);
        b.a aVar2 = e().get(aVar.f());
        if (aVar2 != null) {
            f56976a.a(String.valueOf(System.currentTimeMillis()), aVar2, aVar);
        }
    }
}

package io.netty.resolver.dns;

import androidx.concurrent.futures.a;
import io.netty.channel.EventLoop;
import io.netty.util.concurrent.c;
import io.netty.util.internal.PlatformDependent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

abstract class Cache<E> {
    /* access modifiers changed from: private */
    public static final ScheduledFuture<?> CANCELLED = new ScheduledFuture<Object>() {
        public boolean cancel(boolean z10) {
            return false;
        }

        public int compareTo(Delayed delayed) {
            throw new UnsupportedOperationException();
        }

        public Object get() {
            throw new UnsupportedOperationException();
        }

        public Object get(long j10, TimeUnit timeUnit) {
            throw new UnsupportedOperationException();
        }

        public long getDelay(TimeUnit timeUnit) {
            return Long.MIN_VALUE;
        }

        public boolean isCancelled() {
            return true;
        }

        public boolean isDone() {
            return true;
        }
    };
    /* access modifiers changed from: private */
    public static final AtomicReferenceFieldUpdater<Entries, ScheduledFuture> FUTURE_UPDATER = AtomicReferenceFieldUpdater.newUpdater(Entries.class, ScheduledFuture.class, "expirationFuture");
    static final int MAX_SUPPORTED_TTL_SECS = ((int) TimeUnit.DAYS.toSeconds(730));
    /* access modifiers changed from: private */
    public final ConcurrentMap<String, Cache<E>.Entries> resolveCache = PlatformDependent.newConcurrentHashMap();

    private final class Entries extends AtomicReference<List<E>> implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        volatile ScheduledFuture<?> expirationFuture;
        private final String hostname;

        Entries(String str) {
            super(Collections.emptyList());
            this.hostname = str;
        }

        private void scheduleCacheExpirationIfNeeded(int i10, EventLoop eventLoop) {
            while (true) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) Cache.FUTURE_UPDATER.get(this);
                if (scheduledFuture == null || scheduledFuture.getDelay(TimeUnit.SECONDS) > ((long) i10)) {
                    c<?> schedule = eventLoop.schedule((Runnable) this, (long) i10, TimeUnit.SECONDS);
                    if (!a.a(Cache.FUTURE_UPDATER, this, scheduledFuture, schedule)) {
                        schedule.cancel(true);
                    } else if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void add(E e10, int i10, EventLoop eventLoop) {
            Object obj;
            if (!Cache.this.shouldReplaceAll(e10)) {
                while (true) {
                    List list = (List) get();
                    if (!list.isEmpty()) {
                        int i11 = 0;
                        if (!Cache.this.shouldReplaceAll(list.get(0))) {
                            ArrayList arrayList = new ArrayList(list.size() + 1);
                            while (true) {
                                obj = list.get(i11);
                                if (Cache.this.equals(e10, obj)) {
                                    arrayList.add(e10);
                                    while (true) {
                                        i11++;
                                        if (i11 >= list.size()) {
                                            break;
                                        }
                                        arrayList.add(list.get(i11));
                                    }
                                } else {
                                    arrayList.add(obj);
                                    i11++;
                                    if (i11 >= list.size()) {
                                        obj = null;
                                        break;
                                    }
                                }
                            }
                            if (obj == null) {
                                arrayList.add(e10);
                            }
                            Cache.this.sortEntries(this.hostname, arrayList);
                            if (compareAndSet(list, Collections.unmodifiableList(arrayList))) {
                                scheduleCacheExpirationIfNeeded(i10, eventLoop);
                                return;
                            }
                        } else if (compareAndSet(list, Collections.singletonList(e10))) {
                            scheduleCacheExpirationIfNeeded(i10, eventLoop);
                            return;
                        }
                    } else if (compareAndSet(list, Collections.singletonList(e10))) {
                        scheduleCacheExpirationIfNeeded(i10, eventLoop);
                        return;
                    }
                }
            } else {
                set(Collections.singletonList(e10));
                scheduleCacheExpirationIfNeeded(i10, eventLoop);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean clearAndCancel() {
            if (((List) getAndSet(Collections.emptyList())).isEmpty()) {
                return false;
            }
            ScheduledFuture scheduledFuture = (ScheduledFuture) Cache.FUTURE_UPDATER.getAndSet(this, Cache.CANCELLED);
            if (scheduledFuture == null) {
                return true;
            }
            scheduledFuture.cancel(false);
            return true;
        }

        public void run() {
            Cache.this.resolveCache.remove(this.hostname, this);
            clearAndCancel();
        }
    }

    Cache() {
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = new io.netty.resolver.dns.Cache.Entries(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cache(java.lang.String r3, E r4, int r5, io.netty.channel.EventLoop r6) {
        /*
            r2 = this;
            java.util.concurrent.ConcurrentMap<java.lang.String, io.netty.resolver.dns.Cache<E>$Entries> r0 = r2.resolveCache
            java.lang.Object r0 = r0.get(r3)
            io.netty.resolver.dns.Cache$Entries r0 = (io.netty.resolver.dns.Cache.Entries) r0
            if (r0 != 0) goto L_0x001a
            io.netty.resolver.dns.Cache$Entries r0 = new io.netty.resolver.dns.Cache$Entries
            r0.<init>(r3)
            java.util.concurrent.ConcurrentMap<java.lang.String, io.netty.resolver.dns.Cache<E>$Entries> r1 = r2.resolveCache
            java.lang.Object r3 = r1.putIfAbsent(r3, r0)
            io.netty.resolver.dns.Cache$Entries r3 = (io.netty.resolver.dns.Cache.Entries) r3
            if (r3 == 0) goto L_0x001a
            r0 = r3
        L_0x001a:
            r0.add(r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.Cache.cache(java.lang.String, java.lang.Object, int, io.netty.channel.EventLoop):void");
    }

    /* access modifiers changed from: package-private */
    public final void clear() {
        while (!this.resolveCache.isEmpty()) {
            Iterator<Map.Entry<String, Cache<E>.Entries>> it2 = this.resolveCache.entrySet().iterator();
            while (it2.hasNext()) {
                it2.remove();
                ((Entries) it2.next().getValue()).clearAndCancel();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean clear(String str) {
        Entries remove = this.resolveCache.remove(str);
        return remove != null && remove.clearAndCancel();
    }

    /* access modifiers changed from: protected */
    public abstract boolean equals(E e10, E e11);

    /* access modifiers changed from: package-private */
    public final List<? extends E> get(String str) {
        Entries entries = this.resolveCache.get(str);
        if (entries == null) {
            return null;
        }
        return (List) entries.get();
    }

    /* access modifiers changed from: protected */
    public abstract boolean shouldReplaceAll(E e10);

    /* access modifiers changed from: package-private */
    public final int size() {
        return this.resolveCache.size();
    }

    /* access modifiers changed from: protected */
    public void sortEntries(String str, List<E> list) {
    }
}

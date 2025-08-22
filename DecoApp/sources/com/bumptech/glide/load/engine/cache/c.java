package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.m;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f18831a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final b f18832b = new b();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final Lock f18833a = new ReentrantLock();

        /* renamed from: b  reason: collision with root package name */
        int f18834b;

        a() {
        }
    }

    private static class b {

        /* renamed from: b  reason: collision with root package name */
        private static final int f18835b = 10;

        /* renamed from: a  reason: collision with root package name */
        private final Queue<a> f18836a = new ArrayDeque();

        b() {
        }

        /* access modifiers changed from: package-private */
        public a a() {
            a poll;
            synchronized (this.f18836a) {
                poll = this.f18836a.poll();
            }
            return poll == null ? new a() : poll;
        }

        /* access modifiers changed from: package-private */
        public void b(a aVar) {
            synchronized (this.f18836a) {
                if (this.f18836a.size() < 10) {
                    this.f18836a.offer(aVar);
                }
            }
        }
    }

    c() {
    }

    /* access modifiers changed from: package-private */
    public void a(String str) {
        a aVar;
        synchronized (this) {
            aVar = this.f18831a.get(str);
            if (aVar == null) {
                aVar = this.f18832b.a();
                this.f18831a.put(str, aVar);
            }
            aVar.f18834b++;
        }
        aVar.f18833a.lock();
    }

    /* access modifiers changed from: package-private */
    public void b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) m.d(this.f18831a.get(str));
            int i10 = aVar.f18834b;
            if (i10 >= 1) {
                int i11 = i10 - 1;
                aVar.f18834b = i11;
                if (i11 == 0) {
                    a remove = this.f18831a.remove(str);
                    if (remove.equals(aVar)) {
                        this.f18832b.b(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f18834b);
            }
        }
        aVar.f18833a.unlock();
    }
}

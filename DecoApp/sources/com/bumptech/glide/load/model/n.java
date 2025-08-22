package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.j;
import java.util.Queue;

public class n<A, B> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f19167b = 250;

    /* renamed from: a  reason: collision with root package name */
    private final j<b<A>, B> f19168a;

    class a extends j<b<A>, B> {
        a(long j10) {
            super(j10);
        }

        /* access modifiers changed from: protected */
        /* renamed from: q */
        public void m(@NonNull b<A> bVar, @Nullable B b10) {
            bVar.c();
        }
    }

    @VisibleForTesting
    static final class b<A> {

        /* renamed from: d  reason: collision with root package name */
        private static final Queue<b<?>> f19170d = com.bumptech.glide.util.n.f(0);

        /* renamed from: a  reason: collision with root package name */
        private int f19171a;

        /* renamed from: b  reason: collision with root package name */
        private int f19172b;

        /* renamed from: c  reason: collision with root package name */
        private A f19173c;

        private b() {
        }

        static <A> b<A> a(A a10, int i10, int i11) {
            b<A> poll;
            Queue<b<?>> queue = f19170d;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new b<>();
            }
            poll.b(a10, i10, i11);
            return poll;
        }

        private void b(A a10, int i10, int i11) {
            this.f19173c = a10;
            this.f19172b = i10;
            this.f19171a = i11;
        }

        public void c() {
            Queue<b<?>> queue = f19170d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f19172b == bVar.f19172b && this.f19171a == bVar.f19171a && this.f19173c.equals(bVar.f19173c);
        }

        public int hashCode() {
            return (((this.f19171a * 31) + this.f19172b) * 31) + this.f19173c.hashCode();
        }
    }

    public n() {
        this(250);
    }

    public n(long j10) {
        this.f19168a = new a(j10);
    }

    public void a() {
        this.f19168a.b();
    }

    @Nullable
    public B b(A a10, int i10, int i11) {
        b a11 = b.a(a10, i10, i11);
        B j10 = this.f19168a.j(a11);
        a11.c();
        return j10;
    }

    public void c(A a10, int i10, int i11, B b10) {
        this.f19168a.n(b.a(a10, i10, i11), b10);
    }
}

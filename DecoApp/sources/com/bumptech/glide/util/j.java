package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class j<T, Y> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<T, a<Y>> f19835a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b  reason: collision with root package name */
    private final long f19836b;

    /* renamed from: c  reason: collision with root package name */
    private long f19837c;

    /* renamed from: d  reason: collision with root package name */
    private long f19838d;

    static final class a<Y> {

        /* renamed from: a  reason: collision with root package name */
        final Y f19839a;

        /* renamed from: b  reason: collision with root package name */
        final int f19840b;

        a(Y y10, int i10) {
            this.f19839a = y10;
            this.f19840b = i10;
        }
    }

    public j(long j10) {
        this.f19836b = j10;
        this.f19837c = j10;
    }

    private void i() {
        p(this.f19837c);
    }

    public void b() {
        p(0);
    }

    public synchronized void c(float f10) {
        if (f10 >= 0.0f) {
            this.f19837c = (long) Math.round(((float) this.f19836b) * f10);
            i();
        } else {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
    }

    public synchronized long d() {
        return this.f19838d;
    }

    public synchronized long getMaxSize() {
        return this.f19837c;
    }

    public synchronized boolean h(@NonNull T t10) {
        return this.f19835a.containsKey(t10);
    }

    @Nullable
    public synchronized Y j(@NonNull T t10) {
        a aVar;
        aVar = this.f19835a.get(t10);
        return aVar != null ? aVar.f19839a : null;
    }

    /* access modifiers changed from: protected */
    public synchronized int k() {
        return this.f19835a.size();
    }

    /* access modifiers changed from: protected */
    public int l(@Nullable Y y10) {
        return 1;
    }

    /* access modifiers changed from: protected */
    public void m(@NonNull T t10, @Nullable Y y10) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0049, code lost:
        return r4;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized Y n(@androidx.annotation.NonNull T r8, @androidx.annotation.Nullable Y r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.l(r9)     // Catch:{ all -> 0x004a }
            long r1 = (long) r0     // Catch:{ all -> 0x004a }
            long r3 = r7.f19837c     // Catch:{ all -> 0x004a }
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 0
            if (r3 < 0) goto L_0x0012
            r7.m(r8, r9)     // Catch:{ all -> 0x004a }
            monitor-exit(r7)
            return r4
        L_0x0012:
            if (r9 == 0) goto L_0x0019
            long r5 = r7.f19838d     // Catch:{ all -> 0x004a }
            long r5 = r5 + r1
            r7.f19838d = r5     // Catch:{ all -> 0x004a }
        L_0x0019:
            java.util.Map<T, com.bumptech.glide.util.j$a<Y>> r1 = r7.f19835a     // Catch:{ all -> 0x004a }
            if (r9 != 0) goto L_0x001f
            r2 = r4
            goto L_0x0024
        L_0x001f:
            com.bumptech.glide.util.j$a r2 = new com.bumptech.glide.util.j$a     // Catch:{ all -> 0x004a }
            r2.<init>(r9, r0)     // Catch:{ all -> 0x004a }
        L_0x0024:
            java.lang.Object r0 = r1.put(r8, r2)     // Catch:{ all -> 0x004a }
            com.bumptech.glide.util.j$a r0 = (com.bumptech.glide.util.j.a) r0     // Catch:{ all -> 0x004a }
            if (r0 == 0) goto L_0x0041
            long r1 = r7.f19838d     // Catch:{ all -> 0x004a }
            int r3 = r0.f19840b     // Catch:{ all -> 0x004a }
            long r5 = (long) r3     // Catch:{ all -> 0x004a }
            long r1 = r1 - r5
            r7.f19838d = r1     // Catch:{ all -> 0x004a }
            Y r1 = r0.f19839a     // Catch:{ all -> 0x004a }
            boolean r9 = r1.equals(r9)     // Catch:{ all -> 0x004a }
            if (r9 != 0) goto L_0x0041
            Y r9 = r0.f19839a     // Catch:{ all -> 0x004a }
            r7.m(r8, r9)     // Catch:{ all -> 0x004a }
        L_0x0041:
            r7.i()     // Catch:{ all -> 0x004a }
            if (r0 == 0) goto L_0x0048
            Y r4 = r0.f19839a     // Catch:{ all -> 0x004a }
        L_0x0048:
            monitor-exit(r7)
            return r4
        L_0x004a:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.util.j.n(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Nullable
    public synchronized Y o(@NonNull T t10) {
        a remove = this.f19835a.remove(t10);
        if (remove == null) {
            return null;
        }
        this.f19838d -= (long) remove.f19840b;
        return remove.f19839a;
    }

    /* access modifiers changed from: protected */
    public synchronized void p(long j10) {
        while (this.f19838d > j10) {
            Iterator<Map.Entry<T, a<Y>>> it2 = this.f19835a.entrySet().iterator();
            Map.Entry next = it2.next();
            a aVar = (a) next.getValue();
            this.f19838d -= (long) aVar.f19840b;
            Object key = next.getKey();
            it2.remove();
            m(key, aVar.f19839a);
        }
    }
}

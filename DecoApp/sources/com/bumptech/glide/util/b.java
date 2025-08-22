package com.bumptech.glide.util;

import androidx.collection.a;
import androidx.collection.l;

public final class b<K, V> extends a<K, V> {

    /* renamed from: n  reason: collision with root package name */
    private int f19818n;

    public void clear() {
        this.f19818n = 0;
        super.clear();
    }

    public int hashCode() {
        if (this.f19818n == 0) {
            this.f19818n = super.hashCode();
        }
        return this.f19818n;
    }

    public void m(l<? extends K, ? extends V> lVar) {
        this.f19818n = 0;
        super.m(lVar);
    }

    public V n(int i10) {
        this.f19818n = 0;
        return super.n(i10);
    }

    public V o(int i10, V v10) {
        this.f19818n = 0;
        return super.o(i10, v10);
    }

    public V put(K k10, V v10) {
        this.f19818n = 0;
        return super.put(k10, v10);
    }
}

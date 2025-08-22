package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.value.a;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

abstract class n<V, O> implements m<V, O> {

    /* renamed from: a  reason: collision with root package name */
    final List<a<V>> f16904a;

    n(V v10) {
        this(Collections.singletonList(new a(v10)));
    }

    n(List<a<V>> list) {
        this.f16904a = list;
    }

    public List<a<V>> b() {
        return this.f16904a;
    }

    public boolean c() {
        if (!this.f16904a.isEmpty()) {
            return this.f16904a.size() == 1 && this.f16904a.get(0).h();
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f16904a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f16904a.toArray()));
        }
        return sb2.toString();
    }
}

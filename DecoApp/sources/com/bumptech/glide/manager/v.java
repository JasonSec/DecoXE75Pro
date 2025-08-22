package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.util.n;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

public final class v implements m {

    /* renamed from: a  reason: collision with root package name */
    private final Set<p<?>> f19613a = Collections.newSetFromMap(new WeakHashMap());

    public void b() {
        this.f19613a.clear();
    }

    @NonNull
    public List<p<?>> c() {
        return n.k(this.f19613a);
    }

    public void d(@NonNull p<?> pVar) {
        this.f19613a.add(pVar);
    }

    public void e(@NonNull p<?> pVar) {
        this.f19613a.remove(pVar);
    }

    public void onDestroy() {
        for (T onDestroy : n.k(this.f19613a)) {
            onDestroy.onDestroy();
        }
    }

    public void onStart() {
        for (T onStart : n.k(this.f19613a)) {
            onStart.onStart();
        }
    }

    public void onStop() {
        for (T onStop : n.k(this.f19613a)) {
            onStop.onStop();
        }
    }
}

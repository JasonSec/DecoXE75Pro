package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.c;
import com.bumptech.glide.l;
import com.bumptech.glide.manager.r;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class n {

    /* renamed from: a  reason: collision with root package name */
    final Map<Lifecycle, l> f19550a = new HashMap();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final r.b f19551b;

    class a implements m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Lifecycle f19552a;

        a(Lifecycle lifecycle) {
            this.f19552a = lifecycle;
        }

        public void onDestroy() {
            n.this.f19550a.remove(this.f19552a);
        }

        public void onStart() {
        }

        public void onStop() {
        }
    }

    private final class b implements s {

        /* renamed from: a  reason: collision with root package name */
        private final FragmentManager f19554a;

        b(FragmentManager fragmentManager) {
            this.f19554a = fragmentManager;
        }

        private void b(FragmentManager fragmentManager, Set<l> set) {
            List<Fragment> I0 = fragmentManager.I0();
            int size = I0.size();
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = I0.get(i10);
                b(fragment.getChildFragmentManager(), set);
                l a10 = n.this.a(fragment.getLifecycle());
                if (a10 != null) {
                    set.add(a10);
                }
            }
        }

        @NonNull
        public Set<l> a() {
            HashSet hashSet = new HashSet();
            b(this.f19554a, hashSet);
            return hashSet;
        }
    }

    n(@NonNull r.b bVar) {
        this.f19551b = bVar;
    }

    /* access modifiers changed from: package-private */
    public l a(Lifecycle lifecycle) {
        com.bumptech.glide.util.n.b();
        return this.f19550a.get(lifecycle);
    }

    /* access modifiers changed from: package-private */
    public l b(Context context, c cVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z10) {
        com.bumptech.glide.util.n.b();
        l a10 = a(lifecycle);
        if (a10 != null) {
            return a10;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
        l a11 = this.f19551b.a(cVar, lifecycleLifecycle, new b(fragmentManager), context);
        this.f19550a.put(lifecycle, a11);
        lifecycleLifecycle.c(new a(lifecycle));
        if (z10) {
            a11.onStart();
        }
        return a11;
    }
}

package com.google.android.material.tabs;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

public final class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TabLayout f25130a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final ViewPager2 f25131b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f25132c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f25133d;

    /* renamed from: e  reason: collision with root package name */
    private final b f25134e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private RecyclerView.Adapter<?> f25135f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f25136g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private c f25137h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private TabLayout.d f25138i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private RecyclerView.i f25139j;

    private class a extends RecyclerView.i {
        a() {
        }

        public void onChanged() {
            d.this.d();
        }

        public void onItemRangeChanged(int i10, int i11) {
            d.this.d();
        }

        public void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            d.this.d();
        }

        public void onItemRangeInserted(int i10, int i11) {
            d.this.d();
        }

        public void onItemRangeMoved(int i10, int i11, int i12) {
            d.this.d();
        }

        public void onItemRangeRemoved(int i10, int i11) {
            d.this.d();
        }
    }

    public interface b {
        void a(@NonNull TabLayout.g gVar, int i10);
    }

    private static class c extends ViewPager2.OnPageChangeCallback {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<TabLayout> f25141a;

        /* renamed from: b  reason: collision with root package name */
        private int f25142b;

        /* renamed from: c  reason: collision with root package name */
        private int f25143c;

        c(TabLayout tabLayout) {
            this.f25141a = new WeakReference<>(tabLayout);
            a();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f25143c = 0;
            this.f25142b = 0;
        }

        public void onPageScrollStateChanged(int i10) {
            this.f25142b = this.f25143c;
            this.f25143c = i10;
            TabLayout tabLayout = this.f25141a.get();
            if (tabLayout != null) {
                tabLayout.Z(this.f25143c);
            }
        }

        public void onPageScrolled(int i10, float f10, int i11) {
            TabLayout tabLayout = this.f25141a.get();
            if (tabLayout != null) {
                int i12 = this.f25143c;
                tabLayout.U(i10, f10, i12 != 2 || this.f25142b == 1, (i12 == 2 && this.f25142b == 0) ? false : true, false);
            }
        }

        public void onPageSelected(int i10) {
            TabLayout tabLayout = this.f25141a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i10 && i10 < tabLayout.getTabCount()) {
                int i11 = this.f25143c;
                tabLayout.S(tabLayout.D(i10), i11 == 0 || (i11 == 2 && this.f25142b == 0));
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.d$d  reason: collision with other inner class name */
    private static class C0267d implements TabLayout.d {

        /* renamed from: a  reason: collision with root package name */
        private final ViewPager2 f25144a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f25145b;

        C0267d(ViewPager2 viewPager2, boolean z10) {
            this.f25144a = viewPager2;
            this.f25145b = z10;
        }

        public void C(TabLayout.g gVar) {
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(@NonNull TabLayout.g gVar) {
            this.f25144a.setCurrentItem(gVar.k(), this.f25145b);
        }
    }

    public d(@NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, @NonNull b bVar) {
        this(tabLayout, viewPager2, true, bVar);
    }

    public d(@NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, boolean z10, @NonNull b bVar) {
        this(tabLayout, viewPager2, z10, true, bVar);
    }

    public d(@NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, boolean z10, boolean z11, @NonNull b bVar) {
        this.f25130a = tabLayout;
        this.f25131b = viewPager2;
        this.f25132c = z10;
        this.f25133d = z11;
        this.f25134e = bVar;
    }

    public void a() {
        if (!this.f25136g) {
            RecyclerView.Adapter<?> adapter = this.f25131b.getAdapter();
            this.f25135f = adapter;
            if (adapter != null) {
                this.f25136g = true;
                c cVar = new c(this.f25130a);
                this.f25137h = cVar;
                this.f25131b.registerOnPageChangeCallback(cVar);
                C0267d dVar = new C0267d(this.f25131b, this.f25133d);
                this.f25138i = dVar;
                this.f25130a.h(dVar);
                if (this.f25132c) {
                    a aVar = new a();
                    this.f25139j = aVar;
                    this.f25135f.registerAdapterDataObserver(aVar);
                }
                d();
                this.f25130a.setScrollPosition(this.f25131b.getCurrentItem(), 0.0f, true);
                return;
            }
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        throw new IllegalStateException("TabLayoutMediator is already attached");
    }

    public void b() {
        RecyclerView.Adapter<?> adapter;
        if (this.f25132c && (adapter = this.f25135f) != null) {
            adapter.unregisterAdapterDataObserver(this.f25139j);
            this.f25139j = null;
        }
        this.f25130a.N(this.f25138i);
        this.f25131b.unregisterOnPageChangeCallback(this.f25137h);
        this.f25138i = null;
        this.f25137h = null;
        this.f25135f = null;
        this.f25136g = false;
    }

    public boolean c() {
        return this.f25136g;
    }

    /* access modifiers changed from: package-private */
    public void d() {
        int min;
        this.f25130a.L();
        RecyclerView.Adapter<?> adapter = this.f25135f;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                TabLayout.g I = this.f25130a.I();
                this.f25134e.a(I, i10);
                this.f25130a.l(I, false);
            }
            if (itemCount > 0 && (min = Math.min(this.f25131b.getCurrentItem(), this.f25130a.getTabCount() - 1)) != this.f25130a.getSelectedTabPosition()) {
                TabLayout tabLayout = this.f25130a;
                tabLayout.R(tabLayout.D(min));
            }
        }
    }
}

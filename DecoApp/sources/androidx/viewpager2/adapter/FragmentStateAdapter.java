package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.h;
import androidx.core.util.r;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public abstract class FragmentStateAdapter extends RecyclerView.Adapter<a> implements b {

    /* renamed from: i  reason: collision with root package name */
    private static final String f15102i = "f#";

    /* renamed from: j  reason: collision with root package name */
    private static final String f15103j = "s#";

    /* renamed from: k  reason: collision with root package name */
    private static final long f15104k = 10000;

    /* renamed from: a  reason: collision with root package name */
    final Lifecycle f15105a;

    /* renamed from: b  reason: collision with root package name */
    final FragmentManager f15106b;

    /* renamed from: c  reason: collision with root package name */
    final h<Fragment> f15107c;

    /* renamed from: d  reason: collision with root package name */
    private final h<Fragment.SavedState> f15108d;

    /* renamed from: e  reason: collision with root package name */
    private final h<Integer> f15109e;

    /* renamed from: f  reason: collision with root package name */
    private FragmentMaxLifecycleEnforcer f15110f;

    /* renamed from: g  reason: collision with root package name */
    boolean f15111g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f15112h;

    class FragmentMaxLifecycleEnforcer {

        /* renamed from: a  reason: collision with root package name */
        private ViewPager2.OnPageChangeCallback f15118a;

        /* renamed from: b  reason: collision with root package name */
        private RecyclerView.i f15119b;

        /* renamed from: c  reason: collision with root package name */
        private u f15120c;

        /* renamed from: d  reason: collision with root package name */
        private ViewPager2 f15121d;

        /* renamed from: e  reason: collision with root package name */
        private long f15122e = -1;

        class a extends ViewPager2.OnPageChangeCallback {
            a() {
            }

            public void onPageScrollStateChanged(int i10) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }

            public void onPageSelected(int i10) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }
        }

        class b extends d {
            b() {
                super((a) null);
            }

            public void onChanged() {
                FragmentMaxLifecycleEnforcer.this.d(true);
            }
        }

        FragmentMaxLifecycleEnforcer() {
        }

        @NonNull
        private ViewPager2 a(@NonNull RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        /* access modifiers changed from: package-private */
        public void b(@NonNull RecyclerView recyclerView) {
            this.f15121d = a(recyclerView);
            a aVar = new a();
            this.f15118a = aVar;
            this.f15121d.registerOnPageChangeCallback(aVar);
            b bVar = new b();
            this.f15119b = bVar;
            FragmentStateAdapter.this.registerAdapterDataObserver(bVar);
            AnonymousClass3 r22 = new u() {
                public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                    FragmentMaxLifecycleEnforcer.this.d(false);
                }
            };
            this.f15120c = r22;
            FragmentStateAdapter.this.f15105a.a(r22);
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull RecyclerView recyclerView) {
            a(recyclerView).unregisterOnPageChangeCallback(this.f15118a);
            FragmentStateAdapter.this.unregisterAdapterDataObserver(this.f15119b);
            FragmentStateAdapter.this.f15105a.c(this.f15120c);
            this.f15121d = null;
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            int currentItem;
            Fragment i10;
            if (!FragmentStateAdapter.this.x() && this.f15121d.getScrollState() == 0 && !FragmentStateAdapter.this.f15107c.n() && FragmentStateAdapter.this.getItemCount() != 0 && (currentItem = this.f15121d.getCurrentItem()) < FragmentStateAdapter.this.getItemCount()) {
                long itemId = FragmentStateAdapter.this.getItemId(currentItem);
                if ((itemId != this.f15122e || z10) && (i10 = FragmentStateAdapter.this.f15107c.i(itemId)) != null && i10.isAdded()) {
                    this.f15122e = itemId;
                    f0 u10 = FragmentStateAdapter.this.f15106b.u();
                    Fragment fragment = null;
                    for (int i11 = 0; i11 < FragmentStateAdapter.this.f15107c.y(); i11++) {
                        long o10 = FragmentStateAdapter.this.f15107c.o(i11);
                        Fragment z11 = FragmentStateAdapter.this.f15107c.z(i11);
                        if (z11.isAdded()) {
                            if (o10 != this.f15122e) {
                                u10.O(z11, Lifecycle.State.STARTED);
                            } else {
                                fragment = z11;
                            }
                            z11.setMenuVisibility(o10 == this.f15122e);
                        }
                    }
                    if (fragment != null) {
                        u10.O(fragment, Lifecycle.State.RESUMED);
                    }
                    if (!u10.A()) {
                        u10.s();
                    }
                }
            }
        }
    }

    class a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FrameLayout f15127a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a f15128b;

        a(FrameLayout frameLayout, a aVar) {
            this.f15127a = frameLayout;
            this.f15128b = aVar;
        }

        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (this.f15127a.getParent() != null) {
                this.f15127a.removeOnLayoutChangeListener(this);
                FragmentStateAdapter.this.t(this.f15128b);
            }
        }
    }

    class b extends FragmentManager.m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f15130a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout f15131b;

        b(Fragment fragment, FrameLayout frameLayout) {
            this.f15130a = fragment;
            this.f15131b = frameLayout;
        }

        public void m(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
            if (fragment == this.f15130a) {
                fragmentManager.f2(this);
                FragmentStateAdapter.this.e(view, this.f15131b);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            fragmentStateAdapter.f15111g = false;
            fragmentStateAdapter.j();
        }
    }

    private static abstract class d extends RecyclerView.i {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        public abstract void onChanged();

        public final void onItemRangeChanged(int i10, int i11) {
            onChanged();
        }

        public final void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            onChanged();
        }

        public final void onItemRangeInserted(int i10, int i11) {
            onChanged();
        }

        public final void onItemRangeMoved(int i10, int i11, int i12) {
            onChanged();
        }

        public final void onItemRangeRemoved(int i10, int i11) {
            onChanged();
        }
    }

    public FragmentStateAdapter(@NonNull Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    public FragmentStateAdapter(@NonNull FragmentActivity fragmentActivity) {
        this(fragmentActivity.B0(), fragmentActivity.getLifecycle());
    }

    public FragmentStateAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        this.f15107c = new h<>();
        this.f15108d = new h<>();
        this.f15109e = new h<>();
        this.f15111g = false;
        this.f15112h = false;
        this.f15106b = fragmentManager;
        this.f15105a = lifecycle;
        super.setHasStableIds(true);
    }

    @NonNull
    private static String h(@NonNull String str, long j10) {
        return str + j10;
    }

    private void i(int i10) {
        long itemId = getItemId(i10);
        if (!this.f15107c.e(itemId)) {
            Fragment g10 = g(i10);
            g10.setInitialSavedState(this.f15108d.i(itemId));
            this.f15107c.p(itemId, g10);
        }
    }

    private boolean k(long j10) {
        View view;
        if (this.f15109e.e(j10)) {
            return true;
        }
        Fragment i10 = this.f15107c.i(j10);
        if (i10 == null || (view = i10.getView()) == null) {
            return false;
        }
        return view.getParent() != null;
    }

    private static boolean l(@NonNull String str, @NonNull String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private Long m(int i10) {
        Long l10 = null;
        for (int i11 = 0; i11 < this.f15109e.y(); i11++) {
            if (this.f15109e.z(i11).intValue() == i10) {
                if (l10 == null) {
                    l10 = Long.valueOf(this.f15109e.o(i11));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
        }
        return l10;
    }

    private static long s(@NonNull String str, @NonNull String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    private void u(long j10) {
        ViewParent parent;
        Fragment i10 = this.f15107c.i(j10);
        if (i10 != null) {
            if (!(i10.getView() == null || (parent = i10.getView().getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            if (!f(j10)) {
                this.f15108d.s(j10);
            }
            if (!i10.isAdded()) {
                this.f15107c.s(j10);
            } else if (x()) {
                this.f15112h = true;
            } else {
                if (i10.isAdded() && f(j10)) {
                    this.f15108d.p(j10, this.f15106b.T1(i10));
                }
                this.f15106b.u().B(i10).s();
                this.f15107c.s(j10);
            }
        }
    }

    private void v() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final c cVar = new c();
        this.f15105a.a(new u() {
            public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    handler.removeCallbacks(cVar);
                    xVar.getLifecycle().c(this);
                }
            }
        });
        handler.postDelayed(cVar, f15104k);
    }

    private void w(Fragment fragment, @NonNull FrameLayout frameLayout) {
        this.f15106b.B1(new b(fragment, frameLayout), false);
    }

    @NonNull
    public final Parcelable a() {
        Bundle bundle = new Bundle(this.f15107c.y() + this.f15108d.y());
        for (int i10 = 0; i10 < this.f15107c.y(); i10++) {
            long o10 = this.f15107c.o(i10);
            Fragment i11 = this.f15107c.i(o10);
            if (i11 != null && i11.isAdded()) {
                this.f15106b.A1(bundle, h(f15102i, o10), i11);
            }
        }
        for (int i12 = 0; i12 < this.f15108d.y(); i12++) {
            long o11 = this.f15108d.o(i12);
            if (f(o11)) {
                bundle.putParcelable(h(f15103j, o11), this.f15108d.i(o11));
            }
        }
        return bundle;
    }

    public final void b(@NonNull Parcelable parcelable) {
        long s10;
        Object obj;
        h hVar;
        if (!this.f15108d.n() || !this.f15107c.n()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String next : bundle.keySet()) {
            if (l(next, f15102i)) {
                s10 = s(next, f15102i);
                obj = this.f15106b.E0(bundle, next);
                hVar = this.f15107c;
            } else if (l(next, f15103j)) {
                s10 = s(next, f15103j);
                obj = (Fragment.SavedState) bundle.getParcelable(next);
                if (f(s10)) {
                    hVar = this.f15108d;
                }
            } else {
                throw new IllegalArgumentException("Unexpected key in savedState: " + next);
            }
            hVar.p(s10, obj);
        }
        if (!this.f15107c.n()) {
            this.f15112h = true;
            this.f15111g = true;
            j();
            v();
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull View view, @NonNull FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        } else if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public boolean f(long j10) {
        return j10 >= 0 && j10 < ((long) getItemCount());
    }

    @NonNull
    public abstract Fragment g(int i10);

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        if (this.f15112h && !x()) {
            androidx.collection.c<Long> cVar = new androidx.collection.c<>();
            for (int i10 = 0; i10 < this.f15107c.y(); i10++) {
                long o10 = this.f15107c.o(i10);
                if (!f(o10)) {
                    cVar.add(Long.valueOf(o10));
                    this.f15109e.s(o10);
                }
            }
            if (!this.f15111g) {
                this.f15112h = false;
                for (int i11 = 0; i11 < this.f15107c.y(); i11++) {
                    long o11 = this.f15107c.o(i11);
                    if (!k(o11)) {
                        cVar.add(Long.valueOf(o11));
                    }
                }
            }
            for (Long longValue : cVar) {
                u(longValue.longValue());
            }
        }
    }

    /* renamed from: n */
    public final void onBindViewHolder(@NonNull a aVar, int i10) {
        long n10 = aVar.n();
        int id2 = aVar.T().getId();
        Long m10 = m(id2);
        if (!(m10 == null || m10.longValue() == n10)) {
            u(m10.longValue());
            this.f15109e.s(m10.longValue());
        }
        this.f15109e.p(n10, Integer.valueOf(id2));
        i(i10);
        FrameLayout T = aVar.T();
        if (ViewCompat.O0(T)) {
            if (T.getParent() == null) {
                T.addOnLayoutChangeListener(new a(T, aVar));
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        }
        j();
    }

    @NonNull
    /* renamed from: o */
    public final a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return a.S(viewGroup);
    }

    @CallSuper
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        r.a(this.f15110f == null);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.f15110f = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.b(recyclerView);
    }

    @CallSuper
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f15110f.c(recyclerView);
        this.f15110f = null;
    }

    /* renamed from: p */
    public final boolean onFailedToRecycleView(@NonNull a aVar) {
        return true;
    }

    /* renamed from: q */
    public final void onViewAttachedToWindow(@NonNull a aVar) {
        t(aVar);
        j();
    }

    /* renamed from: r */
    public final void onViewRecycled(@NonNull a aVar) {
        Long m10 = m(aVar.T().getId());
        if (m10 != null) {
            u(m10.longValue());
            this.f15109e.s(m10.longValue());
        }
    }

    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull final a aVar) {
        Fragment i10 = this.f15107c.i(aVar.n());
        if (i10 != null) {
            FrameLayout T = aVar.T();
            View view = i10.getView();
            if (!i10.isAdded() && view != null) {
                throw new IllegalStateException("Design assumption violated.");
            } else if (i10.isAdded() && view == null) {
                w(i10, T);
            } else if (!i10.isAdded() || view.getParent() == null) {
                if (i10.isAdded()) {
                    e(view, T);
                } else if (!x()) {
                    w(i10, T);
                    f0 u10 = this.f15106b.u();
                    u10.k(i10, "f" + aVar.n()).O(i10, Lifecycle.State.STARTED).s();
                    this.f15110f.d(false);
                } else if (!this.f15106b.V0()) {
                    this.f15105a.a(new u() {
                        public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                            if (!FragmentStateAdapter.this.x()) {
                                xVar.getLifecycle().c(this);
                                if (ViewCompat.O0(aVar.T())) {
                                    FragmentStateAdapter.this.t(aVar);
                                }
                            }
                        }
                    });
                }
            } else if (view.getParent() != T) {
                e(view, T);
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return this.f15106b.d1();
    }
}

package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class ConcatAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: b  reason: collision with root package name */
    static final String f13045b = "ConcatAdapter";

    /* renamed from: a  reason: collision with root package name */
    private final h f13046a;

    public static final class Config {
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public static final Config f13047c = new Config(true, StableIdMode.NO_STABLE_IDS);

        /* renamed from: a  reason: collision with root package name */
        public final boolean f13048a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public final StableIdMode f13049b;

        public enum StableIdMode {
            NO_STABLE_IDS,
            ISOLATED_STABLE_IDS,
            SHARED_STABLE_IDS
        }

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private boolean f13050a;

            /* renamed from: b  reason: collision with root package name */
            private StableIdMode f13051b;

            public a() {
                Config config = Config.f13047c;
                this.f13050a = config.f13048a;
                this.f13051b = config.f13049b;
            }

            @NonNull
            public Config a() {
                return new Config(this.f13050a, this.f13051b);
            }

            @NonNull
            public a b(boolean z10) {
                this.f13050a = z10;
                return this;
            }

            @NonNull
            public a c(@NonNull StableIdMode stableIdMode) {
                this.f13051b = stableIdMode;
                return this;
            }
        }

        Config(boolean z10, @NonNull StableIdMode stableIdMode) {
            this.f13048a = z10;
            this.f13049b = stableIdMode;
        }
    }

    public ConcatAdapter(@NonNull Config config, @NonNull List<? extends RecyclerView.Adapter<? extends RecyclerView.a0>> list) {
        this.f13046a = new h(this, config);
        for (RecyclerView.Adapter f10 : list) {
            f(f10);
        }
        super.setHasStableIds(this.f13046a.w());
    }

    @SafeVarargs
    public ConcatAdapter(@NonNull Config config, @NonNull RecyclerView.Adapter<? extends RecyclerView.a0>... adapterArr) {
        this(config, (List<? extends RecyclerView.Adapter<? extends RecyclerView.a0>>) Arrays.asList(adapterArr));
    }

    public ConcatAdapter(@NonNull List<? extends RecyclerView.Adapter<? extends RecyclerView.a0>> list) {
        this(Config.f13047c, list);
    }

    @SafeVarargs
    public ConcatAdapter(@NonNull RecyclerView.Adapter<? extends RecyclerView.a0>... adapterArr) {
        this(Config.f13047c, adapterArr);
    }

    public boolean e(int i10, @NonNull RecyclerView.Adapter<? extends RecyclerView.a0> adapter) {
        return this.f13046a.h(i10, adapter);
    }

    public boolean f(@NonNull RecyclerView.Adapter<? extends RecyclerView.a0> adapter) {
        return this.f13046a.i(adapter);
    }

    public int findRelativeAdapterPositionIn(@NonNull RecyclerView.Adapter<? extends RecyclerView.a0> adapter, @NonNull RecyclerView.a0 a0Var, int i10) {
        return this.f13046a.t(adapter, a0Var, i10);
    }

    @NonNull
    public List<? extends RecyclerView.Adapter<? extends RecyclerView.a0>> g() {
        return Collections.unmodifiableList(this.f13046a.q());
    }

    public int getItemCount() {
        return this.f13046a.u();
    }

    public long getItemId(int i10) {
        return this.f13046a.r(i10);
    }

    public int getItemViewType(int i10) {
        return this.f13046a.s(i10);
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        super.setStateRestorationPolicy(stateRestorationPolicy);
    }

    public boolean i(@NonNull RecyclerView.Adapter<? extends RecyclerView.a0> adapter) {
        return this.f13046a.I(adapter);
    }

    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f13046a.z(recyclerView);
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        this.f13046a.A(a0Var, i10);
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return this.f13046a.B(viewGroup, i10);
    }

    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f13046a.C(recyclerView);
    }

    public boolean onFailedToRecycleView(@NonNull RecyclerView.a0 a0Var) {
        return this.f13046a.D(a0Var);
    }

    public void onViewAttachedToWindow(@NonNull RecyclerView.a0 a0Var) {
        this.f13046a.E(a0Var);
    }

    public void onViewDetachedFromWindow(@NonNull RecyclerView.a0 a0Var) {
        this.f13046a.F(a0Var);
    }

    public void onViewRecycled(@NonNull RecyclerView.a0 a0Var) {
        this.f13046a.G(a0Var);
    }

    public void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    public void setStateRestorationPolicy(@NonNull RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters");
    }
}

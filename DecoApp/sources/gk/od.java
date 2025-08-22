package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class od implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f84184a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84185b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLoadingIndicator f84186c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPRefreshLayout f84187d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f84188e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final e8 f84189f;

    private od(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull RecyclerView recyclerView, @NonNull e8 e8Var) {
        this.f84184a = immersiveCoordinatorLayout;
        this.f84185b = tPConstraintCardView;
        this.f84186c = tPLoadingIndicator;
        this.f84187d = tPRefreshLayout;
        this.f84188e = recyclerView;
        this.f84189f = e8Var;
    }

    @NonNull
    public static od a(@NonNull View view) {
        int i10 = R.id.banner_container_fl;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.banner_container_fl);
        if (tPConstraintCardView != null) {
            i10 = R.id.loading_indicator;
            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.loading_indicator);
            if (tPLoadingIndicator != null) {
                i10 = R.id.parental_control_refresh_layout;
                TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view, R.id.parental_control_refresh_layout);
                if (tPRefreshLayout != null) {
                    i10 = R.id.parental_control_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.parental_control_rv);
                    if (recyclerView != null) {
                        i10 = R.id.top_bar;
                        View a10 = d.a(view, R.id.top_bar);
                        if (a10 != null) {
                            return new od((ImmersiveCoordinatorLayout) view, tPConstraintCardView, tPLoadingIndicator, tPRefreshLayout, recyclerView, e8.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static od c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static od d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_parental_control_tm, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f84184a;
    }
}

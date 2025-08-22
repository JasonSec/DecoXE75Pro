package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class b9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f80694a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f80695b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final e8 f80696c;

    private b9(@NonNull CoordinatorLayout coordinatorLayout, @NonNull RecyclerView recyclerView, @NonNull e8 e8Var) {
        this.f80694a = coordinatorLayout;
        this.f80695b = recyclerView;
        this.f80696c = e8Var;
    }

    @NonNull
    public static b9 a(@NonNull View view) {
        int i10 = R.id.network_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.network_list_rv);
        if (recyclerView != null) {
            i10 = R.id.network_top_bar;
            View a10 = d.a(view, R.id.network_top_bar);
            if (a10 != null) {
                return new b9((CoordinatorLayout) view, recyclerView, e8.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_dashboard_forced_offline, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f80694a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f83645a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83646b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSearchBar f83647c;

    private m4(@NonNull CoordinatorLayout coordinatorLayout, @NonNull RecyclerView recyclerView, @NonNull TPSearchBar tPSearchBar) {
        this.f83645a = coordinatorLayout;
        this.f83646b = recyclerView;
        this.f83647c = tPSearchBar;
    }

    @NonNull
    public static m4 a(@NonNull View view) {
        int i10 = R.id.network_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.network_list_rv);
        if (recyclerView != null) {
            i10 = R.id.search_bar;
            TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, R.id.search_bar);
            if (tPSearchBar != null) {
                return new m4((CoordinatorLayout) view, recyclerView, tPSearchBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_network_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f83645a;
    }
}

package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.searchview.TPSearchBar;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51691a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f51692b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSearchBar f51693c;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPSearchBar tPSearchBar) {
        this.f51691a = constraintLayout;
        this.f51692b = recyclerView;
        this.f51693c = tPSearchBar;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = c.C0342c.client_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            i10 = c.C0342c.search_bar;
            TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, i10);
            if (tPSearchBar != null) {
                return new h((ConstraintLayout) view, recyclerView, tPSearchBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_fragment_norton_port_checker_client_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51691a;
    }
}

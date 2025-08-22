package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class n1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83832a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83833b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSearchBar f83834c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f83835d;

    private n1(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TPSearchBar tPSearchBar, @NonNull LinearLayout linearLayout2) {
        this.f83832a = linearLayout;
        this.f83833b = recyclerView;
        this.f83834c = tPSearchBar;
        this.f83835d = linearLayout2;
    }

    @NonNull
    public static n1 a(@NonNull View view) {
        int i10 = R.id.fing_recycle_view;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.fing_recycle_view);
        if (recyclerView != null) {
            i10 = R.id.fing_search_bar;
            TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, R.id.fing_search_bar);
            if (tPSearchBar != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new n1(linearLayout, recyclerView, tPSearchBar, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_type_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83832a;
    }
}

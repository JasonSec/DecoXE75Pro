package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPRefreshLayout f47750a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPLoadingIndicator f47751b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPRefreshLayout f47752c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f47753d;

    private z(@NonNull TPRefreshLayout tPRefreshLayout, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPRefreshLayout tPRefreshLayout2, @NonNull RecyclerView recyclerView) {
        this.f47750a = tPRefreshLayout;
        this.f47751b = tPLoadingIndicator;
        this.f47752c = tPRefreshLayout2;
        this.f47753d = recyclerView;
    }

    @NonNull
    public static z a(@NonNull View view) {
        int i10 = c.d.loading_indicator;
        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, i10);
        if (tPLoadingIndicator != null) {
            TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) view;
            int i11 = c.d.parental_control_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i11);
            if (recyclerView != null) {
                return new z(tPRefreshLayout, tPLoadingIndicator, tPRefreshLayout, recyclerView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parental_control_avira, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPRefreshLayout getRoot() {
        return this.f47750a;
    }
}

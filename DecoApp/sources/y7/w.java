package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.searchview.TPSearchBar;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35478a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f35479b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSearchBar f35480c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f35481d;

    private w(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPSearchBar tPSearchBar, @NonNull RecyclerView recyclerView) {
        this.f35478a = constraintLayout;
        this.f35479b = tPBlankView;
        this.f35480c = tPSearchBar;
        this.f35481d = recyclerView;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = c.b.blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.b.client_search_bar;
            TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, i10);
            if (tPSearchBar != null) {
                i10 = c.b.recyclerView;
                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                if (recyclerView != null) {
                    return new w((ConstraintLayout) view, tPBlankView, tPSearchBar, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_add_client_binding_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35478a;
    }
}

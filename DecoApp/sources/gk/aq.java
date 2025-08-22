package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.WordIndexView;
import t1.c;
import t1.d;

public final class aq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80581a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f80582b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f80583c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSearchBar f80584d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final WordIndexView f80585e;

    private aq(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView, @NonNull TPSearchBar tPSearchBar, @NonNull WordIndexView wordIndexView) {
        this.f80581a = constraintLayout;
        this.f80582b = recyclerView;
        this.f80583c = tPBlankView;
        this.f80584d = tPSearchBar;
        this.f80585e = wordIndexView;
    }

    @NonNull
    public static aq a(@NonNull View view) {
        int i10 = R.id.region_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.region_list);
        if (recyclerView != null) {
            i10 = R.id.region_no_match;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.region_no_match);
            if (tPBlankView != null) {
                i10 = R.id.region_search_view;
                TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, R.id.region_search_view);
                if (tPSearchBar != null) {
                    i10 = R.id.region_word_index_view;
                    WordIndexView wordIndexView = (WordIndexView) d.a(view, R.id.region_word_index_view);
                    if (wordIndexView != null) {
                        return new aq((ConstraintLayout) view, recyclerView, tPBlankView, tPSearchBar, wordIndexView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static aq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static aq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_dsl_region_choose, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80581a;
    }
}

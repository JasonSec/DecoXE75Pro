package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class s5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85207a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85208b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85209c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f85210d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSearchBar f85211e;

    private s5(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPBlankView tPBlankView, @NonNull TPSearchBar tPSearchBar) {
        this.f85207a = constraintLayout;
        this.f85208b = recyclerView;
        this.f85209c = tPConstraintCardView;
        this.f85210d = tPBlankView;
        this.f85211e = tPSearchBar;
    }

    @NonNull
    public static s5 a(@NonNull View view) {
        int i10 = R.id.region_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.region_list);
        if (recyclerView != null) {
            i10 = R.id.region_list_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.region_list_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.region_no_match;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.region_no_match);
                if (tPBlankView != null) {
                    i10 = R.id.region_search_view;
                    TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, R.id.region_search_view);
                    if (tPSearchBar != null) {
                        return new s5((ConstraintLayout) view, recyclerView, tPConstraintCardView, tPBlankView, tPSearchBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_region_choose, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85207a;
    }
}

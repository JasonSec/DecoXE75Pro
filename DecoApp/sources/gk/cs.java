package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cs implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81119a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f81120b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81121c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSearchBar f81122d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81123e;

    private cs(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSearchBar tPSearchBar, @NonNull TextView textView) {
        this.f81119a = constraintLayout;
        this.f81120b = recyclerView;
        this.f81121c = tPConstraintCardView;
        this.f81122d = tPSearchBar;
        this.f81123e = textView;
    }

    @NonNull
    public static cs a(@NonNull View view) {
        int i10 = R.id.region_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.region_list);
        if (recyclerView != null) {
            i10 = R.id.region_list_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.region_list_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.search_bar;
                TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, R.id.search_bar);
                if (tPSearchBar != null) {
                    i10 = R.id.select_region_tip;
                    TextView textView = (TextView) d.a(view, R.id.select_region_tip);
                    if (textView != null) {
                        return new cs((ConstraintLayout) view, recyclerView, tPConstraintCardView, tPSearchBar, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cs c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cs d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_region_choose, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81119a;
    }
}

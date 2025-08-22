package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.searchview.TPSearchBar;
import t1.c;
import t1.d;

public final class r1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47558a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f47559b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f47560c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f47561d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47562e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPLoadingIndicator f47563f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPRefreshLayout f47564g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f47565h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSearchBar f47566i;

    private r1(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull TextView textView2, @NonNull TPSearchBar tPSearchBar) {
        this.f47558a = constraintLayout;
        this.f47559b = view;
        this.f47560c = tPBlankView;
        this.f47561d = recyclerView;
        this.f47562e = textView;
        this.f47563f = tPLoadingIndicator;
        this.f47564g = tPRefreshLayout;
        this.f47565h = textView2;
        this.f47566i = tPSearchBar;
    }

    @NonNull
    public static r1 a(@NonNull View view) {
        int i10 = c.d.anchor_view;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            i10 = c.d.blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.d.category_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                if (recyclerView != null) {
                    i10 = c.d.conflict_tv;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.d.loading_indicator;
                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, i10);
                        if (tPLoadingIndicator != null) {
                            i10 = c.d.refresh_layout;
                            TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view, i10);
                            if (tPRefreshLayout != null) {
                                i10 = c.d.refresh_tv;
                                TextView textView2 = (TextView) d.a(view, i10);
                                if (textView2 != null) {
                                    i10 = c.d.search_bar;
                                    TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, i10);
                                    if (tPSearchBar != null) {
                                        return new r1((ConstraintLayout) view, a10, tPBlankView, recyclerView, textView, tPLoadingIndicator, tPRefreshLayout, textView2, tPSearchBar);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_dpi_select_category, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47558a;
    }
}

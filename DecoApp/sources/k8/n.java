package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.searchview.TPSearchBar;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48558a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f48559b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f48560c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f48561d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f48562e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f48563f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f48564g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPListSectionView f48565h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f48566i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSearchBar f48567j;

    private n(@NonNull NestedScrollView nestedScrollView, @NonNull View view, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView2, @NonNull TPListSectionView tPListSectionView, @NonNull TPListSectionView tPListSectionView2, @NonNull TPSearchBar tPSearchBar) {
        this.f48558a = nestedScrollView;
        this.f48559b = view;
        this.f48560c = tPBlankView;
        this.f48561d = recyclerView;
        this.f48562e = tPBlankView2;
        this.f48563f = tPConstraintCardView;
        this.f48564g = recyclerView2;
        this.f48565h = tPListSectionView;
        this.f48566i = tPListSectionView2;
        this.f48567j = tPSearchBar;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = c.C0337c.anchor_view;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            i10 = c.C0337c.blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.C0337c.category_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                if (recyclerView != null) {
                    i10 = c.C0337c.frequent_blank_view;
                    TPBlankView tPBlankView2 = (TPBlankView) d.a(view, i10);
                    if (tPBlankView2 != null) {
                        i10 = c.C0337c.frequently_app_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.C0337c.frequently_app_rv;
                            RecyclerView recyclerView2 = (RecyclerView) d.a(view, i10);
                            if (recyclerView2 != null) {
                                i10 = c.C0337c.frequently_app_subtitle;
                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                                if (tPListSectionView != null) {
                                    i10 = c.C0337c.more_app_subtitle;
                                    TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view, i10);
                                    if (tPListSectionView2 != null) {
                                        i10 = c.C0337c.search_bar;
                                        TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, i10);
                                        if (tPSearchBar != null) {
                                            return new n((NestedScrollView) view, a10, tPBlankView, recyclerView, tPBlankView2, tPConstraintCardView, recyclerView2, tPListSectionView, tPListSectionView2, tPSearchBar);
                                        }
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
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_select_category, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48558a;
    }
}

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
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.searchview.TPSearchBar;
import t1.c;
import t1.d;

public final class j0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35396a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f35397b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f35398c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f35399d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSearchBar f35400e;

    private j0(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView, @NonNull TPSearchBar tPSearchBar) {
        this.f35396a = constraintLayout;
        this.f35397b = tPBlankView;
        this.f35398c = tPListSectionView;
        this.f35399d = recyclerView;
        this.f35400e = tPSearchBar;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        int i10 = c.b.bv_port_device_list_empty;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.b.lv_notes;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
            if (tPListSectionView != null) {
                i10 = c.b.rv_port_device_list;
                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                if (recyclerView != null) {
                    i10 = c.b.sb_client_search;
                    TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, i10);
                    if (tPSearchBar != null) {
                        return new j0((ConstraintLayout) view, tPBlankView, tPListSectionView, recyclerView, tPSearchBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_select_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35396a;
    }
}

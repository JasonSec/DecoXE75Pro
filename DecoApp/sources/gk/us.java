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
import t1.c;
import t1.d;

public final class us implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85808a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85809b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f85810c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSearchBar f85811d;

    private us(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView, @NonNull TPSearchBar tPSearchBar) {
        this.f85808a = constraintLayout;
        this.f85809b = recyclerView;
        this.f85810c = tPBlankView;
        this.f85811d = tPSearchBar;
    }

    @NonNull
    public static us a(@NonNull View view) {
        int i10 = R.id.timezone_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.timezone_list);
        if (recyclerView != null) {
            i10 = R.id.timezone_loading;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.timezone_loading);
            if (tPBlankView != null) {
                i10 = R.id.timezone_search_bar;
                TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, R.id.timezone_search_bar);
                if (tPSearchBar != null) {
                    return new us((ConstraintLayout) view, recyclerView, tPBlankView, tPSearchBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static us c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static us d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_system_timezone, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85808a;
    }
}

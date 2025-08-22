package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85297a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSearchBar f85298b;

    private sh(@NonNull ConstraintLayout constraintLayout, @NonNull TPSearchBar tPSearchBar) {
        this.f85297a = constraintLayout;
        this.f85298b = tPSearchBar;
    }

    @NonNull
    public static sh a(@NonNull View view) {
        TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, R.id.server_search_bar);
        if (tPSearchBar != null) {
            return new sh((ConstraintLayout) view, tPSearchBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.server_search_bar)));
    }

    @NonNull
    public static sh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_third_party_search_card_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85297a;
    }
}

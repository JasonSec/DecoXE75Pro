package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.tabs.TabLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class uh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85726a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TabLayout f85727b;

    private uh(@NonNull ConstraintLayout constraintLayout, @NonNull TabLayout tabLayout) {
        this.f85726a = constraintLayout;
        this.f85727b = tabLayout;
    }

    @NonNull
    public static uh a(@NonNull View view) {
        TabLayout tabLayout = (TabLayout) d.a(view, R.id.server_tab);
        if (tabLayout != null) {
            return new uh((ConstraintLayout) view, tabLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.server_tab)));
    }

    @NonNull
    public static uh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static uh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_third_party_tab_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85726a;
    }
}

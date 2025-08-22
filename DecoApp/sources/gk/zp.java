package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86943a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f86944b;

    private zp(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView) {
        this.f86943a = constraintLayout;
        this.f86944b = recyclerView;
    }

    @NonNull
    public static zp a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.isp_profile_list_rv);
        if (recyclerView != null) {
            return new zp((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.isp_profile_list_rv)));
    }

    @NonNull
    public static zp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_dsl_isp_choose, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86943a;
    }
}

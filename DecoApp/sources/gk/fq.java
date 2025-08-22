package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81950a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f81951b;

    private fq(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView) {
        this.f81950a = linearLayout;
        this.f81951b = recyclerView;
    }

    @NonNull
    public static fq a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.vlan_mode_rv);
        if (recyclerView != null) {
            return new fq((LinearLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.vlan_mode_rv)));
    }

    @NonNull
    public static fq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_vlan_mode_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81950a;
    }
}

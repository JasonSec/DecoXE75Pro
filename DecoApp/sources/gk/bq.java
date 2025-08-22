package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f80819a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f80820b;

    private bq(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView) {
        this.f80819a = nestedScrollView;
        this.f80820b = recyclerView;
    }

    @NonNull
    public static bq a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.connection_type_rv);
        if (recyclerView != null) {
            return new bq((NestedScrollView) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.connection_type_rv)));
    }

    @NonNull
    public static bq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_internet_connection_type, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f80819a;
    }
}

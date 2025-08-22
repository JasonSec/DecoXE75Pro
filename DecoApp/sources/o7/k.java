package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.internet.c;
import t1.c;
import t1.d;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33944a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f33945b;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView) {
        this.f33944a = constraintLayout;
        this.f33945b = recyclerView;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = c.b.mp_wl_param_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            return new k((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_param_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33944a;
    }
}

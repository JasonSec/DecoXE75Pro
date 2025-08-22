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
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35393a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f35394b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f35395c;

    private j(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f35393a = constraintLayout;
        this.f35394b = tPBlankView;
        this.f35395c = recyclerView;
    }

    @NonNull
    public static j a(@NonNull View view) {
        int i10 = c.b.blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.b.recyclerView;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                return new j((ConstraintLayout) view, tPBlankView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_activity_upnp_port_map_table, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35393a;
    }
}

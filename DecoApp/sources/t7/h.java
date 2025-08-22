package t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35035a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f35036b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f35037c;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f35035a = constraintLayout;
        this.f35036b = recyclerView;
        this.f35037c = tPSingleLineItemView;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = c.a.mp_iptv_lan_port_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            i10 = c.a.mp_wl_add_lan_port_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                return new h((ConstraintLayout) view, recyclerView, tPSingleLineItemView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_fragment_iptv_port, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35035a;
    }
}

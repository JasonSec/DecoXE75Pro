package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class v6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85861a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85862b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85863c;

    private v6(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f85861a = constraintLayout;
        this.f85862b = recyclerView;
        this.f85863c = tPConstraintCardView;
    }

    @NonNull
    public static v6 a(@NonNull View view) {
        int i10 = R.id.advanced_iptv_mode_select_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.advanced_iptv_mode_select_rv);
        if (recyclerView != null) {
            i10 = R.id.advanced_vlan_mode_select_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.advanced_vlan_mode_select_card);
            if (tPConstraintCardView != null) {
                return new v6((ConstraintLayout) view, recyclerView, tPConstraintCardView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_vlan_mode_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85861a;
    }
}

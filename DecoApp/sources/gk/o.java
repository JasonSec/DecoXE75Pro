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

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84002a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84003b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f84004c;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f84002a = constraintLayout;
        this.f84003b = tPConstraintCardView;
        this.f84004c = recyclerView;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = R.id.advanced_iptv_mode_select_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.advanced_iptv_mode_select_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.advanced_iptv_mode_select_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.advanced_iptv_mode_select_rv);
            if (recyclerView != null) {
                return new o((ConstraintLayout) view, tPConstraintCardView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_iptv_mode_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84002a;
    }
}

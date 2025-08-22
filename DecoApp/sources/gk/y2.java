package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86565a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f86566b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86567c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f86568d;

    private y2(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f86565a = constraintLayout;
        this.f86566b = tPBlankView;
        this.f86567c = tPConstraintCardView;
        this.f86568d = recyclerView;
    }

    @NonNull
    public static y2 a(@NonNull View view) {
        int i10 = R.id.firewall_rules_empty_layout;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.firewall_rules_empty_layout);
        if (tPBlankView != null) {
            i10 = R.id.firewall_rules_list_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.firewall_rules_list_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.firewall_rules_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.firewall_rules_list_rv);
                if (recyclerView != null) {
                    return new y2((ConstraintLayout) view, tPBlankView, tPConstraintCardView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_firewall_rules, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86565a;
    }
}

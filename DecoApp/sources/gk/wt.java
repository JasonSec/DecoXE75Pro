package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86304a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86305b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86306c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f86307d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f86308e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f86309f;

    private wt(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f86304a = constraintLayout;
        this.f86305b = tPConstraintCardView;
        this.f86306c = tPConstraintCardView2;
        this.f86307d = recyclerView;
        this.f86308e = tPTextField;
        this.f86309f = tPTextField2;
    }

    @NonNull
    public static wt a(@NonNull View view) {
        int i10 = R.id.common_select_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.common_select_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.dns_manual_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.dns_manual_card);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.list_rv);
                if (recyclerView != null) {
                    i10 = R.id.primary_dns_input;
                    TPTextField tPTextField = (TPTextField) d.a(view, R.id.primary_dns_input);
                    if (tPTextField != null) {
                        i10 = R.id.second_dns_input;
                        TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.second_dns_input);
                        if (tPTextField2 != null) {
                            return new wt((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, recyclerView, tPTextField, tPTextField2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wan_ipv6_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86304a;
    }
}

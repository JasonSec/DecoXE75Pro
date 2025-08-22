package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86475a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86476b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLoadingIndicator f86477c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f86478d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f86479e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ek f86480f;

    private xn(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull RecyclerView recyclerView, @NonNull ek ekVar) {
        this.f86475a = constraintLayout;
        this.f86476b = tPConstraintCardView;
        this.f86477c = tPLoadingIndicator;
        this.f86478d = tPUnderlineButton;
        this.f86479e = recyclerView;
        this.f86480f = ekVar;
    }

    @NonNull
    public static xn a(@NonNull View view) {
        int i10 = R.id.cpe_profile_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.cpe_profile_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.cpe_profile_isp_update_loading;
            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.cpe_profile_isp_update_loading);
            if (tPLoadingIndicator != null) {
                i10 = R.id.cpe_profile_isp_update_tv;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.cpe_profile_isp_update_tv);
                if (tPUnderlineButton != null) {
                    i10 = R.id.cpe_profile_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.cpe_profile_rv);
                    if (recyclerView != null) {
                        i10 = R.id.manager_tip_layout;
                        View a10 = d.a(view, R.id.manager_tip_layout);
                        if (a10 != null) {
                            return new xn((ConstraintLayout) view, tPConstraintCardView, tPLoadingIndicator, tPUnderlineButton, recyclerView, ek.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_cpe_profile, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86475a;
    }
}

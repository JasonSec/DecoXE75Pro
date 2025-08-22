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

public final class zl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86924a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f86925b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86926c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f86927d;

    private zl(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f86924a = constraintLayout;
        this.f86925b = tPBlankView;
        this.f86926c = tPConstraintCardView;
        this.f86927d = recyclerView;
    }

    @NonNull
    public static zl a(@NonNull View view) {
        int i10 = R.id.account_list_bv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.account_list_bv);
        if (tPBlankView != null) {
            i10 = R.id.vpn_server_account_list_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.vpn_server_account_list_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.vpn_server_account_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.vpn_server_account_list_rv);
                if (recyclerView != null) {
                    return new zl((ConstraintLayout) view, tPBlankView, tPConstraintCardView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_account_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86924a;
    }
}

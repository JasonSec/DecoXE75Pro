package gk;

import a7.g;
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

public final class i1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82543a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final g f82544b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82545c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f82546d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f82547e;

    private i1(@NonNull ConstraintLayout constraintLayout, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView) {
        this.f82543a = constraintLayout;
        this.f82544b = gVar;
        this.f82545c = tPConstraintCardView;
        this.f82546d = recyclerView;
        this.f82547e = tPBlankView;
    }

    @NonNull
    public static i1 a(@NonNull View view) {
        int i10 = R.id.toolbar;
        View a10 = d.a(view, R.id.toolbar);
        if (a10 != null) {
            g a11 = g.a(a10);
            i10 = R.id.vpn_clients_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.vpn_clients_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.vpn_clients_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.vpn_clients_rv);
                if (recyclerView != null) {
                    i10 = R.id.vpn_no_clients_bv;
                    TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.vpn_no_clients_bv);
                    if (tPBlankView != null) {
                        return new i1((ConstraintLayout) view, a11, tPConstraintCardView, recyclerView, tPBlankView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_manage, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82543a;
    }
}

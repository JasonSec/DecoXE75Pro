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

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83065a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f83066b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83067c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83068d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ek f83069e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ek f83070f;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ek ekVar, @NonNull ek ekVar2) {
        this.f83065a = constraintLayout;
        this.f83066b = tPBlankView;
        this.f83067c = recyclerView;
        this.f83068d = tPConstraintCardView;
        this.f83069e = ekVar;
        this.f83070f = ekVar2;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = R.id.address_reservation_blank_load_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.address_reservation_blank_load_view);
        if (tPBlankView != null) {
            i10 = R.id.address_reservation_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.address_reservation_list);
            if (recyclerView != null) {
                i10 = R.id.client_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_cv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.manager_note_layout;
                    View a10 = d.a(view, R.id.manager_note_layout);
                    if (a10 != null) {
                        ek a11 = ek.a(a10);
                        i10 = R.id.manager_tip_layout;
                        View a12 = d.a(view, R.id.manager_tip_layout);
                        if (a12 != null) {
                            return new k((ConstraintLayout) view, tPBlankView, recyclerView, tPConstraintCardView, a11, ek.a(a12));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_address_reservation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83065a;
    }
}

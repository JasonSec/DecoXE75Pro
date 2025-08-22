package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class l6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83416a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f83417b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f83418c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f83419d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f83420e;

    private l6(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView) {
        this.f83416a = constraintLayout;
        this.f83417b = tPTextField;
        this.f83418c = tPSingleLineItemView;
        this.f83419d = materialCardView;
        this.f83420e = recyclerView;
    }

    @NonNull
    public static l6 a(@NonNull View view) {
        int i10 = R.id.custom_subnet_mask;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.custom_subnet_mask);
        if (tPTextField != null) {
            i10 = R.id.custom_subnet_mask_ll;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.custom_subnet_mask_ll);
            if (tPSingleLineItemView != null) {
                i10 = R.id.subnet_mask_card;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.subnet_mask_card);
                if (materialCardView != null) {
                    i10 = R.id.subnet_mask_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.subnet_mask_rv);
                    if (recyclerView != null) {
                        return new l6((ConstraintLayout) view, tPTextField, tPSingleLineItemView, materialCardView, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_subnet_mask_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83416a;
    }
}

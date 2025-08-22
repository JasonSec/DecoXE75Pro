package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class h5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82330a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f82331b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f82332c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f82333d;

    private h5(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f82330a = constraintLayout;
        this.f82331b = tPSingleLineItemView;
        this.f82332c = ekVar;
        this.f82333d = tPConstraintCardView;
    }

    @NonNull
    public static h5 a(@NonNull View view) {
        int i10 = R.id.enable_sw;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.enable_sw);
        if (tPSingleLineItemView != null) {
            i10 = R.id.manager_tip_layout;
            View a10 = d.a(view, R.id.manager_tip_layout);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.puncturing_cv);
                if (tPConstraintCardView != null) {
                    return new h5((ConstraintLayout) view, tPSingleLineItemView, a11, tPConstraintCardView);
                }
                i10 = R.id.puncturing_cv;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_preamble_puncturing, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82330a;
    }
}

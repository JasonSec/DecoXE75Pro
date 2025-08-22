package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class uf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPSingleLineItemView f85718a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85719b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f85720c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85721d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPThreeLineItemView f85722e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f85723f;

    private uf(@NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPThreeLineItemView tPThreeLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f85718a = tPSingleLineItemView;
        this.f85719b = tPConstraintCardView;
        this.f85720c = tPTwoLineItemView;
        this.f85721d = tPConstraintCardView2;
        this.f85722e = tPThreeLineItemView;
        this.f85723f = tPSingleLineItemView2;
    }

    @NonNull
    public static uf a(@NonNull View view) {
        int i10 = R.id.describe_pulsing_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.describe_pulsing_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.describe_pulsing_tw;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.describe_pulsing_tw);
            if (tPTwoLineItemView != null) {
                i10 = R.id.describe_solid_cv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.describe_solid_cv);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.describe_solid_tw;
                    TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) d.a(view, R.id.describe_solid_tw);
                    if (tPThreeLineItemView != null) {
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) view;
                        return new uf(tPSingleLineItemView, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, tPThreeLineItemView, tPSingleLineItemView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static uf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static uf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_led_guide_description, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPSingleLineItemView getRoot() {
        return this.f85718a;
    }
}

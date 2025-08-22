package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class n6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83844a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f83845b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83846c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83847d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f83848e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f83849f;

    private n6(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f83844a = constraintLayout;
        this.f83845b = tPTwoLineItemView;
        this.f83846c = tPConstraintCardView;
        this.f83847d = tPConstraintCardView2;
        this.f83848e = tPSingleLineItemView;
        this.f83849f = tPSingleLineItemView2;
    }

    @NonNull
    public static n6 a(@NonNull View view) {
        int i10 = R.id.isp;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.isp);
        if (tPTwoLineItemView != null) {
            i10 = R.id.isp_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.isp_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.phone_setting_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.phone_setting_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.phone_setting_t38_support_tv;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.phone_setting_t38_support_tv);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.phone_setting_via_ipv6_tv;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.phone_setting_via_ipv6_tv);
                        if (tPSingleLineItemView2 != null) {
                            return new n6((ConstraintLayout) view, tPTwoLineItemView, tPConstraintCardView, tPConstraintCardView2, tPSingleLineItemView, tPSingleLineItemView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_telephone_number_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83844a;
    }
}

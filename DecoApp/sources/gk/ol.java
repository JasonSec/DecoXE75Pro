package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ol implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84220a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f84221b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84222c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f84223d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f84224e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f84225f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f84226g;

    private ol(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView5) {
        this.f84220a = constraintLayout;
        this.f84221b = tPTwoLineItemView;
        this.f84222c = tPTwoLineItemView2;
        this.f84223d = tPTwoLineItemView3;
        this.f84224e = tPTwoLineItemView4;
        this.f84225f = tPConstraintCardView;
        this.f84226g = tPTwoLineItemView5;
    }

    @NonNull
    public static ol a(@NonNull View view) {
        int i10 = R.id.dns1_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.dns1_item);
        if (tPTwoLineItemView != null) {
            i10 = R.id.dns2_item;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.dns2_item);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.gateway_item;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.gateway_item);
                if (tPTwoLineItemView3 != null) {
                    i10 = R.id.ip_address_item;
                    TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.ip_address_item);
                    if (tPTwoLineItemView4 != null) {
                        i10 = R.id.ip_cv;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ip_cv);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.mask_item;
                            TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view, R.id.mask_item);
                            if (tPTwoLineItemView5 != null) {
                                return new ol((ConstraintLayout) view, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPConstraintCardView, tPTwoLineItemView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ol c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ol d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_wan_ip_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84220a;
    }
}

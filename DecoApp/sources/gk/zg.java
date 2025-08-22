package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f86904a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f86905b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f86906c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f86907d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f86908e;

    private zg(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4) {
        this.f86904a = tPConstraintCardView;
        this.f86905b = tPTwoLineItemView;
        this.f86906c = tPTwoLineItemView2;
        this.f86907d = tPTwoLineItemView3;
        this.f86908e = tPTwoLineItemView4;
    }

    @NonNull
    public static zg a(@NonNull View view) {
        int i10 = R.id.details_destination_tw;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.details_destination_tw);
        if (tPTwoLineItemView != null) {
            i10 = R.id.details_gateway_tw;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.details_gateway_tw);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.details_interface_tw;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.details_interface_tw);
                if (tPTwoLineItemView3 != null) {
                    i10 = R.id.details_subnet_tw;
                    TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.details_subnet_tw);
                    if (tPTwoLineItemView4 != null) {
                        return new zg((TPConstraintCardView) view, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_route_static_system_details, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f86904a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class yg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f86707a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86708b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f86709c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f86710d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f86711e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86712f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f86713g;

    private yg(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView4) {
        this.f86707a = tPConstraintCardView;
        this.f86708b = tPConstraintCardView2;
        this.f86709c = tPTwoLineItemView;
        this.f86710d = tPTwoLineItemView2;
        this.f86711e = tPTwoLineItemView3;
        this.f86712f = textView;
        this.f86713g = tPTwoLineItemView4;
    }

    @NonNull
    public static yg a(@NonNull View view) {
        int i10 = R.id.details_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.details_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.details_destination_tw;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.details_destination_tw);
            if (tPTwoLineItemView != null) {
                i10 = R.id.details_gateway_tw;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.details_gateway_tw);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.details_interface_tw;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.details_interface_tw);
                    if (tPTwoLineItemView3 != null) {
                        i10 = R.id.details_name_tv;
                        TextView textView = (TextView) d.a(view, R.id.details_name_tv);
                        if (textView != null) {
                            i10 = R.id.details_subnet_tw;
                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.details_subnet_tw);
                            if (tPTwoLineItemView4 != null) {
                                return new yg((TPConstraintCardView) view, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, textView, tPTwoLineItemView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static yg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_route_static_details, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f86707a;
    }
}

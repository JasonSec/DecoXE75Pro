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
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83281a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f83282b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f83283c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f83284d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f83285e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83286f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f83287g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f83288h;

    private kr(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f83281a = constraintLayout;
        this.f83282b = tPTwoLineItemView;
        this.f83283c = tPTextField;
        this.f83284d = tPTextField2;
        this.f83285e = tPConstraintCardView;
        this.f83286f = tPConstraintCardView2;
        this.f83287g = tPSingleLineItemView;
        this.f83288h = tPSingleLineItemView2;
    }

    @NonNull
    public static kr a(@NonNull View view) {
        int i10 = R.id.client_ip_tw;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.client_ip_tw);
        if (tPTwoLineItemView != null) {
            i10 = R.id.custom_ip_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.custom_ip_tf);
            if (tPTextField != null) {
                i10 = R.id.custom_mac_tf;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.custom_mac_tf);
                if (tPTextField2 != null) {
                    i10 = R.id.input_ip_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.input_ip_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.select_ip_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.select_ip_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.use_client_ip_sw;
                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.use_client_ip_sw);
                            if (tPSingleLineItemView != null) {
                                i10 = R.id.use_custom_ip_sw;
                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.use_custom_ip_sw);
                                if (tPSingleLineItemView2 != null) {
                                    return new kr((ConstraintLayout) view, tPTwoLineItemView, tPTextField, tPTextField2, tPConstraintCardView, tPConstraintCardView2, tPSingleLineItemView, tPSingleLineItemView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_port_forwarding_internal_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83281a;
    }
}

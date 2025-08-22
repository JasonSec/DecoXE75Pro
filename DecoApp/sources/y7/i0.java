package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class i0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35386a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f35387b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35388c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f35389d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f35390e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f35391f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f35392g;

    private i0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTextField tPTextField) {
        this.f35386a = constraintLayout;
        this.f35387b = tPConstraintCardView;
        this.f35388c = tPConstraintCardView2;
        this.f35389d = tPTwoLineItemView;
        this.f35390e = tPSingleLineItemView;
        this.f35391f = tPSingleLineItemView2;
        this.f35392g = tPTextField;
    }

    @NonNull
    public static i0 a(@NonNull View view) {
        int i10 = c.b.cv_input_ip_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.cv_select_ip_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView2 != null) {
                i10 = c.b.lv_client_ip;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.b.lv_use_client_ip;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView != null) {
                        i10 = c.b.lv_use_custom_ip;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView2 != null) {
                            i10 = c.b.tf_custom_ip;
                            TPTextField tPTextField = (TPTextField) d.a(view, i10);
                            if (tPTextField != null) {
                                return new i0((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, tPSingleLineItemView, tPSingleLineItemView2, tPTextField);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_select_client_ip_address, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35386a;
    }
}

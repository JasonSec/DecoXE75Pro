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

public final class k0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35407a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f35408b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f35409c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35410d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f35411e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f35412f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f35413g;

    private k0(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f35407a = constraintLayout;
        this.f35408b = tPTwoLineItemView;
        this.f35409c = tPTextField;
        this.f35410d = tPConstraintCardView;
        this.f35411e = tPConstraintCardView2;
        this.f35412f = tPSingleLineItemView;
        this.f35413g = tPSingleLineItemView2;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        int i10 = c.b.client_ip_tw;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.b.custom_ip_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, i10);
            if (tPTextField != null) {
                i10 = c.b.input_ip_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.b.select_ip_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView2 != null) {
                        i10 = c.b.use_client_ip_sw;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView != null) {
                            i10 = c.b.use_custom_ip_sw;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                            if (tPSingleLineItemView2 != null) {
                                return new k0((ConstraintLayout) view, tPTwoLineItemView, tPTextField, tPConstraintCardView, tPConstraintCardView2, tPSingleLineItemView, tPSingleLineItemView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_select_internal_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35407a;
    }
}

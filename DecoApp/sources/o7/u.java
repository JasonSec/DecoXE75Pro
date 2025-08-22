package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33992a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33993b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f33994c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f33995d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f33996e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f33997f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33998g;

    private u(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f33992a = constraintLayout;
        this.f33993b = tPConstraintCardView;
        this.f33994c = tPTextField;
        this.f33995d = tPTextField2;
        this.f33996e = tPSingleLineItemView;
        this.f33997f = tPSingleLineItemView2;
        this.f33998g = tPTwoLineItemView;
    }

    @NonNull
    public static u a(@NonNull View view) {
        int i10 = c.b.ipv6_pppoe_account_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.ipv6_pppoe_password_input;
            TPTextField tPTextField = (TPTextField) d.a(view, i10);
            if (tPTextField != null) {
                i10 = c.b.ipv6_pppoe_username_input;
                TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                if (tPTextField2 != null) {
                    i10 = c.b.ipv6_share_ipv4_session_item;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView != null) {
                        i10 = c.b.prefix_delegation_item;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView2 != null) {
                            i10 = c.b.wan_get_ipv6_address_item;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                            if (tPTwoLineItemView != null) {
                                return new u((ConstraintLayout) view, tPConstraintCardView, tPTextField, tPTextField2, tPSingleLineItemView, tPSingleLineItemView2, tPTwoLineItemView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_layout_wan_setting_ipv6_pppoe, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33992a;
    }
}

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

public final class tl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85521a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85522b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f85523c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f85524d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f85525e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f85526f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f85527g;

    private tl(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f85521a = constraintLayout;
        this.f85522b = tPConstraintCardView;
        this.f85523c = tPTextField;
        this.f85524d = tPTextField2;
        this.f85525e = tPSingleLineItemView;
        this.f85526f = tPSingleLineItemView2;
        this.f85527g = tPTwoLineItemView;
    }

    @NonNull
    public static tl a(@NonNull View view) {
        int i10 = R.id.ipv6_pppoe_account_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ipv6_pppoe_account_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.ipv6_pppoe_password_input;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.ipv6_pppoe_password_input);
            if (tPTextField != null) {
                i10 = R.id.ipv6_pppoe_username_input;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.ipv6_pppoe_username_input);
                if (tPTextField2 != null) {
                    i10 = R.id.ipv6_share_ipv4_session_item;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.ipv6_share_ipv4_session_item);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.prefix_delegation_item;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.prefix_delegation_item);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.wan_get_ipv6_address_item;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.wan_get_ipv6_address_item);
                            if (tPTwoLineItemView != null) {
                                return new tl((ConstraintLayout) view, tPConstraintCardView, tPTextField, tPTextField2, tPSingleLineItemView, tPSingleLineItemView2, tPTwoLineItemView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_wan_setting_ipv6_pppoe, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85521a;
    }
}

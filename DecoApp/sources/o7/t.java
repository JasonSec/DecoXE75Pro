package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f33989a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f33990b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33991c;

    private t(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f33989a = tPConstraintCardView;
        this.f33990b = tPSingleLineItemView;
        this.f33991c = tPTwoLineItemView;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.b.prefix_delegation_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.b.wan_get_ipv6_address_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                return new t((TPConstraintCardView) view, tPSingleLineItemView, tPTwoLineItemView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_layout_wan_setting_ipv6_dynamic_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f33989a;
    }
}

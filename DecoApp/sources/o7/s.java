package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f33986a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33987b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33988c;

    private s(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f33986a = tPConstraintCardView;
        this.f33987b = tPConstraintCardView2;
        this.f33988c = tPTwoLineItemView;
    }

    @NonNull
    public static s a(@NonNull View view) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
        int i10 = c.b.dynamic_dns_setting_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            return new s(tPConstraintCardView, tPConstraintCardView, tPTwoLineItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_layout_wan_setting_dynamic_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f33986a;
    }
}

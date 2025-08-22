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
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33969a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f33970b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f33971c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f33972d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33973e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f33974f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f33975g;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f33969a = constraintLayout;
        this.f33970b = tPSingleLineItemView;
        this.f33971c = tPConstraintCardView;
        this.f33972d = tPSingleLineItemView2;
        this.f33973e = tPConstraintCardView2;
        this.f33974f = tPTextField;
        this.f33975g = tPTextField2;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.b.dns_address_auto_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.b.dns_address_manual_input_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.b.dns_address_manual_item;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                if (tPSingleLineItemView2 != null) {
                    i10 = c.b.dns_address_type_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView2 != null) {
                        i10 = c.b.primary_dns_input;
                        TPTextField tPTextField = (TPTextField) d.a(view, i10);
                        if (tPTextField != null) {
                            i10 = c.b.second_dns_input;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                            if (tPTextField2 != null) {
                                return new o((ConstraintLayout) view, tPSingleLineItemView, tPConstraintCardView, tPSingleLineItemView2, tPConstraintCardView2, tPTextField, tPTextField2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_wan_dns_address, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33969a;
    }
}

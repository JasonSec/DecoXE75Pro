package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33946a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33947b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33948c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33949d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f33950e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f33951f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f33952g;

    private l(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField2) {
        this.f33946a = constraintLayout;
        this.f33947b = tPConstraintCardView;
        this.f33948c = tPTwoLineItemView;
        this.f33949d = textView;
        this.f33950e = tPTextField;
        this.f33951f = tPConstraintCardView2;
        this.f33952g = tPTextField2;
    }

    @NonNull
    public static l a(@NonNull View view) {
        int i10 = c.b.pppoe_advanced_enable_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.pppoe_advanced_enable_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.b.pppoe_advanced_tips_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.b.pppoe_server_name_input;
                    TPTextField tPTextField = (TPTextField) d.a(view, i10);
                    if (tPTextField != null) {
                        i10 = c.b.pppoe_service_info_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView2 != null) {
                            i10 = c.b.pppoe_service_name_input;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                            if (tPTextField2 != null) {
                                return new l((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, textView, tPTextField, tPConstraintCardView2, tPTextField2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_pppoe_advance, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33946a;
    }
}

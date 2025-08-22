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

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34012a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f34013b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f34014c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f34015d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f34016e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f34017f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f34018g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f34019h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f34020i;

    private w(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f34012a = constraintLayout;
        this.f34013b = textView;
        this.f34014c = tPConstraintCardView;
        this.f34015d = tPConstraintCardView2;
        this.f34016e = tPTwoLineItemView;
        this.f34017f = tPConstraintCardView3;
        this.f34018g = tPTwoLineItemView2;
        this.f34019h = tPTextField;
        this.f34020i = tPTextField2;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = c.b.advanced_mac_clone_tip_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.b.pppoe_account_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.b.pppoe_advanced_setting_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.b.pppoe_advanced_setting_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView != null) {
                        i10 = c.b.pppoe_dns_setting_card;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView3 != null) {
                            i10 = c.b.pppoe_dns_setting_item;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                            if (tPTwoLineItemView2 != null) {
                                i10 = c.b.pppoe_password_input;
                                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                                if (tPTextField != null) {
                                    i10 = c.b.pppoe_username_input;
                                    TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                                    if (tPTextField2 != null) {
                                        return new w((ConstraintLayout) view, textView, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, tPConstraintCardView3, tPTwoLineItemView2, tPTextField, tPTextField2);
                                    }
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
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_layout_wan_setting_pppoe, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34012a;
    }
}
